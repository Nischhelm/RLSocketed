package rlsocketed.config;

import fermiumbooter.FermiumRegistryAPI;
import fermiumbooter.annotations.MixinConfig;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import rlsocketed.RLSocketed;

import java.util.HashMap;
import java.util.Map;

@Config(modid = RLSocketed.MODID)
@MixinConfig(name = RLSocketed.MODID, classloadEarly = true)
public class ForgeConfig {

    static {
        FermiumRegistryAPI.enqueueMixin("mixins.rlsocketed.lycanitesmobs.json", () -> FermiumRegistryAPI.isModPresent("lycanitesmobs"));
        FermiumRegistryAPI.enqueueMixin("mixins.rlsocketed.infernalmobs.json", () -> FermiumRegistryAPI.isModPresent("infernalmobs"));
        FermiumRegistryAPI.enqueueMixin("mixins.rlsocketed.dldungeons.json", () -> FermiumRegistryAPI.isModPresent("dldungeonsjbg"));
        FermiumRegistryAPI.enqueueMixin("mixins.rlsocketed.roguelike.json", () -> FermiumRegistryAPI.isModPresent("roguelike"));
        FermiumRegistryAPI.enqueueMixin("mixins.rlsocketed.reccomplex.json", () -> FermiumRegistryAPI.isModPresent("reccomplex"));
        FermiumRegistryAPI.enqueueMixin("mixins.rlsocketed.battletowers.json", () -> FermiumRegistryAPI.isModPresent("battletowers"));
        FermiumRegistryAPI.enqueueMixin("mixins.rlsocketed.elenaidodge.json", () -> FermiumRegistryAPI.isModPresent("elenaidodge"));
    }

    @Config.Comment({
            "Remove or modify rolls of these socketable item types.",
            "Adding entries won't do anything.",
            "Item Types are matched internally by item class as follows.",
            " BS_WEAPON: BetterSurvival daggers, nunchakus and hammers",
            " SW_CROSSBOW: Spartan Weaponry crossbows",
            " DEFILED: Defiled Lands concussion smasher, umbra blaster, tears of flame/shulker, the ravager",
            " TRIDENT: Oceanic Expanse trident"
    })
    @Config.Name("Custom Socketable Item Type Rolls")
    public static Map<String, Integer> itemTypeRolls = new HashMap<String, Integer>(){{
        put("BS_WEAPON", 5);
        put("SW_CROSSBOW", 3);
        put("TRIDENT", 2);
        put("DEFILED", 1);
    }};

    @Config.Name("Elenai Dodge")
    public static ElenaiDodgeConfig elenaidodge = new ElenaiDodgeConfig();

    public static class ElenaiDodgeConfig {
        @Config.Comment({
                "Dodge cooldowns are tracked on the server, dodges requested before the cooldown ran out are rejected.",
                "How many ticks too early a dodge is still allowed, to not reject dodges of players with unstable connections."
        })
        @Config.Name("Server Cooldown Tolerance")
        @Config.RangeInt(min = 0)
        public int cooldownTolerance = 2;
    }

    @Config.Name("Infernal Mobs")
    public static InfernalMobsConfig infernal = new InfernalMobsConfig();

    public static class InfernalMobsConfig {
        @Config.Comment("Base chance for items dropped by elite tier infernalmobs to attempt to roll with sockets")
        @Config.Name("Elite Socket Chance")
        @Config.RangeDouble(min = 0, max = 1)
        public float chanceElite = 0.2F;

        @Config.Comment("How many sockets an item dropped by elite tier infernalmobs can roll at maximum")
        @Config.Name("Elite Max Sockets")
        @Config.RangeInt(min = 0)
        public int maxSocketsOnElite = 2;

        @Config.Comment("Base chance for items dropped by ultra tier infernalmobs to attempt to roll with sockets")
        @Config.Name("Ultra Socket Chance")
        @Config.RangeDouble(min = 0, max = 1)
        public float chanceUltra = 0.4F;

        @Config.Comment("How many sockets an item dropped by ultra tier infernalmobs can roll at maximum")
        @Config.Name("Ultra Max Sockets")
        @Config.RangeInt(min = 0)
        public int maxSocketsOnUltra = 3;

        @Config.Comment("Base chance for items dropped by infernal tier infernalmobs to attempt to roll with sockets")
        @Config.Name("Infernal Socket Chance")
        @Config.RangeDouble(min = 0, max = 1)
        public float chanceInfernal = 0.6F;

        @Config.Comment("How many sockets an item dropped by infernal tier infernalmobs can roll at maximum")
        @Config.Name("Infernal Max Sockets")
        @Config.RangeInt(min = 0)
        public int maxSocketsOnInfernal = 4;

        public int getMaxSockets(int tier){
            return tier == 0 ? maxSocketsOnElite :
                   tier == 1 ? maxSocketsOnUltra :
                               maxSocketsOnInfernal;
        }
        public float getChance(int tier){
            return tier == 0 ? chanceElite :
                   tier == 1 ? chanceUltra :
                               chanceInfernal;
        }
    }

    @Config.Name("Doomlike Dungeons")
    public static DoomlikeConfig dldungeons = new DoomlikeConfig();

    public static class DoomlikeConfig {
        @Config.Comment("Base chance for normal Doomlike Dungeon loot to attempt to roll with sockets")
        @Config.Name("Socket Chance")
        @Config.RangeDouble(min = 0, max = 1)
        public float chance = 0.2F;

        @Config.Comment("How many sockets normal Doomlike Dungeon loot can roll at maximum")
        @Config.Name("Max Sockets")
        @Config.RangeInt(min = 0)
        public int maxSockets = 4;

        @Config.Comment("Base chance for boss and special Doomlike Dungeon loot to attempt to roll with sockets")
        @Config.Name("Socket Chance Special")
        @Config.RangeDouble(min = 0, max = 1)
        public float chanceSpecial = 0.2F;

        @Config.Comment("How many sockets boss and special Doomlike Dungeon loot can roll at maximum")
        @Config.Name("Max Sockets Special")
        @Config.RangeInt(min = 0)
        public int maxSocketsSpecial = 4;
    }

    @Config.Name("Roguelike Dungeons")
    public static RoguelikeConfig roguelike = new RoguelikeConfig();

    public static class RoguelikeConfig {
        @Config.Comment("Base chance for Roguelike Dungeon loot to attempt to roll with sockets")
        @Config.Name("Socket Chance")
        @Config.RangeDouble(min = 0, max = 1)
        public float chance = 0.2F;

        @Config.Comment("How many sockets Roguelike Dungeon loot can roll at maximum")
        @Config.Name("Max Sockets")
        @Config.RangeInt(min = 0)
        public int maxSockets = 4;
    }

    @Config.Name("Battle Towers")
    public static BattleTowersConfig battletowers = new BattleTowersConfig();

    public static class BattleTowersConfig {
        @Config.Comment("Base chance for Battle Tower chest loot to attempt to roll with sockets")
        @Config.Name("Socket Chance")
        @Config.RangeDouble(min = 0, max = 1)
        public float chance = 0.2F;

        @Config.Comment("How many sockets Battle Tower chest loot can roll at maximum")
        @Config.Name("Max Sockets")
        @Config.RangeInt(min = 0)
        public int maxSockets = 4;
    }

    @Config.Name("Recurrent Complex")
    public static ReccomplexConfig reccomplex = new ReccomplexConfig();

    public static class ReccomplexConfig {
        @Config.Comment({
                "Base chance for Recurrent Complex loot to attempt to roll with sockets",
                "Default value, can be overwritten by structure and loot table"
        })
        @Config.Name("Default Socket Chance")
        @Config.RangeDouble(min = 0, max = 1)
        public float chance = 0.2F;

        @Config.Comment({
                "How many sockets Recurrent Complex loot can roll at maximum",
                "Default value, can be overwritten by structure and loot table"
        })
        @Config.Name("Default Max Sockets")
        @Config.RangeInt(min = 0)
        public int maxSockets = 4;

        @Config.Comment({
                "Custom overrides per structure. Is overwritten by \"by loot table\" config.",
                "Use Reccomplex structure names as they appear in the filename of each structure.",
                "Pattern: structure name, chance, max sockets"
        })
        @Config.Name("By Structure Name")
        public String[] byStructureName = {};

        @Config.Comment({
                "Custom overrides per loot table. Is prioritized over structure overrides.",
                "Use either loottable names like \"minecraft:chests/simple_dungeon\" or reccomplex loot table names according to their .rcig filename.",
                "an injected name here is reccomplex:artifact_generation_tag for loot generated by reccomplex artifact tags",
                "Pattern: loot table name, chance, max sockets"
        })
        @Config.Name("By Loot Table")
        public String[] byLootTableName = {};

        public static Map<String, Float> chancesByStructure;
        public static Map<String, Float> chancesByLootTable;
        public static Map<String, Integer> maxSocketsByStructure;
        public static Map<String, Integer> maxSocketsByLootTable;

        public static void init(){
            chancesByStructure = new HashMap<>();
            chancesByLootTable = new HashMap<>();
            maxSocketsByStructure = new HashMap<>();
            maxSocketsByLootTable = new HashMap<>();

            parseOverrides(ForgeConfig.reccomplex.byStructureName, chancesByStructure, maxSocketsByStructure);
            parseOverrides(ForgeConfig.reccomplex.byLootTableName, chancesByLootTable, maxSocketsByLootTable);
        }

        private static void parseOverrides(String[] lines, Map<String, Float> chances, Map<String, Integer> maxSockets) {
            for(String line : lines) {
                String[] arr = line.split(",");
                if(arr.length != 3) {
                    RLSocketed.LOGGER.warn("Invalid Recurrent Complex socket override \"{}\", expected pattern: name, chance, max sockets", line);
                    continue;
                }
                try {
                    String name = arr[0].trim();
                    float chance = Float.parseFloat(arr[1].trim());
                    int max = Integer.parseInt(arr[2].trim());
                    chances.put(name, chance);
                    maxSockets.put(name, max);
                } catch(NumberFormatException e) {
                    RLSocketed.LOGGER.warn("Invalid Recurrent Complex socket override \"{}\", could not parse chance or max sockets", line);
                }
            }
        }
    }

    public static void init() {
        ReccomplexConfig.init();
    }

    public static void reset() {
        init();
    }

    @Mod.EventBusSubscriber
    private static class EventHandler {
        
        @SubscribeEvent
        public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
            if(event.getModID().equals(RLSocketed.MODID)) {
                ConfigManager.sync(RLSocketed.MODID, Config.Type.INSTANCE);
                ForgeConfig.reset();
            }
        }
    }
}