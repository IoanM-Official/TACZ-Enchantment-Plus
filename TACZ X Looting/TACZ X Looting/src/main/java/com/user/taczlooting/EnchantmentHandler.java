package com.user.taczlooting;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class EnchantmentHandler {

    private static final Set<Enchantment> ALLOWED_ENCHANTMENTS = Set.of(
        Enchantments.SHARPNESS,
        Enchantments.SMITE,
        Enchantments.BANE_OF_ARTHROPODS,
        Enchantments.FIRE_ASPECT,
        Enchantments.KNOCKBACK,
        Enchantments.SWEEPING_EDGE,
        Enchantments.MOB_LOOTING,
        Enchantments.MENDING,
        Enchantments.UNBREAKING,
        Enchantments.BLOCK_EFFICIENCY // Efficiency
    );

    @SubscribeEvent
    public void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();
        if (left.isEmpty() || right.isEmpty()) return;
        if (right.getItem() != Items.ENCHANTED_BOOK) return;

        @SuppressWarnings("unchecked")
        Map<Enchantment, Integer> bookEnchants = Objects.requireNonNull((Map<Enchantment, Integer>)(Map<?, ?>) EnchantmentHelper.getEnchantments(right));
        boolean hasAllowed = bookEnchants.keySet().stream().anyMatch(ALLOWED_ENCHANTMENTS::contains);
        if (!hasAllowed) return;

        ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(left.getItem());
        if (itemKey == null || !"tacz".equals(itemKey.getNamespace())) return;

        ItemStack result = Objects.requireNonNull(left.copy());
        @SuppressWarnings("unchecked")
        Map<Enchantment, Integer> existingEnchants = Objects.requireNonNull((Map<Enchantment, Integer>)(Map<?, ?>) EnchantmentHelper.getEnchantments(result));

        for (var entry : bookEnchants.entrySet()) {
            Enchantment ench = entry.getKey();
            if (!ALLOWED_ENCHANTMENTS.contains(ench)) continue;
            int bookLevel = entry.getValue();
            int currentLevel = existingEnchants.getOrDefault(ench, 0);
            int newLevel = Math.max(currentLevel, bookLevel);
            if (newLevel > ench.getMaxLevel()) {
                newLevel = ench.getMaxLevel();
            }
            existingEnchants.put(ench, newLevel);
        }

        EnchantmentHelper.setEnchantments(existingEnchants, result);

        event.setOutput(result);
        event.setCost(5);
        event.setMaterialCost(1);
    }
}