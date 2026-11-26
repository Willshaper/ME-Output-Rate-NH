package com.cultivate.meoutputrate.mixins;

import net.minecraft.nbt.NBTTagCompound;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.cultivate.meoutputrate.DefaultRate;

import gregtech.api.metatileentity.CommonMetaTileEntity;

/**
 * {@code initDefaultModes} is declared here and not overridden by the ME output bus or hatch, so this one hook sees
 * every placement of both.
 */
@Mixin(value = CommonMetaTileEntity.class, remap = false)
public abstract class MixinCommonMetaTileEntity {

    @Inject(method = "initDefaultModes", at = @At("TAIL"))
    private void meoutputrate$applyStartingRate(NBTTagCompound itemTag, CallbackInfo ci) {
        DefaultRate.onPlaced(this, itemTag);
    }
}
