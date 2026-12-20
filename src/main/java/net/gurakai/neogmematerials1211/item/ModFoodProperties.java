package net.gurakai.neogmematerials1211.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModFoodProperties {
    public static final FoodProperties GURALLOY_APPLE_PROPERTIES = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.2f)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 6000,4),1f)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 1200,4),1f)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,300,1),1f)
            .alwaysEdible()
            .build();

    public static final FoodProperties THE_RAREST_STEAK_PROPERTIES = new FoodProperties(
            20,
            10f,
            false,
            3.6f,
            Optional.empty(),
            List.of(
                    new FoodProperties.PossibleEffect(
                            () -> new MobEffectInstance(MobEffects.CONFUSION,200),1f
                    ),
                    new FoodProperties.PossibleEffect(
                            () -> new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,200),1f
                    ),
                    new FoodProperties.PossibleEffect(
                            () -> new MobEffectInstance(MobEffects.POISON,200),0.05f
                    )
            )
    );
}
