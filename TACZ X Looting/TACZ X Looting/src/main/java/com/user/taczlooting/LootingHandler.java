package com.user.taczlooting;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

public class LootingHandler {

    @SubscribeEvent
    public void onLootingLevel(LootingLevelEvent event) {
        DamageSource source = event.getDamageSource();
        LivingEntity victim = event.getEntity();
        if (source == null) return;
        if (victim == null) return;
        if (victim.getServer() == null) return;

        if (event.getLootingLevel() > 0) return;

        Entity direct = source.getDirectEntity();
        if (direct == null) return;

        if (!(direct instanceof Projectile projectile)) return;
        ResourceLocation projectileTypeKey = ForgeRegistries.ENTITY_TYPES.getKey(direct.getType());
        if (projectileTypeKey == null || !"tacz".equals(projectileTypeKey.getNamespace())) return;

        Entity owner = projectile.getOwner();
        if (!(owner instanceof Player player)) return;

        ItemStack heldItem = player.getMainHandItem();
        if (heldItem == null || heldItem.isEmpty()) return;
        ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(heldItem.getItem());
        if (itemKey == null || !"tacz".equals(itemKey.getNamespace())) return;

        int lootingLevel = EnchantmentHelper.getEnchantments(heldItem).getOrDefault(Enchantments.MOB_LOOTING, 0);
        if (lootingLevel <= 0) return;

        event.setLootingLevel(lootingLevel);
    }
}
