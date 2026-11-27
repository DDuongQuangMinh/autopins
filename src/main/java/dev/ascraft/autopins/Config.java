package dev.ascraft.autopins;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue PIN_NETHER_PORTALS = BUILDER
            .comment("Automatically create JourneyMap waypoints for discovered Nether portals.")
            .define("pinNetherPortals", true);

    public static final ModConfigSpec.BooleanValue PIN_END_PORTALS = BUILDER
            .comment("Automatically create JourneyMap waypoints for discovered End portals and End gateways.")
            .define("pinEndPortals", true);

    public static final ModConfigSpec.BooleanValue REMOVE_MISSING = BUILDER
            .comment("Remove AutoPins waypoints when the portal or machine is no longer at that position.")
            .define("removeMissing", true);

    public static final ModConfigSpec.IntValue SCAN_RANGE = BUILDER
            .comment("Horizontal radius (blocks) around the player to scan for portals each pass.")
            .defineInRange("scanRange", 48, 8, 128);

    static final ModConfigSpec SPEC = BUILDER.build();
}
