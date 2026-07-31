package org.onenonly.bitsandbalance.fabric.mechanics;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import org.onenonly.bitsandbalance.common.mechanics.EnhancedSlabBlockEntityRecovery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FabricEnhancedSlabBlockEntityRecovery {
    private static final Logger LOGGER = LoggerFactory.getLogger("bitsandbalance");
    private static boolean initialized;

    private FabricEnhancedSlabBlockEntityRecovery() {
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;

        ServerChunkEvents.CHUNK_LOAD.register((level, chunk, newlyGenerated) -> {
            if (newlyGenerated) {
                return;
            }

            int repaired = EnhancedSlabBlockEntityRecovery.repairMissingBlockEntities(chunk);
            if (repaired > 0) {
                chunk.markUnsaved();
                LOGGER.info(
                        "Restored {} enhanced-slab block {} in chunk {}",
                        repaired,
                        repaired == 1 ? "entity" : "entities",
                        chunk.getPos()
                );
            }
        });
    }
}
