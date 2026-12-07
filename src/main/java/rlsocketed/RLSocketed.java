package rlsocketed;

import com.charles445.simpledifficulty.api.temperature.TemperatureRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import rlsocketed.activator.DodgeActivator;
import rlsocketed.compat.DodgeCooldownHandler;
import rlsocketed.config.ForgeConfig;
import rlsocketed.gemeffects.TemperatureEffect;

@Mod(
        modid = Tags.MODID,
        name = Tags.NAME,
        version = Tags.VERSION,
        dependencies = "required-after:socketed;" +
                       "after:socketedstandardexpansion;" +
                       "required-after:fermiumbooter@[1.6.4,);"
)
public class RLSocketed {

    @Mod.Instance(Tags.MODID)
    public static RLSocketed instance;

    @Mod.EventHandler
    public static void preInit(FMLPreInitializationEvent event) {
        ForgeConfig.init();
    }

    @Mod.EventHandler
    public static void init(FMLInitializationEvent event) {
        if(Loader.isModLoaded("elenaidodge")) {
            MinecraftForge.EVENT_BUS.register(DodgeActivator.EventHandler.class);
            MinecraftForge.EVENT_BUS.register(DodgeCooldownHandler.class);
        }
        if(Loader.isModLoaded("simpledifficulty")) {
            TemperatureRegistry.registerModifier(new TemperatureEffect.Modifier());
        }
    }
}
