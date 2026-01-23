package com.user.taczlooting;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(TaczLootingMod.MODID)
public class TaczLootingMod {
    public static final String MODID = "taczlooting";

    public TaczLootingMod() {
        MinecraftForge.EVENT_BUS.register(new LootingHandler());
    }
}
