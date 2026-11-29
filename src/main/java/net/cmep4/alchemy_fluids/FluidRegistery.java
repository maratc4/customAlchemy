package net.cmep4.alchemy_fluids;

import net.cmep4.alchemy_fluids.fluids.mixed_effects.TurtleMasterPotionFluid;
import net.cmep4.alchemy_fluids.fluids.negative_effects.HarmingPotionFluid;
import net.cmep4.alchemy_fluids.fluids.negative_effects.PoisonPotionFluid;
import net.cmep4.alchemy_fluids.fluids.negative_effects.SlownessPotionFluid;
import net.cmep4.alchemy_fluids.fluids.negative_effects.WeaknessPotionFluid;
import net.cmep4.alchemy_fluids.fluids.positive_effects.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

public final class FluidRegistery {
    public static final FlowingFluid FLOWING_TURTLE_MASTER_POTION = register(TurtleMasterPotionFluid.Flowing.id, new TurtleMasterPotionFluid.Flowing());
    public static final FlowingFluid TURTLE_MASTER_POTION = register(TurtleMasterPotionFluid.Source.id, new TurtleMasterPotionFluid.Source());
    public static final FlowingFluid FLOWING_HARMING_POTION = register(HarmingPotionFluid.Flowing.id, new HarmingPotionFluid.Flowing());
    public static final FlowingFluid HARMING_POTION = register(HarmingPotionFluid.Source.id, new HarmingPotionFluid.Source());
    public static final FlowingFluid FLOWING_POISON_POTION = register(PoisonPotionFluid.Flowing.id, new PoisonPotionFluid.Flowing());
    public static final FlowingFluid POISON_POTION = register(PoisonPotionFluid.Source.id, new PoisonPotionFluid.Source());
    public static final FlowingFluid FLOWING_SLOWNESS_POTION = register(SlownessPotionFluid.Flowing.id, new SlownessPotionFluid.Flowing());
    public static final FlowingFluid SLOWNESS_POTION = register(SlownessPotionFluid.Source.id, new SlownessPotionFluid.Source());
    public static final FlowingFluid FLOWING_WEAKNESS_POTION = register(WeaknessPotionFluid.Flowing.id, new WeaknessPotionFluid.Flowing());
    public static final FlowingFluid WEAKNESS_POTION = register(WeaknessPotionFluid.Source.id, new WeaknessPotionFluid.Source());
    public static final FlowingFluid FLOWING_FIRE_RESISTANCE_POTION = register(FireResistancePotionFluid.Flowing.id, new FireResistancePotionFluid.Flowing());
    public static final FlowingFluid FIRE_RESISTANCE_POTION = register(FireResistancePotionFluid.Source.id, new FireResistancePotionFluid.Source());
    public static final FlowingFluid FLOWING_HEALING_POTION = register(HealingPotionFluid.Flowing.id, new HealingPotionFluid.Flowing());
    public static final FlowingFluid HEALING_POTION = register(HealingPotionFluid.Source.id, new HealingPotionFluid.Source());
    public static final FlowingFluid FLOWING_INVISIBILITY_POTION = register(InvisibilityPotionFluid.Flowing.id, new InvisibilityPotionFluid.Flowing());
    public static final FlowingFluid INVISIBILITY_POTION = register(InvisibilityPotionFluid.Source.id, new InvisibilityPotionFluid.Source());
    public static final FlowingFluid FLOWING_LEAPING_POTION = register(LeapingPotionFluid.Flowing.id, new LeapingPotionFluid.Flowing());
    public static final FlowingFluid LEAPING_POTION = register(LeapingPotionFluid.Source.id, new LeapingPotionFluid.Source());
    public static final FlowingFluid FLOWING_NIGHT_VISION_POTION = register(NightVisionPotionFluid.Flowing.id, new NightVisionPotionFluid.Flowing());
    public static final FlowingFluid NIGHT_VISION_POTION = register(NightVisionPotionFluid.Source.id, new NightVisionPotionFluid.Source());
    public static final FlowingFluid FLOWING_REGENERATION_POTION = register(RegenerationPotionFluid.Flowing.id, new RegenerationPotionFluid.Flowing());
    public static final FlowingFluid REGENERATION_POTION = register(RegenerationPotionFluid.Source.id, new RegenerationPotionFluid.Source());
    public static final FlowingFluid FLOWING_SLOW_FALLING_POTION = register(SlowFallingPotionFluid.Flowing.id, new SlowFallingPotionFluid.Flowing());
    public static final FlowingFluid SLOW_FALLING_POTION = register(SlowFallingPotionFluid.Source.id, new SlowFallingPotionFluid.Source());
    public static final FlowingFluid FLOWING_STRENGTH_POTION = register(StrengthPotionFluid.Flowing.id, new StrengthPotionFluid.Flowing());
    public static final FlowingFluid STRENGTH_POTION = register(StrengthPotionFluid.Source.id, new StrengthPotionFluid.Source());
    public static final FlowingFluid FLOWING_SWIFTNESS_POTION = register(SwiftnessPotionFluid.Flowing.id, new SwiftnessPotionFluid.Flowing());
    public static final FlowingFluid SWIFTNESS_POTION = register(SwiftnessPotionFluid.Source.id, new SwiftnessPotionFluid.Source());
    public static final FlowingFluid FLOWING_WATER_BREATHING_POTION = register(WaterBreathingPotionFluid.Flowing.id, new WaterBreathingPotionFluid.Flowing());
    public static final FlowingFluid WATER_BREATHING_POTION = register(WaterBreathingPotionFluid.Source.id, new WaterBreathingPotionFluid.Source());

    private static <T extends Fluid> T register(String string, T fluid) {
        return Registry.register(BuiltInRegistries.FLUID, string, fluid);
    }
}
