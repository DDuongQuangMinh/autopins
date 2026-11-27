package dev.ascraft.autopins;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * Common entry point. AutoPins is a client-side JourneyMap addon:
 * this class must still load on a dedicated server and do nothing there.
 * Do not import journeymap.* from this class.
 * See https://docs.neoforged.net/docs/1.21.1/concepts/sides/
 */
@Mod(AutoPins.MODID)
public class AutoPins {
    public static final String MODID = "autopins";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AutoPins(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("AutoPins {} loaded (JourneyMap plugin is discovered only when JourneyMap is present)", MODID);
    }
}
