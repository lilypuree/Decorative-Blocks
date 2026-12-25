package lilypuree.decorative_blocks.items;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class SwitchableBlockItem<T extends Property<U>, U extends Comparable<U>> extends BlockItem {
    private T switching;
    private int max;
    private String tagName;

    public SwitchableBlockItem(Block blockIn, Properties builder, T switching, String tag) {
        super(blockIn, builder);
        this.switching = switching;
        this.max = switching.getPossibleValues().size() - 1;
        this.tagName = tag;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level worldIn, Player playerIn, InteractionHand handIn) {
        if (playerIn.isShiftKeyDown()) {
            if (!worldIn.isClientSide()) {
                cycleValueTag(playerIn.getItemInHand(handIn));
            }
            return InteractionResultHolder.success(playerIn.getItemInHand(handIn));
        }
        return super.use(worldIn, playerIn, handIn);
    }


    public BlockState getSwitchedState(BlockState state, ItemStack stack) {
        if (state != null && state.hasProperty(switching)) {
            state = state.setValue(switching, state.getBlock().defaultBlockState().getValue(switching));
            for (int i = 0; i < getValueTag(stack); i++) {
                state = state.cycle(switching);
            }
        }
        return state;
    }

    private int getValueTag(ItemStack stack) {
        return getValueTag(stack, tagName);
    }

    public static int getValueTag(ItemStack stack, String tagName) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.contains(tagName) ? data.copyTag().getInt(tagName) : 0;
    }

    public ItemStack cycleValueTag(ItemStack stack) {
        int currentValue = getValueTag(stack);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> {
            if (currentValue == max) {
                tag.remove(tagName);
            } else {
                tag.putInt(tagName, currentValue + 1);
            }
        });
        return stack;
    }

    public static void switchHeldItem(Player player) {
        ItemStack stack = player.getMainHandItem();
        if (stack.getItem() instanceof SwitchableBlockItem<?, ?> switchableBlockItem) {
            player.setItemSlot(EquipmentSlot.MAINHAND, switchableBlockItem.cycleValueTag(stack));
        }
    }

    public String getTagName() {
        return tagName;
    }
}
