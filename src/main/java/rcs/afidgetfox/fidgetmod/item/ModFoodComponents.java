package rcs.afidgetfox.fidgetmod.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ModFoodComponents {
    public static final FoodComponent VALLEY_MIST = new FoodComponent.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 4800, 2),1f)
            .alwaysEdible()
            .build();
    public static final FoodComponent MOON_CHEESE = new FoodComponent.Builder()
            .nutrition(1)
            .saturationModifier(0.25f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 4800, 2),1f)
            .alwaysEdible()
            .build();
}