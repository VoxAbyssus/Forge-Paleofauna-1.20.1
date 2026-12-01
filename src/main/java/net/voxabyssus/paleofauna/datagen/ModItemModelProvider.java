package net.voxabyssus.paleofauna.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.voxabyssus.paleofauna.Paleofauna;
import net.voxabyssus.paleofauna.block.ModBlocks;
import net.voxabyssus.paleofauna.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Paleofauna.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.DEINONYCHUS_ANTIRRHOPUS_SKULL_FOSSIL);
        simpleItem(ModItems.DEINONYCHUS_ANTIRRHOPUS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.DEINONYCHUS_ANTIRRHOPUS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.DEINONYCHUS_ANTIRRHOPUS_ARM_FOSSIL);
        simpleItem(ModItems.DEINONYCHUS_ANTIRRHOPUS_LEG_FOSSIL);
        simpleItem(ModItems.DEINONYCHUS_ANTIRRHOPUS_DNA);
        withExistingParent(ModItems.DEINONYCHUS_ANTIRRHOPUS_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));

        simpleItem(ModItems.GUANLONG_WUCAII_SKULL_FOSSIL);
        simpleItem(ModItems.GUANLONG_WUCAII_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.GUANLONG_WUCAII_RIBCAGE_FOSSIL);
        simpleItem(ModItems.GUANLONG_WUCAII_ARM_FOSSIL);
        simpleItem(ModItems.GUANLONG_WUCAII_LEG_FOSSIL);
        simpleItem(ModItems.GUANLONG_WUCAII_DNA);

        simpleItem(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_SKULL_FOSSIL);
        simpleItem(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_ARM_FOSSIL);
        simpleItem(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_LEG_FOSSIL);
        simpleItem(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_DNA);
        withExistingParent(ModItems.HERRERASAURUS_ISCHIGUALASTENSIS_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));

        simpleItem(ModItems.NANOTYRANNUS_LANCENSIS_SKULL_FOSSIL);
        simpleItem(ModItems.NANOTYRANNUS_LANCENSIS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.NANOTYRANNUS_LANCENSIS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.NANOTYRANNUS_LANCENSIS_ARM_FOSSIL);
        simpleItem(ModItems.NANOTYRANNUS_LANCENSIS_LEG_FOSSIL);
        simpleItem(ModItems.NANOTYRANNUS_LANCENSIS_DNA);

        simpleItem(ModItems.SUCHOMIMUS_TENERENSIS_SKULL_FOSSIL);
        simpleItem(ModItems.SUCHOMIMUS_TENERENSIS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.SUCHOMIMUS_TENERENSIS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.SUCHOMIMUS_TENERENSIS_ARM_FOSSIL);
        simpleItem(ModItems.SUCHOMIMUS_TENERENSIS_LEG_FOSSIL);
        simpleItem(ModItems.SUCHOMIMUS_TENERENSIS_DNA);

        simpleItem(ModItems.TYRANNOTITAN_CHUBUTENSIS_SKULL_FOSSIL);
        simpleItem(ModItems.TYRANNOTITAN_CHUBUTENSIS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.TYRANNOTITAN_CHUBUTENSIS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.TYRANNOTITAN_CHUBUTENSIS_ARM_FOSSIL);
        simpleItem(ModItems.TYRANNOTITAN_CHUBUTENSIS_LEG_FOSSIL);
        simpleItem(ModItems.TYRANNOTITAN_CHUBUTENSIS_DNA);

        simpleItem(ModItems.APATOSAURUS_AJAX_SKULL_FOSSIL);
        simpleItem(ModItems.APATOSAURUS_AJAX_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.APATOSAURUS_AJAX_RIBCAGE_FOSSIL);
        simpleItem(ModItems.APATOSAURUS_AJAX_ARM_FOSSIL);
        simpleItem(ModItems.APATOSAURUS_AJAX_LEG_FOSSIL);
        simpleItem(ModItems.APATOSAURUS_AJAX_DNA);

        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_SKULL_FOSSIL);
        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_PLATE_FOSSIL);
        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_ARM_FOSSIL);
        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_LEG_FOSSIL);
        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_THAGOMIZER_FOSSIL);
        simpleItem(ModItems.KENTROSAURUS_AETHIOPICUS_DNA);

        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_SKULL_FOSSIL);
        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_ARM_FOSSIL);
        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_LEG_FOSSIL);
        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_MEAT);
        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_COOKED_MEAT);
        simpleItem(ModItems.PACHYCEPHALOSAURUS_WYOMINGENSIS_DNA);

        simpleItem(ModItems.PENTACERATOPS_STERNBERGII_SKULL_FOSSIL);
        simpleItem(ModItems.PENTACERATOPS_STERNBERGII_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.PENTACERATOPS_STERNBERGII_RIBCAGE_FOSSIL);
        simpleItem(ModItems.PENTACERATOPS_STERNBERGII_ARM_FOSSIL);
        simpleItem(ModItems.PENTACERATOPS_STERNBERGII_LEG_FOSSIL);
        simpleItem(ModItems.PENTACERATOPS_STERNBERGII_DNA);

        simpleItem(ModItems.STYRACOSAURUS_ALBERTENSIS_SKULL_FOSSIL);
        simpleItem(ModItems.STYRACOSAURUS_ALBERTENSIS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.STYRACOSAURUS_ALBERTENSIS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.STYRACOSAURUS_ALBERTENSIS_ARM_FOSSIL);
        simpleItem(ModItems.STYRACOSAURUS_ALBERTENSIS_LEG_FOSSIL);
        simpleItem(ModItems.STYRACOSAURUS_ALBERTENSIS_DNA);

        simpleItem(ModItems.THESCELOSAURUS_NEGLECTUS_SKULL_FOSSIL);
        simpleItem(ModItems.THESCELOSAURUS_NEGLECTUS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.THESCELOSAURUS_NEGLECTUS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.THESCELOSAURUS_NEGLECTUS_ARM_FOSSIL);
        simpleItem(ModItems.THESCELOSAURUS_NEGLECTUS_LEG_FOSSIL);
        simpleItem(ModItems.THESCELOSAURUS_NEGLECTUS_DNA);

        simpleItem(ModItems.CAIUAJARA_DOBRUSKII_SKULL_FOSSIL);
        simpleItem(ModItems.CAIUAJARA_DOBRUSKII_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.CAIUAJARA_DOBRUSKII_RIBCAGE_FOSSIL);
        simpleItem(ModItems.CAIUAJARA_DOBRUSKII_WING_FOSSIL);
        simpleItem(ModItems.CAIUAJARA_DOBRUSKII_LEG_FOSSIL);
        simpleItem(ModItems.CAIUAJARA_DOBRUSKII_DNA);

        simpleItem(ModItems.DIMORPHODON_MACRONYX_SKULL_FOSSIL);
        simpleItem(ModItems.DIMORPHODON_MACRONYX_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.DIMORPHODON_MACRONYX_RIBCAGE_FOSSIL);
        simpleItem(ModItems.DIMORPHODON_MACRONYX_WING_FOSSIL);
        simpleItem(ModItems.DIMORPHODON_MACRONYX_LEG_FOSSIL);
        simpleItem(ModItems.DIMORPHODON_MACRONYX_DNA);

        simpleItem(ModItems.DSUNGARIPTERUS_WEII_SKULL_FOSSIL);
        simpleItem(ModItems.DSUNGARIPTERUS_WEII_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.DSUNGARIPTERUS_WEII_RIBCAGE_FOSSIL);
        simpleItem(ModItems.DSUNGARIPTERUS_WEII_WING_FOSSIL);
        simpleItem(ModItems.DSUNGARIPTERUS_WEII_LEG_FOSSIL);
        simpleItem(ModItems.DSUNGARIPTERUS_WEII_MEAT);
        simpleItem(ModItems.DSUNGARIPTERUS_WEII_COOKED_MEAT);
        simpleItem(ModItems.DSUNGARIPTERUS_WEII_DNA);

        simpleItem(ModItems.TAPEJARA_WELLNHOFERI_SKULL_FOSSIL);
        simpleItem(ModItems.TAPEJARA_WELLNHOFERI_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.TAPEJARA_WELLNHOFERI_RIBCAGE_FOSSIL);
        simpleItem(ModItems.TAPEJARA_WELLNHOFERI_WING_FOSSIL);
        simpleItem(ModItems.TAPEJARA_WELLNHOFERI_LEG_FOSSIL);
        simpleItem(ModItems.TAPEJARA_WELLNHOFERI_DNA);

        simpleItem(ModItems.ICHTHYODECTES_CTENODON_SKULL_FOSSIL);
        simpleItem(ModItems.ICHTHYODECTES_CTENODON_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.ICHTHYODECTES_CTENODON_RIBCAGE_FOSSIL);
        simpleItem(ModItems.ICHTHYODECTES_CTENODON_FIN_FOSSIL);
        simpleItem(ModItems.ICHTHYODECTES_CTENODON_DNA);

        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_SKULL_FOSSIL);
        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_RIBCAGE_FOSSIL);
        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_FIN_FOSSIL);
        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_MEAT);
        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_COOKED_MEAT);
        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_DNA);
        simpleItem(ModItems.ICHTHYOSAURUS_COMMUNIS_SAC);
        withExistingParent(ModItems.ICHTHYOSAURUS_COMMUNIS_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));

        simpleItem(ModItems.KNIGHTIA_EOCAENA_STONE_SLAB);
        simpleItem(ModItems.KNIGHTIA_EOCAENA_DNA);

        simpleItem(ModItems.TYLOSAURUS_PRORIGER_SKULL_FOSSIL);
        simpleItem(ModItems.TYLOSAURUS_PRORIGER_VERTEBRAE_FOSSIL);
        simpleItem(ModItems.TYLOSAURUS_PRORIGER_RIBCAGE_FOSSIL);
        simpleItem(ModItems.TYLOSAURUS_PRORIGER_FIN_FOSSIL);
        simpleItem(ModItems.TYLOSAURUS_PRORIGER_DNA);
        withExistingParent(ModItems.TYLOSAURUS_PRORIGER_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));

        simpleItem(ModItems.MEGALOGRAPTUS_OHIOENSIS_STONE_SLAB);
        simpleItem(ModItems.MEGALOGRAPTUS_OHIOENSIS_DNA);
        withExistingParent(ModItems.MEGALOGRAPTUS_OHIOENSIS_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));

        simpleItem(ModItems.LIMESTONE_ANIMAL_FOSSIL);
        simpleItem(ModItems.LIMESTONE_PLANT_FOSSIL);

        simpleItem(ModItems.CAMBRIAN_ANIMAL_TISSUE);
        simpleItem(ModItems.ORDOVICIAN_ANIMAL_TISSUE);
        simpleItem(ModItems.SILURIAN_ANIMAL_TISSUE);
        simpleItem(ModItems.DEVONIAN_ANIMAL_TISSUE);
        simpleItem(ModItems.CARBONIFEROUS_ANIMAL_TISSUE);
        simpleItem(ModItems.PERMIAN_ANIMAL_TISSUE);
        simpleItem(ModItems.TRIASSIC_ANIMAL_TISSUE);
        simpleItem(ModItems.JURASSIC_ANIMAL_TISSUE);
        simpleItem(ModItems.CRETACEOUS_ANIMAL_TISSUE);
        simpleItem(ModItems.PALEOGENE_ANIMAL_TISSUE);
        simpleItem(ModItems.NEOGENE_ANIMAL_TISSUE);
        simpleItem(ModItems.QUATERNARY_ANIMAL_TISSUE);

        simpleItem(ModItems.CAMBRIAN_PLANT_TISSUE);
        simpleItem(ModItems.ORDOVICIAN_PLANT_TISSUE);
        simpleItem(ModItems.SILURIAN_PLANT_TISSUE);
        simpleItem(ModItems.DEVONIAN_PLANT_TISSUE);
        simpleItem(ModItems.CARBONIFEROUS_PLANT_TISSUE);
        simpleItem(ModItems.PERMIAN_PLANT_TISSUE);
        simpleItem(ModItems.TRIASSIC_PLANT_TISSUE);
        simpleItem(ModItems.JURASSIC_PLANT_TISSUE);
        simpleItem(ModItems.CRETACEOUS_PLANT_TISSUE);
        simpleItem(ModItems.PALEOGENE_PLANT_TISSUE);
        simpleItem(ModItems.NEOGENE_PLANT_TISSUE);
        simpleItem(ModItems.QUATERNARY_PLANT_TISSUE);

        evenSimplerBlockItem(ModBlocks.LIMESTONE_STAIRS);
        evenSimplerBlockItem(ModBlocks.LIMESTONE_SLAB);
        evenSimplerBlockItem(ModBlocks.COBBLED_LIMESTONE_STAIRS);
        evenSimplerBlockItem(ModBlocks.COBBLED_LIMESTONE_SLAB);
        evenSimplerBlockItem(ModBlocks.LIMESTONE_BRICKS_STAIRS);
        evenSimplerBlockItem(ModBlocks.LIMESTONE_BRICKS_SLAB);
        evenSimplerBlockItem(ModBlocks.POLISHED_LIMESTONE_STAIRS);
        evenSimplerBlockItem(ModBlocks.POLISHED_LIMESTONE_SLAB);

        getBuilder("extractor")
                .parent(new ModelFile.UncheckedModelFile("builtin/entity"));

        wallItem(ModBlocks.COBBLED_LIMESTONE_WALL, ModBlocks.COBBLED_LIMESTONE);
        wallItem(ModBlocks.LIMESTONE_BRICKS_WALL, ModBlocks.LIMESTONE_BRICKS);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.tryParse("item/generated")).texture("layer0",
                ResourceLocation.tryBuild(Paleofauna.MOD_ID, "item/" + item.getId().getPath()));
    }

    public void evenSimplerBlockItem(RegistryObject<Block> block) {
        this.withExistingParent(Paleofauna.MOD_ID + ":" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath()));
    }

    public void wallItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/wall_inventory"))
                .texture("wall", ResourceLocation.fromNamespaceAndPath(Paleofauna.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }
}
