package net.igobyjake.creakingrosegold;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.igobyjake.creakingrosegold.client.SneakCreak;
import net.igobyjake.creakingrosegold.client.PulloutShine;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;

// Client only: the quiet creak when you start sneaking in the full set (see client/SneakCreak).
public class creakingrosegoldclient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(SneakCreak::tick);
        // The tools' pull-out shine (see client/PulloutShine).
        RangeSelectItemModelProperties.ID_MAPPER.put(PulloutShine.ID, PulloutShine.MAP_CODEC);
        ClientTickEvents.END_CLIENT_TICK.register(PulloutShine::tick);
    }
}
