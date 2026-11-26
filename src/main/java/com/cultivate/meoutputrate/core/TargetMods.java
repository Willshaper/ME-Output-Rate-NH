package com.cultivate.meoutputrate.core;

import com.gtnewhorizon.gtnhmixins.builders.ITargetMod;
import com.gtnewhorizon.gtnhmixins.builders.TargetModBuilder;

public enum TargetMods implements ITargetMod {

    // The base class only exists in GregTech versions that have the refresh time setting.
    GT_ME_OUTPUT(new TargetModBuilder()
        .setTargetClass("gregtech.common.tileentities.machines.outputme.base.MTEHatchOutputMEBase"));

    private final TargetModBuilder builder;

    TargetMods(TargetModBuilder builder) {
        this.builder = builder;
    }

    @Override
    public TargetModBuilder getBuilder() {
        return this.builder;
    }
}
