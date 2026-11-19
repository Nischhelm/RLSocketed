package rlsocketed.condition;

import com.google.gson.annotations.SerializedName;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import rlsocketed.compat.SpecialMobCompat;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.condition.GenericCondition;

import javax.annotation.Nullable;

public class SpecialMobCondition extends GenericCondition {
    public static final String TYPE_NAME = "Special Mob";

    @SerializedName("Infernal")
    protected Boolean infernal;

    @SerializedName("Blight")
    protected Boolean blight;

    @SerializedName("Champion")
    protected Boolean champion;

    public SpecialMobCondition(boolean infernal, boolean blight, boolean champion) {
        super();
        this.infernal = infernal;
        this.blight = blight;
        this.champion = champion;
    }

    @Override
    public boolean testCondition(@Nullable IEffectCallback callback, EntityPlayer playerSource, EntityLivingBase effectTarget) {
        return this.infernal && SpecialMobCompat.isInfernal(effectTarget)
                || this.blight && SpecialMobCompat.isBlight(effectTarget)
                || this.champion && SpecialMobCompat.isChampion(effectTarget);
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    /**
     * Infernal: Optional, default true, InfernalMobs infernals of any tier
     * Blight: Optional, default true, ScalingHealth blights
     * Champion: Optional, default true, Champions champions of any tier
     */
    @Override
    public boolean validate() {
        if(this.infernal == null) this.infernal = true;
        if(this.blight == null) this.blight = true;
        if(this.champion == null) this.champion = true;
        return true;
    }
}
