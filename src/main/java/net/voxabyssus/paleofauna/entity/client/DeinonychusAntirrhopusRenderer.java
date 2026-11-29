package net.voxabyssus.paleofauna.entity.client;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.DeinonychusAntirrhopusEntity;

public class DeinonychusAntirrhopusRenderer extends AzEntityRenderer<DeinonychusAntirrhopusEntity> {

    private static final ResourceLocation GEO =
            ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, "geo/deinonychus_antirrhopus.geo.json");

    public DeinonychusAntirrhopusRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<DeinonychusAntirrhopusEntity>builder(
                                entity -> GEO,
                                DeinonychusAntirrhopusRenderer::getTexture
                        )
                        .setShadowRadius(0.5f)
                        .setScale(entity -> entity.isBaby() ? 0.35f : 1.0f)
                        .build(),
                context
        );
    }

    private static ResourceLocation getTexture(DeinonychusAntirrhopusEntity entity) {
        String texture;

        if (entity.isBaby()) {
            texture = "textures/entity/deinonychus_antirrhopus_baby.png";
        } else if (entity.isMale()) {
            texture = "textures/entity/deinonychus_antirrhopus_male.png";
        } else {
            texture = "textures/entity/deinonychus_antirrhopus_female.png";
        }

        return ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, texture);
    }
}
