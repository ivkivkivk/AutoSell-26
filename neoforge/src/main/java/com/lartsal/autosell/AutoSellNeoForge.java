package com.lartsal.autosell;

import com.lartsal.autosell.platform.NeoForgePlatformHelper;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class AutoSellNeoForge {
    public AutoSellNeoForge(IEventBus eventBus, ModContainer modContainer) {
        NeoForgePlatformHelper.setEventBus(eventBus);
        NeoForgePlatformHelper.setModContainer(modContainer);
        AutoSellCore.init();
    }
}
