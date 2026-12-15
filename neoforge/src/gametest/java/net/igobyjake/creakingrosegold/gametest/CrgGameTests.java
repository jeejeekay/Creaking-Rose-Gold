package net.igobyjake.creakingrosegold.gametest;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * Registers each check in CrgChecks as a GameTest function. Each one also has a
 * data/creakingrosegold/test_instance/<name>.json saying how to run it.
 * Run them all with: gradlew runGameTestServer
 */
@EventBusSubscriber(modid = "creakingrosegold")
public final class CrgGameTests {
    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(Registries.TEST_FUNCTION, helper -> {
            helper.register(id("set_bonus"), CrgChecks::setBonus);
            helper.register(id("deflect"), CrgChecks::deflect);
            helper.register(id("potion_brews"), CrgChecks::potionBrews);
            helper.register(id("showcase_loads"), CrgChecks::showcaseLoads);
        });
    }

    private static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath("creakingrosegold", name);
    }
}
