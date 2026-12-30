package com.shnupbups.quicksand.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.AbstractCauldronBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.cauldron.CauldronBehavior;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class FullCauldronBlock extends AbstractCauldronBlock {
    private static final MapCodec<FullCauldronBlock> CODEC = RecordCodecBuilder.mapCodec(i ->
            i.group(createSettingsCodec(), CauldronBehavior.CODEC.fieldOf("behavior").forGetter(c -> c.behaviorMap))
                    .apply(i, FullCauldronBlock::new));
    public FullCauldronBlock(Settings settings, CauldronBehavior.CauldronBehaviorMap behaviors) {
        super(settings, behaviors);
    }
    @Override public MapCodec<FullCauldronBlock> getCodec() { return CODEC; }
    @Override public boolean isFull(BlockState state) { return true; }
    @Override public int getComparatorOutput(BlockState state, World world, BlockPos pos) { return 3; }
}
