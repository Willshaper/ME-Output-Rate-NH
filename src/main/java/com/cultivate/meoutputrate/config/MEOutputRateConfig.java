package com.cultivate.meoutputrate.config;

import java.io.File;

import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;

import gregtech.common.tileentities.machines.outputme.base.MTEHatchOutputMEBase;

/**
 * The starting refresh times, in seconds like the GregTech GUI field. Read at startup and by
 * {@code /meoutputrate reload}, and written by {@code /meoutputrate item|fluid|both <seconds>}.
 */
public final class MEOutputRateConfig {

    private static final String CATEGORY = Configuration.CATEGORY_GENERAL;
    private static final String BUS_KEY = "outputBusSeconds";
    private static final String HATCH_KEY = "outputHatchSeconds";
    private static final int TICKS_PER_SECOND = MTEHatchOutputMEBase.TICKS_PER_SECOND;

    /** GregTech's own starting value, which is also the lowest it accepts: 40 ticks, 2 seconds. */
    public static final int MIN_SECONDS = MTEHatchOutputMEBase.MIN_REFRESH_TIME / TICKS_PER_SECOND;
    public static final int MAX_SECONDS = Integer.MAX_VALUE / TICKS_PER_SECOND;

    private static File file;
    private static volatile int busSeconds = MIN_SECONDS;
    private static volatile int hatchSeconds = MIN_SECONDS;

    private MEOutputRateConfig() {}

    public static void init(File configFile) {
        file = configFile;
        load();
    }

    /** Re-reads the file. Only machines placed afterwards use the new values. */
    public static synchronized void load() {
        Configuration config = new Configuration(file);
        read(config);
        // Always written: Forge doesn't read comments back, so this is what refreshes them after a mod update.
        config.save();
    }

    /**
     * Saves a new starting time for the chosen machines to the file and applies it. The file is read first, so any
     * other edit made to it by hand takes effect as well.
     */
    public static synchronized void setSeconds(boolean bus, boolean hatch, int seconds) {
        Configuration config = new Configuration(file);
        read(config);
        ConfigCategory category = config.getCategory(CATEGORY);
        if (bus) category.get(BUS_KEY)
            .set(seconds);
        if (hatch) category.get(HATCH_KEY)
            .set(seconds);
        read(config);
        config.save();
    }

    private static void read(Configuration config) {
        config.setCategoryComment(
            CATEGORY,
            "Refresh time that newly placed ME output machines start with, in seconds. " + MIN_SECONDS
                + " seconds is GregTech's own default and the lowest it allows. Machines already in the world keep"
                + " their own setting, and a data stick paste still applies the copied value. Set these in game with"
                + " /meoutputrate item|fluid|both <seconds>, or edit this file and run /meoutputrate reload.");
        busSeconds = config.getInt(BUS_KEY, CATEGORY, MIN_SECONDS, MIN_SECONDS, MAX_SECONDS, "Output Bus (ME), items.");
        hatchSeconds = config
            .getInt(HATCH_KEY, CATEGORY, MIN_SECONDS, MIN_SECONDS, MAX_SECONDS, "Output Hatch (ME), fluids.");
    }

    public static int busTicks() {
        return busSeconds * TICKS_PER_SECOND;
    }

    public static int hatchTicks() {
        return hatchSeconds * TICKS_PER_SECOND;
    }

    public static String describe() {
        return "Output Bus (ME) " + busSeconds + " s, Output Hatch (ME) " + hatchSeconds + " s";
    }
}
