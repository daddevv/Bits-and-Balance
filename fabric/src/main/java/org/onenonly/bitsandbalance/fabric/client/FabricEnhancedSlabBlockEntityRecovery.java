package org.onenonly.bitsandbalance.fabric.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import org.onenonly.bitsandbalance.common.mechanics.EnhancedSlabBlockEntityRecovery;

public final class FabricEnhancedSlabBlockEntityRecovery {
    private static boolean initialized;

    private FabricEnhancedSlabBlockEntityRecovery() {
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;

        ClientChunkEvents.CHUNK_LOAD.register((level, chunk) ->
                EnhancedSlabBlockEntityRecovery.repairMissingBlockEntities(chunk)
        );
    }
}
