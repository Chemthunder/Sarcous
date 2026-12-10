package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.MachineryUtil;
import xyz.chemthunder.sarcous.core.util.collection.ExtruderOutputCollector;

import java.util.Optional;
import java.util.Random;

/**
 * @author Chemthunder
 */
public class ExtruderBlockEntity extends BaseContainerBlockEntity {
    public static final int SIZE = 9;

    public NonNullList<ItemStack> inventory;

    public final RecipeManager.CachedCheck<SingleRecipeInput, ? extends AbstractCookingRecipe> quickCheck;

    protected int delayRerouteTime = (6 * 20);
    private int delay = delayRerouteTime;

    public ExtruderBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SarcousBlockEntityTypes.EXTRUDER, blockPos, blockState);

        this.inventory = NonNullList.withSize(SIZE, ItemStack.EMPTY);
        this.quickCheck = RecipeManager.createCheck(RecipeType.SMELTING);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        if (!this.hasAttached(SarcousAttachmentTypes.FUEL)) {
            this.setAttached(SarcousAttachmentTypes.FUEL, 0);
        }


        if (!this.hasAttached(SarcousAttachmentTypes.LOCKED)) {
            int f = this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);

            if (f > 0) {
                if (this.delay > 0) {
                    this.delay--;
                    if (this.delay <= 0) {
                        this.delay = this.getAttachedOrElse(SarcousAttachmentTypes.OVERCLOCKED, false) ? this.delayRerouteTime / 2 : this.delayRerouteTime;

                        if (!MachineryUtil.isInf(this)) {
                            int filledSlots = 0;

                            for (ItemStack stack : this) {
                                if (!stack.isEmpty()) {
                                    filledSlots++;
                                }
                            }

                            this.setAttached(SarcousAttachmentTypes.FUEL, f - filledSlots);
                        }

                        if (this.level != null) {
                            if (this.getBlockState().getValue(EnergyTier.PROPERTY) == EnergyTier.COALBURNER) {
                                MachineryUtil.pollute(worldPosition, level);
                            }
                        }

                        if (level instanceof ServerLevel serverLevel) {
                            for (ItemStack stack : this) {
                                if (this.smeltable(stack, serverLevel) || ExtruderOutputCollector.extrudable(stack.getItem())) {
                                    int ending = ExtruderOutputCollector.getPassReference(stack.getItem());

                                    int cookLevel = stack.getOrDefault(SarcousDataComponentTypes.COOK_LEVEL, 0);

                                    if (cookLevel < ending) {
                                        stack.set(SarcousDataComponentTypes.COOK_LEVEL, cookLevel + 1);
                                    } else {
                                        if (stack.getCount() > 0) {
                                            stack.remove(SarcousDataComponentTypes.COOK_LEVEL);
                                        }

                                        this.smelt(stack, serverLevel, blockPos);
                                    }
                                }
                            }
                        }

                        for (int i = 0; i < level.random.nextInt(4, 6); i++) {
                            Random rand = new Random();
                            float bound = 1.25F;
                            Vec3 c = blockPos.getCenter();

                            level.addParticle(
                                    ParticleTypes.FLAME,
                                    c.x + rand.nextFloat(-bound, bound),
                                    c.y + rand.nextFloat(-bound, bound),
                                    c.z + rand.nextFloat(-bound, bound),
                                    0,
                                    0,
                                    0
                            );
                        }

                        level.playSound(
                                null,
                                blockPos.getCenter().x,
                                blockPos.getCenter().y,
                                blockPos.getCenter().z,
                                SoundEvents.FURNACE_FIRE_CRACKLE,
                                SoundSource.BLOCKS
                        );

                        this.setChanged();
                    }
                }

                if (this.level != null) {
                    BlockState state = level.getBlockState(worldPosition);

                    if (state.getValue(EnergyTier.PROPERTY) == EnergyTier.COALBURNER) {
                        if (level.getBlockState(worldPosition.above()).propagatesSkylightDown()) {
                            level.addParticle(
                                    ParticleTypes.LARGE_SMOKE,
                                    worldPosition.getCenter().x(),
                                    worldPosition.getCenter().y(),
                                    worldPosition.getCenter().z(),
                                    0,
                                    0.06F,
                                    0
                            );
                        }
                    }
                }
            }
        }
    }

    private Optional<RecipeHolder<SmeltingRecipe>> getSmeltingRecipe(ItemStack stack, ServerLevel serverLevel) {
        SingleRecipeInput refInput = new SingleRecipeInput(stack);

        RecipeManager access = serverLevel.recipeAccess();

        return access.getRecipeFor(RecipeType.SMELTING, refInput, serverLevel);
    }

    private boolean smeltable(ItemStack stack, ServerLevel serverLevel) {
        Optional<RecipeHolder<SmeltingRecipe>> recipeResult = this.getSmeltingRecipe(stack, serverLevel);
        return recipeResult.isPresent();
    }

    private void smelt(ItemStack stack, ServerLevel serverLevel, BlockPos blockPos) {
        ItemStack toDrop = null;

        if (ExtruderOutputCollector.extrudable(stack.getItem())) {
            ItemStack outputStack = ExtruderOutputCollector.getExtrusionOutput(stack.getItem());

            if (outputStack != null) {
                toDrop = outputStack.copy();
            }
        } else {
            Optional<RecipeHolder<SmeltingRecipe>> recipeResult = this.getSmeltingRecipe(stack, serverLevel);
            if (recipeResult.isPresent()) {
                ItemStack output = recipeResult.get().value().assemble(new SingleRecipeInput(stack), serverLevel.registryAccess());

                if (!output.isEmpty()) {
                    toDrop = output.copy();
                }
            }
        }

        if (toDrop != null) {
            stack.shrink(1);

            Containers.dropItemStack(
                    serverLevel,
                    blockPos.getCenter().x,
                    blockPos.getCenter().y,
                    blockPos.getCenter().z,
                    toDrop
            );

            this.setChanged();
        }
    }

    protected Component getDefaultName() {
        return Component.literal("Extruder");
    }

    protected NonNullList<ItemStack> getItems() {
        return this.inventory;
    }

    protected void setItems(NonNullList<ItemStack> nonNullList) {
        this.inventory = nonNullList;
    }

    protected AbstractContainerMenu createMenu(int i, Inventory inventory) {
        return new DispenserMenu(i, inventory, this);
    }

    public int getContainerSize() {
        return SIZE;
    }

    protected void loadAdditional(ValueInput valueInput) {
        ContainerHelper.loadAllItems(valueInput, this.inventory);

        super.loadAdditional(valueInput);
        delay = valueInput.getIntOr("HarvesterDelay", delayRerouteTime);
    }

    protected void saveAdditional(ValueOutput valueOutput) {
        ContainerHelper.saveAllItems(valueOutput, this.inventory);

        super.saveAdditional(valueOutput);
        valueOutput.putInt("HarvesterDelay", delay);
    }
}


