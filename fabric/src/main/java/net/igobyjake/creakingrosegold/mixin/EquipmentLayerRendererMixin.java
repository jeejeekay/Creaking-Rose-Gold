package net.igobyjake.creakingrosegold.mixin;

import net.igobyjake.creakingrosegold.client.ArmorShine;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Client only (Fabric): picks the armor shine's current frame (see client/ArmorShine). NeoForge does this through
 * IClientItemExtensions. require = 0: if a Minecraft update moves this call the shine stops instead of crashing.
 */
@Mixin(EquipmentLayerRenderer.class)
public class EquipmentLayerRendererMixin {
    @ModifyArg(method = "renderLayers", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private Identifier creakingrosegold$shineFrame(Identifier texture) {
        return ArmorShine.texture(texture);
    }

    @ModifyArg(method = "renderLayers", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCullGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private Identifier creakingrosegold$shineFrameGlint(Identifier texture) {
        return ArmorShine.texture(texture);
    }
}
