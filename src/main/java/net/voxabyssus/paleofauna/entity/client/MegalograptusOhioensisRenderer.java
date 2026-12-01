package net.voxabyssus.paleofauna.entity.client;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.DeinonychusAntirrhopusEntity;
import net.voxabyssus.paleofauna.entity.custom.MegalograptusOhioensisEntity;

public class MegalograptusOhioensisRenderer extends AzEntityRenderer<MegalograptusOhioensisEntity> {

    private static final ResourceLocation GEO =
            ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, "geo/megalograptus_ohioensis.geo.json");

    public MegalograptusOhioensisRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<MegalograptusOhioensisEntity>builder(
                                entity -> GEO,
                                MegalograptusOhioensisRenderer::getTexture
                        )
                        .setShadowRadius(0.5f)
                        .setScale(entity -> entity.isBaby() ? 0.35f : 1.0f)
                        .build(),
                context
        );
    }

    private static ResourceLocation getTexture(MegalograptusOhioensisEntity entity) {
        String texture;

        if (entity.isBaby()) {
            texture = "textures/entity/megalograptus_ohioensis_baby.png";
        } else if (entity.isMale()) {
            texture = "textures/entity/megalograptus_ohioensis_male.png";
        } else {
            texture = "textures/entity/megalograptus_ohioensis_female.png";
        }

        return ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, texture);
    }
}
