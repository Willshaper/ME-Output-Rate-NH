package com.cultivate.meoutputrate.core;

import com.gtnewhorizon.gtnhmixins.builders.ITargetMod;
import com.gtnewhorizon.gtnhmixins.builders.TargetModBuilder;

public enum TargetMods implements ITargetMod {

    // The shared base class of GregTech's ME output bus and hatch, which holds the refresh time.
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
