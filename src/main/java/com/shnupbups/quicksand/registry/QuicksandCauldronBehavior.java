package com.shnupbups.quicksand.registry;

import net.minecraft.block.cauldron.CauldronBehavior;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvents;

public interface QuicksandCauldronBehavior extends CauldronBehavior {
    CauldronBehaviorMap QUICKSAND_CAULDRON_BEHAVIOR = CauldronBehavior.createMap("quicksand:normal");
    CauldronBehaviorMap RED_QUICKSAND_CAULDRON_BEHAVIOR = CauldronBehavior.createMap("quicksand:red");

    static void init() {
        register(QUICKSAND_CAULDRON_BEHAVIOR, QuicksandBlocks.QUICKSAND_BUCKET);
        register(RED_QUICKSAND_CAULDRON_BEHAVIOR, QuicksandBlocks.RED_QUICKSAND_BUCKET);
    }

    private static void register(CauldronBehaviorMap map, Item bucket) {
        CauldronBehavior.registerBucketBehavior(map.map());
        map.map().put(Items.BUCKET, (state, world, pos, player, hand, stack) ->
                CauldronBehavior.emptyCauldron(state, world, pos, player, hand, stack,
                        new ItemStack(bucket), s -> true, SoundEvents.BLOCK_SAND_BREAK));
        for (var target : CauldronBehavior.BEHAVIOR_MAPS.values()) {
            target.map().put(bucket, (state, world, pos, player, hand, stack) ->
                    CauldronBehavior.fillCauldron(world, pos, player, hand, stack,
                            (bucket == QuicksandBlocks.QUICKSAND_BUCKET ? QuicksandBlocks.QUICKSAND_CAULDRON
                                    : QuicksandBlocks.RED_QUICKSAND_CAULDRON).getDefaultState(), SoundEvents.BLOCK_SAND_PLACE));
        }
    }
}
