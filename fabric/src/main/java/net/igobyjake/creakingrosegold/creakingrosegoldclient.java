package net.igobyjake.creakingrosegold;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.igobyjake.creakingrosegold.client.SneakCreak;

// Client only: the quiet creak when you start sneaking in the full set (see client/SneakCreak).
public class creakingrosegoldclient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(SneakCreak::tick);
    }
}
