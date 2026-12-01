package net.voxabyssus.paleofauna.entity.client.animators;

import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.HerrerasaurusIschigualastensisEntity;
import org.jetbrains.annotations.NotNull;

public class HerrerasaurusIschigualastensisAnimator extends AzEntityAnimator<HerrerasaurusIschigualastensisEntity> {

    private static final ResourceLocation ANIMATIONS = ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID,"animations/herrerasaurus_ischigualastensis.animation.json");

    @Override
    public void registerControllers(AzAnimationControllerContainer<HerrerasaurusIschigualastensisEntity> animationControllerContainer) {
        animationControllerContainer.add(AzAnimationController.builder(this, "base_controller").build());
    }

    @Override
    public @NotNull ResourceLocation getAnimationLocation(HerrerasaurusIschigualastensisEntity animatable) {
        return ANIMATIONS;
    }
}
