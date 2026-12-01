package net.voxabyssus.paleofauna.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.custom.*;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Paleofauna.MOD_ID);

    public static final RegistryObject<EntityType<DeinonychusAntirrhopusEntity>> DEINONYCHUS_ANTIRRHOPUS =
            ENTITY_TYPES.register("deinonychus_antirrhopus", () -> EntityType.Builder.of(DeinonychusAntirrhopusEntity::new, MobCategory.CREATURE)
                    .sized(2f, 1f).build("deinonychus_antirrhopus"));

    public static final RegistryObject<EntityType<HerrerasaurusIschigualastensisEntity>> HERRERASAURUS_ISCHIGUALASTENSIS =
            ENTITY_TYPES.register("herrerasaurus_ischigualastensis", () -> EntityType.Builder.of(HerrerasaurusIschigualastensisEntity::new, MobCategory.CREATURE)
                    .sized(2f, 1f).build("herrerasaurus_ischigualastensis"));

    public static final RegistryObject<EntityType<IchthyosaurusCommunisEntity>> ICHTHYOSAURUS_COMMUNIS =
            ENTITY_TYPES.register("ichthyosaurus_communis", () -> EntityType.Builder.of(IchthyosaurusCommunisEntity::new, MobCategory.WATER_CREATURE)
                    .sized(2f, 1f).build("ichthyosaurus_communis"));

    public static final RegistryObject<EntityType<TylosaurusProrigerEntity>> TYLOSAURUS_PRORIGER =
            ENTITY_TYPES.register("tylosaurus_proriger", () -> EntityType.Builder.of(TylosaurusProrigerEntity::new, MobCategory.WATER_CREATURE)
                    .sized(2f, 1f).build("tylosaurus_proriger"));

    public static final RegistryObject<EntityType<MegalograptusOhioensisEntity>> MEGALOGRAPTUS_OHIOENSIS =
            ENTITY_TYPES.register("megalograptus_ohioensis", () -> EntityType.Builder.of(MegalograptusOhioensisEntity::new, MobCategory.CREATURE)
                    .sized(2f, 1f).build("megalograptus_ohioensis"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
