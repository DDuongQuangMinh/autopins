package dev.ascraft.autopins.plugin;

import dev.ascraft.autopins.AutoPins;
import journeymap.api.v2.client.IClientAPI;
import journeymap.api.v2.client.IClientPlugin;
import journeymap.api.v2.common.JourneyMapPlugin;

/**
 * Discovered by JourneyMap through this annotation. Do not reference this class
 * from the rest of the mod, or it will be classloaded when JourneyMap is absent.
 *
 * Official howto: https://github.com/TeamJM/journeymap-api/blob/1.21.1_2.0.0/docs/howto.md
 *
 * After initialize() is called, use:
 *  WaypointFactory.createWaypoint(AutoPins.MODID, pos, name, dimension, true)
 *  jmAPI.addWaypoint(AutoPins.MODID, waypoint)
 *  jmAPI.removeWaypoint(AutoPins.MODID, waypoint)
 */
@JourneyMapPlugin(apiVersion = "2.0.0")
public class AutoPinsJourneyMapPlugin implements IClientPlugin {
    private IClientAPI jmAPI;

    public AutoPinsJourneyMapPlugin() {
        // JourneyMap requires a no-arg constructor.
    }

    @Override
    public void initialize(IClientAPI jmClientApi) {
        this.jmAPI = jmClientApi;
        AutoPins.LOGGER.info("AutoPins JourneyMap plugin initialized (API ready)");
        // Week 2: start portal scanning and add/remove waypoints via this.jmAPI.
    }

    @Override
    public String getModId() {
        return AutoPins.MODID;
    }
}
