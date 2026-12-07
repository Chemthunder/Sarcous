package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import xyz.chemthunder.sarcous.core.block.GeneratorBlock;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;
import xyz.chemthunder.sarcous.core.util.collection.FuelInputCollector;

/**
 * @author Chemthunder
 */
public class GeneratorBlockEntity extends BaseContainerBlockEntity {
    public NonNullList<ItemStack> inventory;

    public GeneratorBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SarcousBlockEntityTypes.GENERATOR, blockPos, blockState);

        this.inventory = NonNullList.withSize(9, ItemStack.EMPTY);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        if (level.getGameTime() % 20 == 0) {
            if (!this.isEmpty()) {
                for (ItemStack stack : this) {
                    if (FuelInputCollector.isAcceptable(stack.getItem())) {
                        stack.split(1);
                        this.incrementFuel(FuelInputCollector.getOutput(stack.getItem()));
                        this.setChanged();
                    }
                }

                level.playSound(
                        null,
                        blockPos.getCenter().x,
                        blockPos.getCenter().y,
                        blockPos.getCenter().z,
                        SoundEvents.GENERIC_EAT,
                        SoundSource.BLOCKS,
                        1,
                        0.25F
                );

                level.addDestroyBlockEffect(blockPos, Blocks.COAL_BLOCK.defaultBlockState());
            }
        }
    }

    public void incrementFuel(int amount) {
        int fuel = this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);
        this.setAttached(SarcousAttachmentTypes.FUEL, fuel + amount);
    }

    protected Component getDefaultName() {
        return Component.literal("Generator");
    }

    protected NonNullList<ItemStack> getItems() {
        return inventory;
    }

    protected void setItems(NonNullList<ItemStack> nonNullList) {
        this.inventory = nonNullList;
    }

    protected AbstractContainerMenu createMenu(int i, Inventory inventory) {
        return new DispenserMenu(i, inventory, this);
    }

    public int getContainerSize() {
        return 9;
    }

    protected void loadAdditional(ValueInput valueInput) {
        super.loadAdditional(valueInput);
        ContainerHelper.loadAllItems(valueInput, this.inventory);
    }

    protected void saveAdditional(ValueOutput valueOutput) {
        super.saveAdditional(valueOutput);
        ContainerHelper.saveAllItems(valueOutput, this.inventory);
    }
}
