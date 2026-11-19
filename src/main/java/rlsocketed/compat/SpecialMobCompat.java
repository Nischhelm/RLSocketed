package rlsocketed.compat;

import atomicstryker.infernalmobs.common.InfernalMobsCore;
import c4.champions.common.capability.CapabilityChampionship;
import c4.champions.common.capability.IChampionship;
import c4.champions.common.util.ChampionHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.Loader;

public class SpecialMobCompat {
    private static final boolean INFERNAL = Loader.isModLoaded("infernalmobs");
    private static final boolean BLIGHT = Loader.isModLoaded("scalinghealth");
    private static final boolean CHAMPIONS = Loader.isModLoaded("champions");

    public static boolean isInfernal(EntityLivingBase entity) {
        return INFERNAL && Infernal.isInfernal(entity);
    }

    public static boolean isBlight(EntityLivingBase entity) {
        return BLIGHT && entity.getEntityData().getBoolean("ScalingHealth.IsBlight");
    }

    public static boolean isChampion(EntityLivingBase entity) {
        return CHAMPIONS && entity instanceof EntityLiving && Champions.isChampion((EntityLiving) entity);
    }

    private static class Infernal {
        private static boolean isInfernal(EntityLivingBase entity) {
            return InfernalMobsCore.getMobModifiers(entity) != null;
        }
    }

    private static class Champions {
        private static boolean isChampion(EntityLiving entity) {
            IChampionship chp = CapabilityChampionship.getChampionship(entity);
            return chp != null && ChampionHelper.isElite(chp.getRank());
        }
    }
}
