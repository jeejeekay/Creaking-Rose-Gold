package net.igobyjake.creakingrosegold;

import net.igobyjake.creakingrosegold.client.SneakCreak;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// Client only: the "Config" button in the Mods list opens NeoForge's built-in settings screen
// (config/ModConfigs + lang creakingrosegold.configuration.*).
@Mod(value = creakingrosegold.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = creakingrosegold.MOD_ID, value = Dist.CLIENT)
public class creakingrosegoldclient {
    public creakingrosegoldclient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    // The quiet creak when you start sneaking in the full set (see client/SneakCreak).
    @SubscribeEvent
    public static void clientTick(ClientTickEvent.Post event) {
        SneakCreak.tick(Minecraft.getInstance());
    }
}
