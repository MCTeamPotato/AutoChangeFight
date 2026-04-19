package me.kall.autochangefight.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import yesman.epicfight.client.world.capabilites.entitypatch.player.AbstractClientPlayerPatch;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;

import java.util.Set;

@SuppressWarnings("rawtypes")
@Mixin(LocalPlayerPatch.class)
public class LocalPlayerPatchMixin extends AbstractClientPlayerPatch {
    @Redirect(method = "updateHeldItem", at = @At(value = "INVOKE", target = "Ljava/util/Set;contains(Ljava/lang/Object;)Z", ordinal = 1), remap = false)
    private boolean checkMining(Set<?> instance, Object object) {
        return this.playerMode != PlayerMode.VANILLA;
    }
}
