package net.igobyjake.creakingrosegold.gametest;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

// Fabric runs every @GameTest method listed through the "fabric-gametest" entrypoint
// (src/gametest/resources/fabric.mod.json). The checks themselves are in CrgChecks.
public class CrgGameTests {
    // An empty 13x9x13 room (src/gametest/resources/data/creakingrosegold/structure/arena.nbt).
    private static final String ARENA = "creakingrosegold:arena";

    @GameTest(structure = ARENA, maxTicks = 100)
    public void setBonus(GameTestHelper helper) { CrgChecks.setBonus(helper); }

    @GameTest(structure = ARENA, maxTicks = 100)
    public void deflect(GameTestHelper helper) { CrgChecks.deflect(helper); }

    @GameTest(structure = ARENA, maxTicks = 100)
    public void potionBrews(GameTestHelper helper) { CrgChecks.potionBrews(helper); }

    @GameTest
    public void showcaseLoads(GameTestHelper helper) { CrgChecks.showcaseLoads(helper); }
}
