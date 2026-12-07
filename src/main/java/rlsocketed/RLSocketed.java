package rlsocketed;

import com.charles445.simpledifficulty.api.temperature.TemperatureRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import rlsocketed.activator.DodgeActivator;
import rlsocketed.compat.DodgeCooldownHandler;
import rlsocketed.config.ForgeConfig;
import rlsocketed.gemeffects.TemperatureEffect;

@Mod(
        modid = RLSocketed.MODID,
        name = RLSocketed.MODNAME,
        version = RLSocketed.VERSION,
        dependencies = "required-after:socketed;" +
                       "after:socketedstandardexpansion;" +
                       "required-after:fermiumbooter@[1.6.4,);"
)
public class RLSocketed {

    public static final String MODID = "rlsocketed";
    public static final String MODNAME = "RLSocketed";
    public static final String VERSION = "1.0.0"; 
    public static Logger LOGGER = LogManager.getLogger();

    @Mod.Instance(MODID)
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
