package org.onenonly.bitsandbalance.fabric.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.FlameFeatureRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import org.onenonly.bitsandbalance.common.client.SoulFireFlameRenderStateAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Objects;

@Mixin(FlameFeatureRenderer.class)
@SuppressWarnings({"null", "deprecation"})
public abstract class FlameFeatureRendererSoulFireFlamesMixin {

    private static final SpriteId BITSANDBALANCE$FIRE_0 = new SpriteId(
            Objects.requireNonNull(TextureAtlas.LOCATION_BLOCKS),
            Identifier.fromNamespaceAndPath("minecraft", "block/fire_0")
    );

    private static final SpriteId BITSANDBALANCE$FIRE_1 = new SpriteId(
            Objects.requireNonNull(TextureAtlas.LOCATION_BLOCKS),
            Identifier.fromNamespaceAndPath("minecraft", "block/fire_1")
    );

    private static final SpriteId BITSANDBALANCE$SOUL_FIRE_0 = new SpriteId(
            Objects.requireNonNull(TextureAtlas.LOCATION_BLOCKS),
            Identifier.fromNamespaceAndPath("minecraft", "block/soul_fire_0")
    );

    private static final SpriteId BITSANDBALANCE$SOUL_FIRE_1 = new SpriteId(
            Objects.requireNonNull(TextureAtlas.LOCATION_BLOCKS),
            Identifier.fromNamespaceAndPath("minecraft", "block/soul_fire_1")
    );

    @ModifyVariable(
            method = "prepare",
            at = @At("STORE"),
            name = "tex",
            require = 1
    )
    private TextureAtlasSprite bitsandbalance$swapFlameSprite(
            TextureAtlasSprite original,
            FlameFeatureRenderer.Submit submit,
            VertexConsumer buffer,
            TextureAtlasSprite fire1,
            TextureAtlasSprite fire2
    ) {
        EntityRenderState renderState = submit.entityRenderState();
        if (renderState instanceof SoulFireFlameRenderStateAccess access && access.bitsandbalance$isSoulFireFlame()) {
            AtlasManager atlasManager = Minecraft.getInstance().getAtlasManager();
            if (original == fire1) {
                return atlasManager.get(BITSANDBALANCE$SOUL_FIRE_0);
            }
            if (original == fire2) {
                return atlasManager.get(BITSANDBALANCE$SOUL_FIRE_1);
            }
        }
        return original;
    }
}
