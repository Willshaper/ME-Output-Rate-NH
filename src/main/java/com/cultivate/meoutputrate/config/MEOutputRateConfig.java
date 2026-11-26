package com.cultivate.meoutputrate.config;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

import gregtech.common.tileentities.machines.outputme.base.MTEHatchOutputMEBase;

/**
 * The starting refresh times, in seconds like the GregTech GUI field. Read at startup and again by
 * {@code /meoutputrate reload}.
 */
public final class MEOutputRateConfig {

    private static final String CATEGORY = Configuration.CATEGORY_GENERAL;
    private static final int TICKS_PER_SECOND = MTEHatchOutputMEBase.TICKS_PER_SECOND;

    /** GregTech's own starting value, which is also the lowest it accepts: 40 ticks, 2 seconds. */
    public static final int MIN_SECONDS = MTEHatchOutputMEBase.MIN_REFRESH_TIME / TICKS_PER_SECOND;
    private static final int MAX_SECONDS = Integer.MAX_VALUE / TICKS_PER_SECOND;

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
        config.setCategoryComment(
            CATEGORY,
            "Refresh time that newly placed ME output machines start with, in seconds. " + MIN_SECONDS
                + " seconds is GregTech's own default and the lowest it allows. Machines already in the world keep"
                + " their own setting, and a data stick paste still applies the copied value. After editing this"
                + " file, run /meoutputrate reload to apply it without a restart.");
        busSeconds = config.getInt(
            "outputBusSeconds",
            CATEGORY,
            MIN_SECONDS,
            MIN_SECONDS,
            MAX_SECONDS,
            "Output Bus (ME), items.");
        hatchSeconds = config.getInt(
            "outputHatchSeconds",
            CATEGORY,
            MIN_SECONDS,
            MIN_SECONDS,
            MAX_SECONDS,
            "Output Hatch (ME), fluids.");
        if (config.hasChanged()) config.save();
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
