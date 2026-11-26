package com.cultivate.meoutputrate;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.cultivate.meoutputrate.config.MEOutputRateConfig;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;

/**
 * ME Output Rate: sets the refresh time that newly placed GregTech ME Output Buses and ME Output Hatches start with.
 *
 * <p>The refresh time is kept and used by the server, so this mod only needs to be installed there (in singleplayer,
 * in your own {@code mods} folder). {@code acceptableRemoteVersions = "*"} lets clients join with or without it.</p>
 */
@Mod(
    modid = MEOutputRate.MODID,
    name = "ME Output Rate",
    version = Tags.VERSION,
    dependencies = "required-after:gregtech",
    acceptedMinecraftVersions = "[1.7.10]",
    acceptableRemoteVersions = "*")
public class MEOutputRate {

    public static final String MODID = "meoutputrate";
    public static final Logger LOG = LogManager.getLogger("MEOutputRate");

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        MEOutputRateConfig.init(event.getSuggestedConfigurationFile());
        LOG.info("ME Output Rate loaded: {}", MEOutputRateConfig.describe());
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandMEOutputRate());
    }
}
