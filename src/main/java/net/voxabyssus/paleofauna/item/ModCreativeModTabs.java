package net.voxabyssus.paleofauna.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.block.ModBlocks;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Paleofauna.MOD_ID);

    public static final RegistryObject<CreativeModeTab> PALEOFAUNA_TAB = CREATIVE_MODE_TABS.register("paleofauna_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.GUANLONG_WUCAII_SKULL_FOSSIL.get()))
                    .title(Component.translatable("creativetab.paleofauna_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModBlocks.EXTRACTOR.get());

                        pOutput.accept(ModBlocks.STONE_FOSSIL.get());
                        pOutput.accept(ModBlocks.SANDSTONE_FOSSIL.get());
                        pOutput.accept(ModBlocks.RED_SANDSTONE_FOSSIL.get());
                        pOutput.accept(ModBlocks.DEEPSLATE_FOSSIL.get());
                        pOutput.accept(ModBlocks.TUFF_FOSSIL.get());
                        pOutput.accept(ModBlocks.CALCITE_FOSSIL.get());
                        pOutput.accept(ModBlocks.LIMESTONE_FOSSIL.get());

                        pOutput.accept(ModItems.LIMESTONE_ANIMAL_FOSSIL.get());
                        pOutput.accept(ModItems.LIMESTONE_PLANT_FOSSIL.get());

                        pOutput.accept(ModItems.CAMBRIAN_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.ORDOVICIAN_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.SILURIAN_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.DEVONIAN_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.CARBONIFEROUS_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.PERMIAN_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.TRIASSIC_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.JURASSIC_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.CRETACEOUS_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.PALEOGENE_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.NEOGENE_ANIMAL_TISSUE.get());
                        pOutput.accept(ModItems.QUATERNARY_ANIMAL_TISSUE.get());

                        pOutput.accept(ModItems.CAMBRIAN_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.ORDOVICIAN_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.SILURIAN_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.DEVONIAN_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.CARBONIFEROUS_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.PERMIAN_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.TRIASSIC_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.JURASSIC_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.CRETACEOUS_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.PALEOGENE_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.NEOGENE_PLANT_TISSUE.get());
                        pOutput.accept(ModItems.QUATERNARY_PLANT_TISSUE.get());

                        pOutput.accept(ModItems.DEINONYCHUS_ANTIRRHOPUS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.DEINONYCHUS_ANTIRRHOPUS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.DEINONYCHUS_ANTIRRHOPUS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.DEINONYCHUS_ANTIRRHOPUS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.DEINONYCHUS_ANTIRRHOPUS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.GUANLONG_WUCAII_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.GUANLONG_WUCAII_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.GUANLONG_WUCAII_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.GUANLONG_WUCAII_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.GUANLONG_WUCAII_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.NANOTYRANNUS_LANCENSIS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.NANOTYRANNUS_LANCENSIS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.NANOTYRANNUS_LANCENSIS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.NANOTYRANNUS_LANCENSIS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.NANOTYRANNUS_LANCENSIS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.SUCHOMIMUS_TENERENSIS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.SUCHOMIMUS_TENERENSIS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.SUCHOMIMUS_TENERENSIS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.SUCHOMIMUS_TENERENSIS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.SUCHOMIMUS_TENERENSIS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.TYRANNOTITAN_CHUBUTENSIS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.TYRANNOTITAN_CHUBUTENSIS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.TYRANNOTITAN_CHUBUTENSIS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.TYRANNOTITAN_CHUBUTENSIS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.TYRANNOTITAN_CHUBUTENSIS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.APATOSAURUS_AJAX_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.APATOSAURUS_AJAX_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.APATOSAURUS_AJAX_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.APATOSAURUS_AJAX_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.APATOSAURUS_AJAX_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_PLATE_FOSSIL.get());
                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_LEG_FOSSIL.get());
                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_THAGOMIZER_FOSSIL.get());

                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_MEAT.get());
                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_COOKED_MEAT.get());
                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.PENTACERATOPS_STERNBERGII_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.PENTACERATOPS_STERNBERGII_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.PENTACERATOPS_STERNBERGII_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.PENTACERATOPS_STERNBERGII_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.PENTACERATOPS_STERNBERGII_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.STYRACOSAURUS_ALBERTENSIS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.STYRACOSAURUS_ALBERTENSIS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.STYRACOSAURUS_ALBERTENSIS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.STYRACOSAURUS_ALBERTENSIS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.STYRACOSAURUS_ALBERTENSIS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.THESCELOSAURUS_NEGLECTUS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.THESCELOSAURUS_NEGLECTUS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.THESCELOSAURUS_NEGLECTUS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.THESCELOSAURUS_NEGLECTUS_ARM_FOSSIL.get());
                        pOutput.accept(ModItems.THESCELOSAURUS_NEGLECTUS_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.CAIUAJARA_DOBRUSKII_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.CAIUAJARA_DOBRUSKII_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.CAIUAJARA_DOBRUSKII_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.CAIUAJARA_DOBRUSKII_WING_FOSSIL.get());
                        pOutput.accept(ModItems.CAIUAJARA_DOBRUSKII_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.DIMORPHODON_MACRONYX_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.DIMORPHODON_MACRONYX_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.DIMORPHODON_MACRONYX_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.DIMORPHODON_MACRONYX_WING_FOSSIL.get());
                        pOutput.accept(ModItems.DIMORPHODON_MACRONYX_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_MEAT.get());
                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_COOKED_MEAT.get());
                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_WING_FOSSIL.get());
                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.TAPEJARA_WELLNHOFERI_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.TAPEJARA_WELLNHOFERI_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.TAPEJARA_WELLNHOFERI_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.TAPEJARA_WELLNHOFERI_WING_FOSSIL.get());
                        pOutput.accept(ModItems.TAPEJARA_WELLNHOFERI_LEG_FOSSIL.get());

                        pOutput.accept(ModItems.ICHTHYODECTES_CTENODON_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.ICHTHYODECTES_CTENODON_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.ICHTHYODECTES_CTENODON_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.ICHTHYODECTES_CTENODON_FIN_FOSSIL.get());

                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_MEAT.get());
                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_COOKED_MEAT.get());
                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_FIN_FOSSIL.get());

                        pOutput.accept(ModItems.KNIGHTIA_EOCAENA_STONE_SLAB.get());

                        pOutput.accept(ModItems.TYLOSAURUS_PRORIGER_SKULL_FOSSIL.get());
                        pOutput.accept(ModItems.TYLOSAURUS_PRORIGER_VERTEBRAE_FOSSIL.get());
                        pOutput.accept(ModItems.TYLOSAURUS_PRORIGER_RIBCAGE_FOSSIL.get());
                        pOutput.accept(ModItems.TYLOSAURUS_PRORIGER_FIN_FOSSIL.get());

                        pOutput.accept(ModItems.MEGALOGRAPTUS_OHIOENSIS_STONE_SLAB.get());

                        pOutput.accept(ModItems.DEINONYCHUS_ANTIRRHOPUS_DNA.get());
                        pOutput.accept(ModItems.GUANLONG_WUCAII_DNA.get());
                        pOutput.accept(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_DNA.get());
                        pOutput.accept(ModItems.NANOTYRANNUS_LANCENSIS_DNA.get());
                        pOutput.accept(ModItems.SUCHOMIMUS_TENERENSIS_DNA.get());
                        pOutput.accept(ModItems.TYRANNOTITAN_CHUBUTENSIS_DNA.get());

                        pOutput.accept(ModItems.APATOSAURUS_AJAX_DNA.get());
                        pOutput.accept(ModItems.KENTROSAURUS_AETHIOPICUS_DNA.get());
                        pOutput.accept(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_DNA.get());
                        pOutput.accept(ModItems.PENTACERATOPS_STERNBERGII_DNA.get());
                        pOutput.accept(ModItems.STYRACOSAURUS_ALBERTENSIS_DNA.get());
                        pOutput.accept(ModItems.THESCELOSAURUS_NEGLECTUS_DNA.get());

                        pOutput.accept(ModItems.CAIUAJARA_DOBRUSKII_DNA.get());
                        pOutput.accept(ModItems.DIMORPHODON_MACRONYX_DNA.get());
                        pOutput.accept(ModItems.DSUNGARIPTERUS_WEII_DNA.get());
                        pOutput.accept(ModItems.TAPEJARA_WELLNHOFERI_DNA.get());

                        pOutput.accept(ModItems.ICHTHYODECTES_CTENODON_DNA.get());
                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_DNA.get());
                        pOutput.accept(ModItems.KNIGHTIA_EOCAENA_DNA.get());
                        pOutput.accept(ModItems.TYLOSAURUS_PRORIGER_DNA.get());

                        pOutput.accept(ModItems.MEGALOGRAPTUS_OHIOENSIS_DNA.get());

                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_SAC.get());

                        pOutput.accept(ModItems.DEINONYCHUS_ANTIRRHOPUS_SPAWN_EGG.get());
                        pOutput.accept(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_SPAWN_EGG.get());

                        pOutput.accept(ModItems.ICHTHYOSAURUS_COMMUNIS_SPAWN_EGG.get());
                        pOutput.accept(ModItems.TYLOSAURUS_PRORIGER_SPAWN_EGG.get());

                        pOutput.accept(ModItems.MEGALOGRAPTUS_OHIOENSIS_SPAWN_EGG.get());

                        pOutput.accept(ModBlocks.LIMESTONE.get());
                        pOutput.accept(ModBlocks.LIMESTONE_STAIRS.get());
                        pOutput.accept(ModBlocks.LIMESTONE_SLAB.get());
                        pOutput.accept(ModBlocks.COBBLED_LIMESTONE.get());
                        pOutput.accept(ModBlocks.COBBLED_LIMESTONE_STAIRS.get());
                        pOutput.accept(ModBlocks.COBBLED_LIMESTONE_SLAB.get());
                        pOutput.accept(ModBlocks.COBBLED_LIMESTONE_WALL.get());
                        pOutput.accept(ModBlocks.LIMESTONE_BRICKS.get());
                        pOutput.accept(ModBlocks.LIMESTONE_BRICKS_STAIRS.get());
                        pOutput.accept(ModBlocks.LIMESTONE_BRICKS_SLAB.get());
                        pOutput.accept(ModBlocks.LIMESTONE_BRICKS_WALL.get());
                        pOutput.accept(ModBlocks.POLISHED_LIMESTONE.get());
                        pOutput.accept(ModBlocks.POLISHED_LIMESTONE_STAIRS.get());
                        pOutput.accept(ModBlocks.POLISHED_LIMESTONE_SLAB.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}
