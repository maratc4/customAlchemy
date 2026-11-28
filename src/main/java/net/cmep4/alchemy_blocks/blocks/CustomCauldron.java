package net.cmep4.alchemy_blocks.blocks;

import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

public class CustomCauldron extends LayeredCauldronBlock {
    public static final String id = "custom_cauldron";
    public static final BlockBehaviour.Properties blockProperties = BlockBehaviour.Properties.of()
            .sound(SoundType.CALCITE).strength(4f).requiresCorrectToolForDrops();
    private final Biome.Precipitation precipitationType;

    public CustomCauldron(
            final Biome.Precipitation precipitation,
            final CauldronInteraction.InteractionMap interactionMap,
            final Properties properties
    ) {
        super(precipitation, interactionMap, properties);
        this.precipitationType = precipitation;
    }

    @Override
    protected boolean canReceiveStalactiteDrip(Fluid fluid) {
        return fluid == Fluids.WATER && this.precipitationType == Biome.Precipitation.RAIN;
    }


}
