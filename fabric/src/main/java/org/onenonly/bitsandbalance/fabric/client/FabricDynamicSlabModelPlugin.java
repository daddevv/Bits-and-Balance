package org.onenonly.bitsandbalance.fabric.client;

import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.SingleVariant;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import org.onenonly.bitsandbalance.common.registry.StepDynamicRegistry;
import org.onenonly.bitsandbalance.common.registry.VerticalSlabDynamicRegistry;
import org.onenonly.bitsandbalance.common.registry.VerticalStepDynamicRegistry;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Supplies the intentionally empty terrain model used by enhanced slab-family
 * blocks. Their visible geometry is submitted by the matching block-entity
 * renderer using the source slab's model and textures.
 */
public final class FabricDynamicSlabModelPlugin {
    private static final Identifier CONTAINER_MODEL =
            Identifier.fromNamespaceAndPath("bitsandbalance", "block/enhanced_slab_container");

    private FabricDynamicSlabModelPlugin() {
    }

    public static void init() {
        Set<Block> dynamicBlocks = new LinkedHashSet<>();
        dynamicBlocks.addAll(VerticalSlabDynamicRegistry.getAllVerticalBlocksSnapshot());
        dynamicBlocks.addAll(StepDynamicRegistry.getAllStepBlocksSnapshot());
        dynamicBlocks.addAll(VerticalStepDynamicRegistry.getAllVerticalStepBlocksSnapshot());

        if (dynamicBlocks.isEmpty()) {
            return;
        }

        BlockStateModel.UnbakedRoot emptyContainerModel =
                new SingleVariant.Unbaked(new Variant(CONTAINER_MODEL)).asRoot();

        ModelLoadingPlugin.register(context -> {
            for (Block block : dynamicBlocks) {
                context.registerBlockStateResolver(block, resolverContext -> {
                    for (var state : block.getStateDefinition().getPossibleStates()) {
                        resolverContext.setModel(state, emptyContainerModel);
                    }
                });
            }
        });
    }
}
