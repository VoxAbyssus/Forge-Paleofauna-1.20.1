package net.voxabyssus.paleofauna.entity.client;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.TylosaurusProrigerEntity;

public class TylosaurusProrigerRenderer extends AzEntityRenderer<TylosaurusProrigerEntity> {

    private static final ResourceLocation GEO =
            ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, "geo/tylosaurus_proriger.geo.json");

    public TylosaurusProrigerRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<TylosaurusProrigerEntity>builder(
                                entity -> GEO,
                                TylosaurusProrigerRenderer::getTexture
                        )
                        .setShadowRadius(2f)
                        .setScale(entity -> entity.isBaby() ? 0.35f : 2.0f)
                        .build(),
                context
        );
    }

    private static ResourceLocation getTexture(TylosaurusProrigerEntity entity) {
        String texture;

        if (entity.isBaby()) {
            texture = "textures/entity/tylosaurus_proriger_baby.png";
        } else if (entity.isMale()) {
            texture = "textures/entity/tylosaurus_proriger_male.png";
        } else {
            texture = "textures/entity/tylosaurus_proriger_female.png";
        }

        return ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, texture);
    }
}
