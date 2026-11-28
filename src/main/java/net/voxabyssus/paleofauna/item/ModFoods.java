package net.voxabyssus.paleofauna.item;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties PACHYCEPHALOSAURUS_WYOMINGENSIS_MEAT = new FoodProperties.Builder()
        .meat()
        .nutrition(3)
        .saturationMod(0.2f).build();

    public static final FoodProperties PACHYCEPHALOSAURUS_WYOMINGENSIS_COOKED_MEAT = new FoodProperties.Builder()
            .meat()
            .nutrition(6)
            .saturationMod(0.4f).build();

    public static final FoodProperties DSUNGARIPTERUS_WEII_MEAT = new FoodProperties.Builder()
            .meat()
            .nutrition(2)
            .saturationMod(0.2f).build();

    public static final FoodProperties DSUNGARIPTERUS_WEII_COOKED_MEAT = new FoodProperties.Builder()
            .meat()
            .nutrition(4)
            .saturationMod(0.4f).build();

    public static final FoodProperties ICHTHYOSAURUS_COMMUNIS_MEAT = new FoodProperties.Builder()
            .meat()
            .nutrition(2)
            .saturationMod(0.2f).build();

    public static final FoodProperties ICHTHYOSAURUS_COMMUNIS_COOKED_MEAT = new FoodProperties.Builder()
            .meat()
            .nutrition(4)
            .saturationMod(0.4f).build();


}
