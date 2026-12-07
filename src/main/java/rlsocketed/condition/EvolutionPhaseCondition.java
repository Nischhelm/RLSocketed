package rlsocketed.condition;

import com.google.gson.annotations.SerializedName;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import rlsocketed.compat.SRPCompat;
import socketed.SocketedCommon;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.condition.ComparingCondition;

import javax.annotation.Nullable;

public class EvolutionPhaseCondition extends ComparingCondition {
    public static final String TYPE_NAME = "Evolution Phase";

    @SerializedName("Phase")
    protected final Integer phase;

    public EvolutionPhaseCondition(int phase, ConditionComparisonType comparisonType, boolean checkForPlayer) {
        super(comparisonType, checkForPlayer);
        this.phase = phase;
    }

    @Override
    public boolean testCondition(@Nullable IEffectCallback callback, EntityPlayer playerSource, EntityLivingBase effectTarget) {
        EntityLivingBase entity = this.determineAffectedEntity(playerSource, effectTarget);
        if(entity.world.isRemote) return false;
        return this.comparisonType.test(SRPCompat.getEvolutionPhase(entity), this.phase);
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    @Override
    public boolean validate() {
        if(super.validate()) {
            if(this.phase == null) SocketedCommon.LOGGER.warn("Invalid {} Condition, must define phase", this.getTypeName());
            else return true;
        }
        return false;
    }
}
