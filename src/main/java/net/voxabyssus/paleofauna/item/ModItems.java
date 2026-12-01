package net.voxabyssus.paleofauna.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.entity.ModEntities;
import net.voxabyssus.paleofauna.item.custom.AquaticSacItem;

public class    ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Paleofauna.MOD_ID);

    public static final RegistryObject<Item> DEINONYCHUS_ANTIRRHOPUS_SPAWN_EGG = ITEMS.register("deinonychus_antirrhopus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DEINONYCHUS_ANTIRRHOPUS, 0x613e33, 0xb08c6f,
                    new Item.Properties()));

    public static final RegistryObject<Item> DEINONYCHUS_ANTIRRHOPUS_SKULL_FOSSIL = ITEMS.register("deinonychus_antirrhopus_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEINONYCHUS_ANTIRRHOPUS_VERTEBRAE_FOSSIL = ITEMS.register("deinonychus_antirrhopus_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEINONYCHUS_ANTIRRHOPUS_RIBCAGE_FOSSIL = ITEMS.register("deinonychus_antirrhopus_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEINONYCHUS_ANTIRRHOPUS_ARM_FOSSIL = ITEMS.register("deinonychus_antirrhopus_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEINONYCHUS_ANTIRRHOPUS_LEG_FOSSIL = ITEMS.register("deinonychus_antirrhopus_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEINONYCHUS_ANTIRRHOPUS_DNA = ITEMS.register("deinonychus_antirrhopus_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GUANLONG_WUCAII_SKULL_FOSSIL = ITEMS.register("guanlong_wucaii_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GUANLONG_WUCAII_VERTEBRAE_FOSSIL = ITEMS.register("guanlong_wucaii_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GUANLONG_WUCAII_RIBCAGE_FOSSIL = ITEMS.register("guanlong_wucaii_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GUANLONG_WUCAII_ARM_FOSSIL = ITEMS.register("guanlong_wucaii_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GUANLONG_WUCAII_LEG_FOSSIL = ITEMS.register("guanlong_wucaii_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GUANLONG_WUCAII_DNA = ITEMS.register("guanlong_wucaii_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> HERRERASAURUS_ISCHIGUALASTENSIS_SPAWN_EGG = ITEMS.register("herrerasaurus_ischigualastensis_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HERRERASAURUS_ISCHIGUALASTENSIS, 0xaa957d, 0x79543d,
                    new Item.Properties()));

    public static final RegistryObject<Item> HERRERASAURUS_ISCHIGUALASTENSIS_SKULL_FOSSIL = ITEMS.register("herrerasaurus_ischigualastensis_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HERRERASAURUS_ISCHIGUALASTENSIS_VERTEBRAE_FOSSIL = ITEMS.register("herrerasaurus_ischigualastensis_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HERRERASAURUS_ISCHIGUALASTENSIS_RIBCAGE_FOSSIL = ITEMS.register("herrerasaurus_ischigualastensis_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HERRERASAURUS_ISCHIGUALASTENSIS_ARM_FOSSIL = ITEMS.register("herrerasaurus_ischigualastensis_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HERRERASAURUS_ISCHIGUALASTENSIS_LEG_FOSSIL = ITEMS.register("herrerasaurus_ischigualastensis_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HERRERASAURUS_ISCHIGUALASTENSIS_DNA = ITEMS.register("herrerasaurus_ischigualastensis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> NANOTYRANNUS_LANCENSIS_SKULL_FOSSIL = ITEMS.register("nanotyrannus_lancensis_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NANOTYRANNUS_LANCENSIS_VERTEBRAE_FOSSIL = ITEMS.register("nanotyrannus_lancensis_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NANOTYRANNUS_LANCENSIS_RIBCAGE_FOSSIL = ITEMS.register("nanotyrannus_lancensis_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NANOTYRANNUS_LANCENSIS_ARM_FOSSIL = ITEMS.register("nanotyrannus_lancensis_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NANOTYRANNUS_LANCENSIS_LEG_FOSSIL = ITEMS.register("nanotyrannus_lancensis_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NANOTYRANNUS_LANCENSIS_DNA = ITEMS.register("nanotyrannus_lancensis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SUCHOMIMUS_TENERENSIS_SKULL_FOSSIL = ITEMS.register("suchomimus_tenerensis_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SUCHOMIMUS_TENERENSIS_VERTEBRAE_FOSSIL = ITEMS.register("suchomimus_tenerensis_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SUCHOMIMUS_TENERENSIS_RIBCAGE_FOSSIL = ITEMS.register("suchomimus_tenerensis_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SUCHOMIMUS_TENERENSIS_ARM_FOSSIL = ITEMS.register("suchomimus_tenerensis_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SUCHOMIMUS_TENERENSIS_LEG_FOSSIL = ITEMS.register("suchomimus_tenerensis_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SUCHOMIMUS_TENERENSIS_DNA = ITEMS.register("suchomimus_tenerensis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TYRANNOTITAN_CHUBUTENSIS_SKULL_FOSSIL = ITEMS.register("tyrannotitan_chubutensis_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANNOTITAN_CHUBUTENSIS_VERTEBRAE_FOSSIL = ITEMS.register("tyrannotitan_chubutensis_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANNOTITAN_CHUBUTENSIS_RIBCAGE_FOSSIL = ITEMS.register("tyrannotitan_chubutensis_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANNOTITAN_CHUBUTENSIS_ARM_FOSSIL = ITEMS.register("tyrannotitan_chubutensis_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANNOTITAN_CHUBUTENSIS_LEG_FOSSIL = ITEMS.register("tyrannotitan_chubutensis_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANNOTITAN_CHUBUTENSIS_DNA = ITEMS.register("tyrannotitan_chubutensis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> APATOSAURUS_AJAX_SKULL_FOSSIL = ITEMS.register("apatosaurus_ajax_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> APATOSAURUS_AJAX_VERTEBRAE_FOSSIL = ITEMS.register("apatosaurus_ajax_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> APATOSAURUS_AJAX_RIBCAGE_FOSSIL = ITEMS.register("apatosaurus_ajax_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> APATOSAURUS_AJAX_ARM_FOSSIL = ITEMS.register("apatosaurus_ajax_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> APATOSAURUS_AJAX_LEG_FOSSIL = ITEMS.register("apatosaurus_ajax_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> APATOSAURUS_AJAX_DNA = ITEMS.register("apatosaurus_ajax_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_SKULL_FOSSIL = ITEMS.register("kentrosaurus_aethiopicus_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_VERTEBRAE_FOSSIL = ITEMS.register("kentrosaurus_aethiopicus_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_PLATE_FOSSIL = ITEMS.register("kentrosaurus_aethiopicus_plate_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_RIBCAGE_FOSSIL = ITEMS.register("kentrosaurus_aethiopicus_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_ARM_FOSSIL = ITEMS.register("kentrosaurus_aethiopicus_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_LEG_FOSSIL = ITEMS.register("kentrosaurus_aethiopicus_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_THAGOMIZER_FOSSIL = ITEMS.register("kentrosaurus_aethiopicus_thagomizer_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KENTROSAURUS_AETHIOPICUS_DNA = ITEMS.register("kentrosaurus_aethiopicus_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_MEAT = ITEMS.register("pachycephalosaurus_wyomingensis_meat",
            () -> new Item(new Item.Properties().food(ModFoods.PACHYCEPHALOSAURUS_WYOMINGENSIS_MEAT)));
    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_COOKED_MEAT = ITEMS.register("pachycephalosaurus_wyomingensis_cooked_meat",
            () -> new Item(new Item.Properties().food(ModFoods.PACHYCEPHALOSAURUS_WYOMINGENSIS_COOKED_MEAT)));
    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_SKULL_FOSSIL = ITEMS.register("pachycephalosaurus_wyomingensis_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_VERTEBRAE_FOSSIL = ITEMS.register("pachycephalosaurus_wyomingensis_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_RIBCAGE_FOSSIL = ITEMS.register("pachycephalosaurus_wyomingensis_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_ARM_FOSSIL = ITEMS.register("pachycephalosaurus_wyomingensis_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_LEG_FOSSIL = ITEMS.register("pachycephalosaurus_wyomingensis_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PACHYCEPHALOSAURUS_WYOMINGENSIS_DNA = ITEMS.register("pachycephalosaurus_wyomingensis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> PENTACERATOPS_STERNBERGII_SKULL_FOSSIL = ITEMS.register("pentaceratops_sternbergii_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PENTACERATOPS_STERNBERGII_VERTEBRAE_FOSSIL = ITEMS.register("pentaceratops_sternbergii_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PENTACERATOPS_STERNBERGII_RIBCAGE_FOSSIL = ITEMS.register("pentaceratops_sternbergii_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PENTACERATOPS_STERNBERGII_ARM_FOSSIL = ITEMS.register("pentaceratops_sternbergii_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PENTACERATOPS_STERNBERGII_LEG_FOSSIL = ITEMS.register("pentaceratops_sternbergii_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PENTACERATOPS_STERNBERGII_DNA = ITEMS.register("pentaceratops_sternbergii_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STYRACOSAURUS_ALBERTENSIS_SKULL_FOSSIL = ITEMS.register("styracosaurus_albertensis_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STYRACOSAURUS_ALBERTENSIS_VERTEBRAE_FOSSIL = ITEMS.register("styracosaurus_albertensis_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STYRACOSAURUS_ALBERTENSIS_RIBCAGE_FOSSIL = ITEMS.register("styracosaurus_albertensis_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STYRACOSAURUS_ALBERTENSIS_ARM_FOSSIL = ITEMS.register("styracosaurus_albertensis_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STYRACOSAURUS_ALBERTENSIS_LEG_FOSSIL = ITEMS.register("styracosaurus_albertensis_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STYRACOSAURUS_ALBERTENSIS_DNA = ITEMS.register("styracosaurus_albertensis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> THESCELOSAURUS_NEGLECTUS_SKULL_FOSSIL = ITEMS.register("thescelosaurus_neglectus_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> THESCELOSAURUS_NEGLECTUS_VERTEBRAE_FOSSIL = ITEMS.register("thescelosaurus_neglectus_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> THESCELOSAURUS_NEGLECTUS_RIBCAGE_FOSSIL = ITEMS.register("thescelosaurus_neglectus_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> THESCELOSAURUS_NEGLECTUS_ARM_FOSSIL = ITEMS.register("thescelosaurus_neglectus_arm_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> THESCELOSAURUS_NEGLECTUS_LEG_FOSSIL = ITEMS.register("thescelosaurus_neglectus_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> THESCELOSAURUS_NEGLECTUS_DNA = ITEMS.register("thescelosaurus_neglectus_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CAIUAJARA_DOBRUSKII_SKULL_FOSSIL = ITEMS.register("caiuajara_dobruskii_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CAIUAJARA_DOBRUSKII_VERTEBRAE_FOSSIL = ITEMS.register("caiuajara_dobruskii_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CAIUAJARA_DOBRUSKII_RIBCAGE_FOSSIL = ITEMS.register("caiuajara_dobruskii_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CAIUAJARA_DOBRUSKII_WING_FOSSIL = ITEMS.register("caiuajara_dobruskii_wing_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CAIUAJARA_DOBRUSKII_LEG_FOSSIL = ITEMS.register("caiuajara_dobruskii_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CAIUAJARA_DOBRUSKII_DNA = ITEMS.register("caiuajara_dobruskii_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DIMORPHODON_MACRONYX_SKULL_FOSSIL = ITEMS.register("dimorphodon_macronyx_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIMORPHODON_MACRONYX_VERTEBRAE_FOSSIL = ITEMS.register("dimorphodon_macronyx_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIMORPHODON_MACRONYX_RIBCAGE_FOSSIL = ITEMS.register("dimorphodon_macronyx_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIMORPHODON_MACRONYX_WING_FOSSIL = ITEMS.register("dimorphodon_macronyx_wing_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIMORPHODON_MACRONYX_LEG_FOSSIL = ITEMS.register("dimorphodon_macronyx_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIMORPHODON_MACRONYX_DNA = ITEMS.register("dimorphodon_macronyx_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_MEAT = ITEMS.register("dsungaripterus_weii_meat",
            () -> new Item(new Item.Properties().food(ModFoods.DSUNGARIPTERUS_WEII_MEAT)));
    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_COOKED_MEAT = ITEMS.register("dsungaripterus_weii_cooked_meat",
            () -> new Item(new Item.Properties().food(ModFoods.DSUNGARIPTERUS_WEII_COOKED_MEAT)));
    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_SKULL_FOSSIL = ITEMS.register("dsungaripterus_weii_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_VERTEBRAE_FOSSIL = ITEMS.register("dsungaripterus_weii_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_RIBCAGE_FOSSIL = ITEMS.register("dsungaripterus_weii_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_WING_FOSSIL = ITEMS.register("dsungaripterus_weii_wing_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_LEG_FOSSIL = ITEMS.register("dsungaripterus_weii_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DSUNGARIPTERUS_WEII_DNA = ITEMS.register("dsungaripterus_weii_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TAPEJARA_WELLNHOFERI_SKULL_FOSSIL = ITEMS.register("tapejara_wellnhoferi_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TAPEJARA_WELLNHOFERI_VERTEBRAE_FOSSIL = ITEMS.register("tapejara_wellnhoferi_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TAPEJARA_WELLNHOFERI_RIBCAGE_FOSSIL = ITEMS.register("tapejara_wellnhoferi_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TAPEJARA_WELLNHOFERI_WING_FOSSIL = ITEMS.register("tapejara_wellnhoferi_wing_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TAPEJARA_WELLNHOFERI_LEG_FOSSIL = ITEMS.register("tapejara_wellnhoferi_leg_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TAPEJARA_WELLNHOFERI_DNA = ITEMS.register("tapejara_wellnhoferi_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ICHTHYODECTES_CTENODON_SKULL_FOSSIL = ITEMS.register("ichthyodectes_ctenodon_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYODECTES_CTENODON_VERTEBRAE_FOSSIL = ITEMS.register("ichthyodectes_ctenodon_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYODECTES_CTENODON_RIBCAGE_FOSSIL = ITEMS.register("ichthyodectes_ctenodon_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYODECTES_CTENODON_FIN_FOSSIL = ITEMS.register("ichthyodectes_ctenodon_fin_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYODECTES_CTENODON_DNA = ITEMS.register("ichthyodectes_ctenodon_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_SPAWN_EGG = ITEMS.register("ichthyosaurus_communis_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ICHTHYOSAURUS_COMMUNIS, 0xa5cbc8, 0x223438,
                    new Item.Properties()));

    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_SAC = ITEMS.register("ichthyosaurus_communis_sac",
           () -> new AquaticSacItem(new Item.Properties(),
                   () -> ModEntities.ICHTHYOSAURUS_COMMUNIS.get()));
    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_MEAT = ITEMS.register("ichthyosaurus_communis_meat",
            () -> new Item(new Item.Properties().food(ModFoods.ICHTHYOSAURUS_COMMUNIS_MEAT)));
    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_COOKED_MEAT = ITEMS.register("ichthyosaurus_communis_cooked_meat",
            () -> new Item(new Item.Properties().food(ModFoods.ICHTHYOSAURUS_COMMUNIS_COOKED_MEAT)));
    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_SKULL_FOSSIL = ITEMS.register("ichthyosaurus_communis_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_VERTEBRAE_FOSSIL = ITEMS.register("ichthyosaurus_communis_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_RIBCAGE_FOSSIL = ITEMS.register("ichthyosaurus_communis_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_FIN_FOSSIL = ITEMS.register("ichthyosaurus_communis_fin_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICHTHYOSAURUS_COMMUNIS_DNA = ITEMS.register("ichthyosaurus_communis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> KNIGHTIA_EOCAENA_STONE_SLAB = ITEMS.register("knightia_eocaena_stone_slab",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KNIGHTIA_EOCAENA_DNA = ITEMS.register("knightia_eocaena_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TYLOSAURUS_PRORIGER_SPAWN_EGG = ITEMS.register("tylosaurus_proriger_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TYLOSAURUS_PRORIGER, 0x92573a, 0x251912,
                    new Item.Properties()));

    public static final RegistryObject<Item> TYLOSAURUS_PRORIGER_SKULL_FOSSIL = ITEMS.register("tylosaurus_proriger_skull_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYLOSAURUS_PRORIGER_VERTEBRAE_FOSSIL = ITEMS.register("tylosaurus_proriger_vertebrae_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYLOSAURUS_PRORIGER_RIBCAGE_FOSSIL = ITEMS.register("tylosaurus_proriger_ribcage_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYLOSAURUS_PRORIGER_FIN_FOSSIL = ITEMS.register("tylosaurus_proriger_fin_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYLOSAURUS_PRORIGER_DNA = ITEMS.register("tylosaurus_proriger_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MEGALOGRAPTUS_OHIOENSIS_SPAWN_EGG = ITEMS.register("megalograptus_ohioensis_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MEGALOGRAPTUS_OHIOENSIS, 0x2d407b, 0xab4a3d,
                    new Item.Properties()));

    public static final RegistryObject<Item> MEGALOGRAPTUS_OHIOENSIS_STONE_SLAB = ITEMS.register("megalograptus_ohioensis_stone_slab",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MEGALOGRAPTUS_OHIOENSIS_DNA = ITEMS.register("megalograptus_ohioensis_dna",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> LIMESTONE_ANIMAL_FOSSIL = ITEMS.register("limestone_animal_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LIMESTONE_PLANT_FOSSIL = ITEMS.register("limestone_plant_fossil",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CAMBRIAN_ANIMAL_TISSUE = ITEMS.register("cambrian_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ORDOVICIAN_ANIMAL_TISSUE = ITEMS.register("ordovician_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SILURIAN_ANIMAL_TISSUE = ITEMS.register("silurian_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEVONIAN_ANIMAL_TISSUE = ITEMS.register("devonian_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CARBONIFEROUS_ANIMAL_TISSUE = ITEMS.register("carboniferous_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PERMIAN_ANIMAL_TISSUE = ITEMS.register("permian_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TRIASSIC_ANIMAL_TISSUE = ITEMS.register("triassic_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> JURASSIC_ANIMAL_TISSUE = ITEMS.register("jurassic_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CRETACEOUS_ANIMAL_TISSUE = ITEMS.register("cretaceous_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PALEOGENE_ANIMAL_TISSUE = ITEMS.register("paleogene_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NEOGENE_ANIMAL_TISSUE = ITEMS.register("neogene_animal_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> QUATERNARY_ANIMAL_TISSUE = ITEMS.register("quaternary_animal_tissue",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CAMBRIAN_PLANT_TISSUE = ITEMS.register("cambrian_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ORDOVICIAN_PLANT_TISSUE = ITEMS.register("ordovician_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SILURIAN_PLANT_TISSUE = ITEMS.register("silurian_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEVONIAN_PLANT_TISSUE = ITEMS.register("devonian_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CARBONIFEROUS_PLANT_TISSUE = ITEMS.register("carboniferous_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PERMIAN_PLANT_TISSUE = ITEMS.register("permian_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TRIASSIC_PLANT_TISSUE = ITEMS.register("triassic_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> JURASSIC_PLANT_TISSUE = ITEMS.register("jurassic_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CRETACEOUS_PLANT_TISSUE = ITEMS.register("cretaceous_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PALEOGENE_PLANT_TISSUE = ITEMS.register("paleogene_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NEOGENE_PLANT_TISSUE = ITEMS.register("neogene_plant_tissue",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> QUATERNARY_PLANT_TISSUE = ITEMS.register("quaternary_plant_tissue",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
