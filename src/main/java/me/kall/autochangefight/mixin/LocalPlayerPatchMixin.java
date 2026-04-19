package me.kall.autochangefight.mixin;

import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import yesman.epicfight.client.world.capabilites.entitypatch.player.AbstractClientPlayerPatch;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;

import java.util.Set;

@SuppressWarnings({"rawtypes", "unchecked"})
@Mixin(LocalPlayerPatch.class)
public abstract class LocalPlayerPatchMixin extends AbstractClientPlayerPatch {
    public LocalPlayerPatchMixin(AbstractClientPlayer entity) {
        super(entity);
    }

    @Redirect(method = "updateHeldItem", at = @At(value = "INVOKE", target = "Ljava/util/Set;contains(Ljava/lang/Object;)Z", ordinal = 1), remap = false)
    private boolean checkMining(Set<?> instance, Object object) {
        return this.playerMode != PlayerMode.VANILLA;
    }
}
