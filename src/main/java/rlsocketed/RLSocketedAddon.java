package rlsocketed;

import net.minecraftforge.fml.common.Loader;
import rlsocketed.activator.DodgeActivator;
import rlsocketed.condition.BloodmoonCondition;
import rlsocketed.condition.EvolutionPhaseCondition;
import rlsocketed.condition.SeasonCondition;
import rlsocketed.condition.SpecialMobCondition;
import rlsocketed.config.DefaultJsonAddons;
import rlsocketed.config.ForgeConfig;
import rlsocketed.gemeffects.DodgeCooldownEffect;
import rlsocketed.gemeffects.DodgeForceEffect;
import rlsocketed.gemeffects.EvolutionPointsEffect;
import rlsocketed.gemeffects.TemperatureEffect;
import rlsocketed.gemeffects.ThirstEffect;
import socketed.api.ISocketedAddon;
import socketed.api.util.ItemMatcherType;
import socketed.api.util.SocketedUtil;

public class RLSocketedAddon implements ISocketedAddon {

    @Override
    public String getModId() {
        return RLSocketed.MODID;
    }

    @Override
    public void registerTypes() {
        if(Loader.isModLoaded("elenaidodge")) {
            SocketedUtil.registerActivator(DodgeActivator.TYPE_NAME, DodgeActivator.class, RLSocketed.MODID);
            SocketedUtil.registerEffectType(DodgeForceEffect.TYPE_NAME, DodgeForceEffect.class, RLSocketed.MODID);
            SocketedUtil.registerEffectType(DodgeCooldownEffect.TYPE_NAME, DodgeCooldownEffect.class, RLSocketed.MODID);
        }
        if(Loader.isModLoaded("simpledifficulty")) {
            SocketedUtil.registerEffectType(TemperatureEffect.TYPE_NAME, TemperatureEffect.class, RLSocketed.MODID);
            SocketedUtil.registerEffectType(ThirstEffect.TYPE_NAME, ThirstEffect.class, RLSocketed.MODID);
        }
        if(Loader.isModLoaded("bloodmoon")) {
            SocketedUtil.registerCondition(BloodmoonCondition.TYPE_NAME, BloodmoonCondition.class, RLSocketed.MODID);
        }
        if(Loader.isModLoaded("sereneseasons")) {
            SocketedUtil.registerCondition(SeasonCondition.TYPE_NAME, SeasonCondition.class, RLSocketed.MODID);
        }
        if(Loader.isModLoaded("srparasites")) {
            SocketedUtil.registerCondition(EvolutionPhaseCondition.TYPE_NAME, EvolutionPhaseCondition.class, RLSocketed.MODID);
            SocketedUtil.registerEffectType(EvolutionPointsEffect.TYPE_NAME, EvolutionPointsEffect.class, RLSocketed.MODID);
        }

        SocketedUtil.registerCondition(SpecialMobCondition.TYPE_NAME, SpecialMobCondition.class, RLSocketed.MODID);
    }

    @Override
    public void registerDefaults() {
        registerItemType("mujmajnkraftsbettersurvival", "BS_WEAPON",
                "com.mujmajnkraft.bettersurvival.items.ItemDagger",
                "com.mujmajnkraft.bettersurvival.items.ItemNunchaku",
                "com.mujmajnkraft.bettersurvival.items.ItemHammer");
        registerItemType("spartanweaponry", "SW_CROSSBOW",
                "com.oblivioussp.spartanweaponry.item.ItemCrossbow");
        registerItemType("defiledlands", "DEFILED",
                "lykrast.defiledlands.common.item.ItemConcussionSmasher",
                "lykrast.defiledlands.common.item.ItemUmbraBlaster",
                "lykrast.defiledlands.common.item.ItemTears",
                "lykrast.defiledlands.common.item.ItemRavager");
        registerItemType("oe", "TRIDENT",
                "com.sirsquidly.oe.items.ItemTrident");

        DefaultJsonAddons.initializeBuiltinEntries();
    }

    private static void registerItemType(String dependencyModid, String typeName, String... classNames) {
        if(!Loader.isModLoaded(dependencyModid) || !ForgeConfig.itemTypeRolls.containsKey(typeName)) return;
        try {
            SocketedUtil.registerForcedItemType(typeName, ItemMatcherType.CLASS.createMatcher(String.join(",", classNames)), ForgeConfig.itemTypeRolls.get(typeName));
        } catch(IllegalArgumentException e) {
            RLSocketed.LOGGER.warn("Could not register socketable item type {}, none of its item classes were found", typeName);
        }
    }
}
