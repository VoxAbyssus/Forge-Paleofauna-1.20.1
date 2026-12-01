package net.voxabyssus.paleofauna.entity.client;

import mod.azure.azurelib.animation.AzAnimatorConfig;
import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import mod.azure.azurelib.animation.layer.AzBoneMask;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.HerrerasaurusIschigualastensisEntity;
import org.jetbrains.annotations.NotNull;

public class HerrerasaurusIschigualastensisAnimator extends AzEntityAnimator<HerrerasaurusIschigualastensisEntity> {

    private static final ResourceLocation ANIMATIONS =
            ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, "animations/herrerasaurus_ischigualastensis.animation.json");

    public HerrerasaurusIschigualastensisAnimator() {
        super(AzAnimatorConfig.<HerrerasaurusIschigualastensisEntity>builder().build());
    }

    @Override
    public void registerControllers(AzAnimationControllerContainer<HerrerasaurusIschigualastensisEntity> container) {
        container.add(
                AzAnimationController.<HerrerasaurusIschigualastensisEntity>builder("base_controller", this)
                        .setTransitionLength(4)
                        .build(),
                AzAnimationController.<HerrerasaurusIschigualastensisEntity>builder("swim_controller", this)
                        .setTransitionLength(4)
                        .setBoneMask(AzBoneMask.only("body"))
                        .setWeight(0.65f)
                        .build()
        );
    }

    @Override
    public @NotNull ResourceLocation getAnimationLocation(HerrerasaurusIschigualastensisEntity animatable) {
        return ANIMATIONS;
    }
}
