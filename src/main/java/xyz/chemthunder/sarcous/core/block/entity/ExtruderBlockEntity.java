package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;

/**
 * @author Chemthunder
 */
public class ExtruderBlockEntity extends BaseContainerBlockEntity {
    public static final int SIZE = 6;

    public NonNullList<ItemStack> inventory;

    public final RecipeManager.CachedCheck<SingleRecipeInput, ? extends AbstractCookingRecipe> quickCheck;

    public ExtruderBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SarcousBlockEntityTypes.EXTRUDER, blockPos, blockState);

        this.inventory = NonNullList.withSize(SIZE, ItemStack.EMPTY);
        this.quickCheck = RecipeManager.createCheck(RecipeType.SMELTING);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        if (level instanceof ServerLevel serverLevel) {
            for (ItemStack stack : this) {
                SingleRecipeInput refInput = new SingleRecipeInput(stack);


            }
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
        return ChestMenu.oneRow(9, inventory);
    }

    public int getContainerSize() {
        return SIZE;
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
