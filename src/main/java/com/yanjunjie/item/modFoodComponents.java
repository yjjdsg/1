package com.yanjunjie.item;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;

public class modFoodComponents {
    public static final FoodComponent ice_cake=new FoodComponent.Builder().hunger(3).saturationModifier(0.3f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST,200),1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION,200),1.0f).build();
    public static final FoodComponent corn=new FoodComponent.Builder().hunger(1).saturationModifier(0.1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE,200),0.9f).build();
}
