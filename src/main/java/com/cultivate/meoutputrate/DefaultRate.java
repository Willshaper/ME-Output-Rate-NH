package com.cultivate.meoutputrate;

import javax.annotation.Nullable;

import net.minecraft.nbt.NBTTagCompound;

import com.cultivate.meoutputrate.config.MEOutputRateConfig;

import gregtech.common.tileentities.machines.outputme.MTEHatchOutputBusME;
import gregtech.common.tileentities.machines.outputme.MTEHatchOutputME;

/** Gives a just-placed ME output machine the configured starting refresh time. */
public final class DefaultRate {

    /** The NBT key GregTech saves the refresh time under, in ticks. */
    private static final String REFRESH_TIME_KEY = "refreshTime";

    private DefaultRate() {}

    /**
     * Called after GregTech's {@code initDefaultModes}, which it runs only when a machine is placed (from an item or
     * into a frame box), never when a saved one loads.
     *
     * @param itemTag the NBT of the item it was placed from, if any
     */
    public static void onPlaced(Object metaTileEntity, @Nullable NBTTagCompound itemTag) {
        // GregTech doesn't keep the setting on the dropped item today. If that changes, the item's value wins.
        if (itemTag != null && itemTag.hasKey(REFRESH_TIME_KEY)) return;

        if (metaTileEntity instanceof MTEHatchOutputBusME bus) {
            bus.getProvider()
                .setRefreshTime(MEOutputRateConfig.busTicks());
        } else if (metaTileEntity instanceof MTEHatchOutputME hatch) {
            hatch.getProvider()
                .setRefreshTime(MEOutputRateConfig.hatchTicks());
        }
    }
}
