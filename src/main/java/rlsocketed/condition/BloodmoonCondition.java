package rlsocketed.condition;

import lumien.bloodmoon.server.BloodmoonHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.condition.GenericCondition;

import javax.annotation.Nullable;

public class BloodmoonCondition extends GenericCondition {
    public static final String TYPE_NAME = "Bloodmoon";

    public BloodmoonCondition() {
        super();
    }

    //Bloodmoons only happen in the overworld
    @Override
    public boolean testCondition(@Nullable IEffectCallback callback, EntityPlayer playerSource, EntityLivingBase effectTarget) {
        if(effectTarget.world.isRemote || effectTarget.world.provider.getDimension() != 0) return false;
        return BloodmoonHandler.INSTANCE != null && BloodmoonHandler.INSTANCE.isBloodmoonActive();
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    @Override
    public boolean validate() {
        return true;
    }
}
