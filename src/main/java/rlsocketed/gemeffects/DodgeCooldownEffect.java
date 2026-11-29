package rlsocketed.gemeffects;

import com.elenai.elenaidodge.api.DodgeEvent;
import com.google.gson.annotations.SerializedName;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import rlsocketed.compat.IDodgeCooldownHolder;
import socketed.Socketed;
import socketed.api.socket.gem.effect.activatable.ActivatableGemEffect;
import socketed.api.socket.gem.effect.activatable.activator.GenericActivator;
import socketed.api.socket.gem.effect.activatable.callback.GenericEventCallback;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.target.GenericTarget;
import socketed.api.socket.gem.effect.slot.ISlotType;

import javax.annotation.Nullable;
import java.util.List;

public class DodgeCooldownEffect extends ActivatableGemEffect {
    public static final String TYPE_NAME = "Dodge Cooldown";
    @SerializedName("Cooldown Multiplier")
    private final Double cooldownMultiplier;

    public DodgeCooldownEffect(ISlotType slotType, GenericActivator activator, List<GenericTarget> targets, double cooldownMultiplier, String tooltipKey) {
        super(slotType, activator, targets, tooltipKey);
        this.cooldownMultiplier = cooldownMultiplier;
    }

    @Override
    public void performEffect(@Nullable IEffectCallback callback, EntityPlayer playerSource, EntityLivingBase effectTarget) {
        if (playerSource != null && effectTarget != null && !playerSource.world.isRemote && callback instanceof GenericEventCallback) {
            if(((GenericEventCallback<?>) callback).getEvent() instanceof DodgeEvent.ServerDodgeEvent) {
                IDodgeCooldownHolder event = (IDodgeCooldownHolder) ((GenericEventCallback<?>) callback).getEvent();
                event.rlsocketed$setDodgeCooldown((int) Math.round(event.rlsocketed$getDodgeCooldown() * cooldownMultiplier));
            }
        }
    }

    @SideOnly(Side.CLIENT)
    @Override
    public String getTooltipString() {
        return I18n.format("rlsocketed.tooltip.effect.dodgecooldown", "x" + ((int) (cooldownMultiplier * 100)) / 100F);
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    /**
     * Cooldown Multiplier: required, at least 0
     */
    public boolean validate() {
        if (super.validate()) {
            if (this.cooldownMultiplier == null) {
                Socketed.LOGGER.warn("Invalid " + this.getTypeName() + " Effect, cooldown multiplier must be defined");
            } else if (this.cooldownMultiplier < 0) {
                Socketed.LOGGER.warn("Invalid " + this.getTypeName() + " Effect, cooldown multiplier must not be negative");
            } else {
                return true;
            }
        }

        return false;
    }
}
