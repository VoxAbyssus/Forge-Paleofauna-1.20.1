package net.voxabyssus.paleofauna.entity.client.animators;

import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehavior;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehaviors;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.HerrerasaurusIschigualastensisEntity;
import org.jetbrains.annotations.NotNull;

public class HerrerasaurusIschigualastensisAnimator extends AzEntityAnimator<HerrerasaurusIschigualastensisEntity> {

    private static final ResourceLocation ANIMATIONS = ResourceLocation.fromNamespaceAndPath(
            Paleofauna.MOD_ID,
            "animations/herrerasaurus_ischigualastensis.animation.json"
    );

    private static final String BASE_CONTROLLER = "base_controller";
    private static final String SWIM_CONTROLLER = "swim_controller";

    private static final String ANIM_IDLE = "animation.herrerasaurus_ischigualastensis.idle";
    private static final String ANIM_WALK = "animation.herrerasaurus_ischigualastensis.walk";
    private static final String ANIM_RUN = "animation.herrerasaurus_ischigualastensis.run";
    private static final String ANIM_SWIM = "animation.herrerasaurus_ischigualastensis.swim";

    @Override
    public void registerControllers(AzAnimationControllerContainer<HerrerasaurusIschigualastensisEntity> animationControllerContainer) {
        animationControllerContainer.add(
                AzAnimationController.<HerrerasaurusIschigualastensisEntity>builder(this, BASE_CONTROLLER)
                        .setTransitionLength(4)
                        .build(),
                AzAnimationController.<HerrerasaurusIschigualastensisEntity>builder(this, SWIM_CONTROLLER)
                        .setTransitionLength(4)
                        .build()
        );
    }

    @Override
    public @NotNull ResourceLocation getAnimationLocation(HerrerasaurusIschigualastensisEntity animatable) {
        return ANIMATIONS;
    }

    public static void playIdle(HerrerasaurusIschigualastensisEntity entity) {
        playOnController(entity, BASE_CONTROLLER, ANIM_IDLE, AzPlayBehaviors.LOOP);
    }

    public static void playWalk(HerrerasaurusIschigualastensisEntity entity) {
        playOnController(entity, BASE_CONTROLLER, ANIM_WALK, AzPlayBehaviors.LOOP);
    }

    public static void playRun(HerrerasaurusIschigualastensisEntity entity) {
        playOnController(entity, BASE_CONTROLLER, ANIM_RUN, AzPlayBehaviors.LOOP);
    }

    public static void playSwim(HerrerasaurusIschigualastensisEntity entity) {
        playOnController(entity, SWIM_CONTROLLER, ANIM_SWIM, AzPlayBehaviors.LOOP);
    }

    public static void stopSwim(HerrerasaurusIschigualastensisEntity entity) {
        if (entity.getAnimator() instanceof HerrerasaurusIschigualastensisAnimator animator) {
            var controller = animator.getAnimationControllerContainer().getOrNull(SWIM_CONTROLLER);
            if (controller != null) {
                controller.stop();
            }
        }
    }

    private static void playOnController(
            HerrerasaurusIschigualastensisEntity entity,
            String controllerName,
            String animationName,
            AzPlayBehavior playBehavior
    ) {
        if (entity.getAnimator() instanceof HerrerasaurusIschigualastensisAnimator animator) {
            var controller = animator.getAnimationControllerContainer().getOrNull(controllerName);
            if (controller != null) {
                controller.layAnimation(animationName, playBehavior);
            }
        }
    }
}
