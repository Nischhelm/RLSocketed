package rlsocketed.gemeffects;

import com.google.gson.annotations.SerializedName;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import rlsocketed.callback.DodgeCallback;
import rlsocketed.compat.IDodgeCooldownHolder;
import socketed.SocketedCommon;
import socketed.api.socket.gem.effect.activatable.ActivatableGemEffect;
import socketed.api.socket.gem.effect.activatable.activator.GenericActivator;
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
        if (playerSource != null && effectTarget != null && !playerSource.world.isRemote && callback instanceof DodgeCallback) {
            IDodgeCooldownHolder event = (IDodgeCooldownHolder) ((DodgeCallback) callback).getEvent();
            event.rlsocketed$setDodgeCooldown((int) Math.round(event.rlsocketed$getDodgeCooldown() * cooldownMultiplier));
        }
    }

    @Override
    public ITextComponent getTooltipComponent() {
        return new TextComponentTranslation("rlsocketed.tooltip.effect.dodgecooldown", "x" + ((int) (cooldownMultiplier * 100)) / 100F);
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
                SocketedCommon.LOGGER.warn("Invalid " + this.getTypeName() + " Effect, cooldown multiplier must be defined");
            } else if (this.cooldownMultiplier < 0) {
                SocketedCommon.LOGGER.warn("Invalid " + this.getTypeName() + " Effect, cooldown multiplier must not be negative");
            } else {
                return true;
            }
        }

        return false;
    }
}
