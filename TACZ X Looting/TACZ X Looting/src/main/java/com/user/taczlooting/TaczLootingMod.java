package com.user.taczlooting;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(TaczLootingMod.MODID)
public class TaczLootingMod {
    public static final String MODID = "taczenchantmentplus";

    public TaczLootingMod() {
        MinecraftForge.EVENT_BUS.register(new LootingHandler());
        MinecraftForge.EVENT_BUS.register(new EnchantmentHandler());
    }
}
