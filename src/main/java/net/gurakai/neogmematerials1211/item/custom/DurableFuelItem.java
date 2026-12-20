package net.gurakai.neogmematerials1211.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import org.jetbrains.annotations.Nullable;

import java.util.List;

@EventBusSubscriber(modid = "neogmematerials1211")


public class DurableFuelItem extends Item {
    private final int burnTime;

    public DurableFuelItem(Properties properties, int burnTime) {
        super(properties.setNoRepair());
        this.burnTime = burnTime;
    }

    public int getBurnTime(ItemStack stack, @Nullable RecipeType<?> recipeType) {
        return this.burnTime;
    }

    @Override
    public boolean hasCraftingRemainingItem(ItemStack stack) {
        return true;
    }

    @Override
    public ItemStack getCraftingRemainingItem(ItemStack itemStack) {
        ItemStack copy = itemStack.copy();
        int newDamage = copy.getDamageValue() + 1;
        if (newDamage >= copy.getMaxDamage()) {
            return ItemStack.EMPTY;
        }
        copy.setDamageValue(newDamage);
        return copy;
    }

    @Override
    public boolean isBookEnchantable(ItemStack stack, ItemStack book) {
        return false;
    }

    @Override
    public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        int remainingUses = stack.getMaxDamage() - stack.getDamageValue();
        int totalSmelts = (remainingUses * this.burnTime) / 200;

        tooltipComponents.add(
                Component.translatable("tooltip.neogmematerials1211.durable_fuel.uses", remainingUses, stack.getMaxDamage())
                        .withStyle(ChatFormatting.DARK_GRAY)
        );

        tooltipComponents.add(
                Component.translatable("tooltip.neogmematerials1211.durable_fuel.smelts", totalSmelts)
                        .withStyle(ChatFormatting.GOLD)
        );


        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

        @SubscribeEvent
        public static void onAnvilUpdate(AnvilUpdateEvent event) {
            if (event.getLeft().getItem() instanceof DurableFuelItem) {
                if (!event.getRight().isEmpty()) {
                    event.setCanceled(true);
                }
            }
        }

}
