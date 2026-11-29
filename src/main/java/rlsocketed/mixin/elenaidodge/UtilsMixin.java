package rlsocketed.mixin.elenaidodge;

import com.elenai.elenaidodge.api.DodgeEvent;
import com.elenai.elenaidodge.util.Utils;
import net.minecraft.entity.player.EntityPlayerMP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rlsocketed.compat.DodgeCooldownHandler;

@Mixin(Utils.class)
public abstract class UtilsMixin {
    @Inject(
            method = "handleDodge",
            at = @At("HEAD"),
            remap = false
    )
    private static void rlsocketed_trackDodgeCooldown(DodgeEvent.Direction direction, DodgeEvent.ServerDodgeEvent event, EntityPlayerMP player, CallbackInfo ci) {
        DodgeCooldownHandler.onDodgePerformed(event, player);
    }
}
