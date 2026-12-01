package net.voxabyssus.paleofauna.entity.client;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.client.animators.HerrerasaurusIschigualastensisAnimator;
import net.voxabyssus.paleofauna.entity.custom.HerrerasaurusIschigualastensisEntity;

public class HerrerasaurusIschigualastensisRenderer extends AzEntityRenderer<HerrerasaurusIschigualastensisEntity> {

    private static final ResourceLocation GEO =
            ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, "geo/herrerasaurus_ischigualastensis.geo.json");

    public HerrerasaurusIschigualastensisRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<HerrerasaurusIschigualastensisEntity>builder(
                                entity -> GEO,
                                HerrerasaurusIschigualastensisRenderer::getTexture
                        )
                        .setAnimatorProvider(HerrerasaurusIschigualastensisAnimator::new)
                        .setShadowRadius(0.5f)
                        .setScale(entity -> entity.isBaby() ? 0.35f : 1.0f)
                        .build(),
                context
        );
    }

    private static ResourceLocation getTexture(HerrerasaurusIschigualastensisEntity entity) {
        String texture;

        if (entity.isBaby()) {
            texture = "textures/entity/herrerasaurus_ischigualastensis_baby.png";
        } else if (entity.isMale()) {
            texture = "textures/entity/herrerasaurus_ischigualastensis_male.png";
        } else {
            texture = "textures/entity/herrerasaurus_ischigualastensis_female.png";
        }

        return ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, texture);
    }
}
