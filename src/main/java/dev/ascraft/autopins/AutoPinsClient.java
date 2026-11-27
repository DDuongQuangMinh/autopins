package dev.ascraft.autopins;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Physical-client entry point. Intentionally has no JourneyMap imports so this
 * class still loads when JourneyMap is absent. The plugin class is discovered
 * by JourneyMap via @JourneyMapPlugin and must not be referenced from here.
 * See https://github.com/TeamJM/journeymap-api/blob/1.21.1_2.0.0/docs/howto.md
 */
@Mod(value = AutoPins.MODID, dist = Dist.CLIENT)
public class AutoPinsClient {
    public AutoPinsClient(IEventBus modEventBus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        modEventBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        AutoPins.LOGGER.info("AutoPins client setup complete");
    }
}
