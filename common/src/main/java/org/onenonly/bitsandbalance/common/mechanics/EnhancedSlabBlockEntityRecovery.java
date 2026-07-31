package org.onenonly.bitsandbalance.common.mechanics;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.onenonly.bitsandbalance.common.blocks.FixedStepBlock;
import org.onenonly.bitsandbalance.common.blocks.FixedVerticalSlabBlock;
import org.onenonly.bitsandbalance.common.blocks.FixedVerticalStepBlock;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Restores block entities omitted while loading enhanced-slab blocks from older worlds.
 *
 * <p>The fixed block ID already identifies the source slab, so reconstructing a missing block
 * entity is lossless for these variants. Existing block entities are never replaced.</p>
 */
public final class EnhancedSlabBlockEntityRecovery {

    private EnhancedSlabBlockEntityRecovery() {
    }

    public static int repairMissingBlockEntities(LevelChunk chunk) {
        AtomicInteger repaired = new AtomicInteger();

        chunk.findBlocks(
                EnhancedSlabBlockEntityRecovery::requiresBlockEntityRecovery,
                (pos, state) -> {
                    BlockPos immutablePos = pos.immutable();
                    if (chunk.getBlockEntity(immutablePos) != null) {
                        return;
                    }

                    if (!(state.getBlock() instanceof EntityBlock entityBlock)) {
                        return;
                    }

                    BlockEntity blockEntity = entityBlock.newBlockEntity(immutablePos, state);
                    if (blockEntity == null) {
                        return;
                    }

                    chunk.addAndRegisterBlockEntity(blockEntity);
                    repaired.incrementAndGet();
                }
        );

        return repaired.get();
    }

    private static boolean requiresBlockEntityRecovery(BlockState state) {
        return state.getBlock() instanceof FixedVerticalSlabBlock
                || state.getBlock() instanceof FixedStepBlock
                || state.getBlock() instanceof FixedVerticalStepBlock;
    }
}
