package rlsocketed.gemeffects;

import com.google.gson.annotations.SerializedName;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import rlsocketed.compat.SRPCompat;
import socketed.Socketed;
import socketed.api.socket.gem.effect.activatable.ActivatableGemEffect;
import socketed.api.socket.gem.effect.activatable.activator.GenericActivator;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.target.GenericTarget;
import socketed.api.socket.gem.effect.slot.ISlotType;

import javax.annotation.Nullable;
import java.util.List;

public class EvolutionPointsEffect extends ActivatableGemEffect {
    public static final String TYPE_NAME = "Evolution Points";

    @SerializedName("Amount")
    public Integer amount;

    public EvolutionPointsEffect(ISlotType slotType, GenericActivator activator, List<GenericTarget> targets, int amount, String tooltipKey) {
        super(slotType, activator, targets, tooltipKey);
        this.amount = amount;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public String getTooltipString() {
        return I18n.format("rlsocketed.tooltip.effect.evolutionpoints." + (amount > 0 ? "pos" : "neg"), Math.abs(amount));
    }

    //Changes the points of the evolution data at the target's position, SRP decides whether points can be gained or lost
    @Override
    public void performEffect(@Nullable IEffectCallback callback, EntityPlayer playerSource, EntityLivingBase effectTarget) {
        if(effectTarget == null || effectTarget.world.isRemote) return;
        SRPCompat.getSaveData(effectTarget).setTotalKills(effectTarget.world.provider.getDimension(), this.amount, true, effectTarget.world, true);
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    @Override
    public boolean validate() {
        if(!super.validate()) return false;
        if(this.amount == null || this.amount == 0) {
            Socketed.LOGGER.warn("Invalid {} Effect, amount must be defined and not 0", this.getTypeName());
            return false;
        }
        return true;
    }
}
