package rlsocketed.compat;

import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Loader;
import srpmixins.util.customphasemechanics.SRPSaveDataInterface;

public class SRPCompat {
    private static final boolean SRPMIXINS = Loader.isModLoaded("srpmixins");

    /**
     * SRPMixins can split the evolution data per player or per chunk
     */
    public static SRPSaveData getSaveData(EntityLivingBase entity) {
        if(SRPMIXINS) return SRPMixinsCompat.getSaveData(entity);
        return SRPSaveData.get(entity.world);
    }

    public static int getEvolutionPhase(EntityLivingBase entity) {
        return getSaveData(entity).getEvolutionPhase(entity.world.provider.getDimension());
    }

    /**
     * Only loaded if SRPMixins is present
     */
    private static class SRPMixinsCompat {
        private static SRPSaveData getSaveData(EntityLivingBase entity) {
            return SRPSaveDataInterface.get(entity.world, entity instanceof EntityPlayer ? (EntityPlayer) entity : null, entity.getPosition());
        }
    }
}
