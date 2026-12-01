package net.voxabyssus.paleofauna.entity.client.animators;

import mod.azure.azurelib.animation.AzCommand;
import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import mod.azure.azurelib.animation.layer.AzBoneMask;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehavior;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.HerrerasaurusIschigualastensisEntity;
import org.jetbrains.annotations.NotNull;

public class HerrerasaurusIschigualastensisAnimator extends AzEntityAnimator<HerrerasaurusIschigualastensisEntity> {

    private static final ResourceLocation ANIMATIONS = ResourceLocation.fromNamespaceAndPath(
            Paleofauna.MOD_ID,
            "animations/herrerasaurus_ischigualastensis.animation.json"
    );

    public static final AzCommand IDLE = AzCommand.create(
            "base_controller",
            "animation.herrerasaurus_ischigualastensis.idle",
            AzPlayBehavior.LOOP
    );

    public static final AzCommand WALK = AzCommand.create(
            "base_controller",
            "animation.herrerasaurus_ischigualastensis.walk",
            AzPlayBehavior.LOOP
    );

    public static final AzCommand RUN = AzCommand.create(
            "base_controller",
            "animation.herrerasaurus_ischigualastensis.run",
            AzPlayBehavior.LOOP
    );

    public static final AzCommand SWIM = AzCommand.create(
            "swim_controller",
            "animation.herrerasaurus_ischigualastensis.swim",
            AzPlayBehavior.LOOP
    );

    public static void playIdle(HerrerasaurusIschigualastensisEntity entity) {
        IDLE.sendForEntity(entity);
    }

    public static void playWalk(HerrerasaurusIschigualastensisEntity entity) {
        WALK.sendForEntity(entity);
    }

    public static void playRun(HerrerasaurusIschigualastensisEntity entity) {
        RUN.sendForEntity(entity);
    }

    public static void playSwim(HerrerasaurusIschigualastensisEntity entity) {
        SWIM.sendForEntity(entity);
    }

    @Override
    public void registerControllers(AzAnimationControllerContainer<HerrerasaurusIschigualastensisEntity> animationControllerContainer) {
        animationControllerContainer.add(
                AzAnimationController.<HerrerasaurusIschigualastensisEntity>builder(this, "base_controller")
                        .setTransitionLength(4)
                        .build(),
                AzAnimationController.<HerrerasaurusIschigualastensisEntity>builder(this, "swim_controller")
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
