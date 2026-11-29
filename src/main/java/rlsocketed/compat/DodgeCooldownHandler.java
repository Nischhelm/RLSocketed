package rlsocketed.compat;

import com.elenai.elenaidodge.ModConfig;
import com.elenai.elenaidodge.api.DodgeEvent;
import com.elenai.elenaidodge.network.PacketHandler;
import com.elenai.elenaidodge.network.message.CUpdateCooldownMessage;
import com.elenai.elenaidodge.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import rlsocketed.config.ForgeConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Elenai Dodge only checks the cooldown the client sends with its dodge request.
 * This tracks the cooldown on the server and rejects dodges that are requested too early.
 */
public class DodgeCooldownHandler {
    private static final Map<UUID, Long> nextDodgeAllowedAt = new HashMap<>();

    /**
     * After Elenai Dodge's own checks, before DodgeActivators (LOWEST) so they can modify the cooldown
     */
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onDodge(DodgeEvent.ServerDodgeEvent event) {
        if(event.isCanceled()) return;
        EntityPlayer player = event.getPlayer();

        if(!player.isCreative() && !player.isSpectator()) {
            Long nextAllowed = nextDodgeAllowedAt.get(player.getUniqueID());
            if(nextAllowed != null && System.currentTimeMillis() < nextAllowed) {
                event.setCanceled(true);
                return;
            }
        }

        ((IDodgeCooldownHolder) event).rlsocketed$setDodgeCooldown(getBaseCooldown(player));
    }

    /**
     * Called right before Elenai Dodge performs a dodge that wasn't cancelled
     */
    public static void onDodgePerformed(DodgeEvent.ServerDodgeEvent event, EntityPlayerMP player) {
        int cooldown = ((IDodgeCooldownHolder) event).rlsocketed$getDodgeCooldown();
        if(cooldown < 0) cooldown = getBaseCooldown(player);
        cooldown = Math.max(1, cooldown);

        //Measured in real time, server lag would otherwise reject dodges the client correctly allowed
        long toleranceMs = ForgeConfig.elenaidodge.cooldownTolerance * 50L;
        nextDodgeAllowedAt.put(player.getUniqueID(), System.currentTimeMillis() + cooldown * 50L - toleranceMs);

        //Client uses this for its own cooldown and HUD
        PacketHandler.instance.sendTo(new CUpdateCooldownMessage(cooldown), player);
    }

    private static int getBaseCooldown(EntityPlayer player) {
        return ModConfig.common.weights.enable ? Utils.getWeightTier(player).getCooldown() : ModConfig.common.balance.regenSpeed;
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        nextDodgeAllowedAt.remove(event.player.getUniqueID());
    }
}
