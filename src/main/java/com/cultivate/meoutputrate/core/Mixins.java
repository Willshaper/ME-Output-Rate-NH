package com.cultivate.meoutputrate.core;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    GT_ME_OUTPUT_STARTING_RATE(new MixinBuilder("Configurable starting refresh time for new ME output buses and hatches")
        .addCommonMixins("MixinCommonMetaTileEntity")
        .setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.GT_ME_OUTPUT));

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @Override
    public MixinBuilder getBuilder() {
        return this.builder;
    }
}
