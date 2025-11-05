package org.notexample.randomRules;

import org.bukkit.GameRule;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;
import java.time.ZonedDateTime;

public final class RandomRules extends JavaPlugin {
    public static boolean hardcore = false;
    int lastDay;

    // BOOLEAN RULES
    /* public static final GameRule[] booleanRules = {GameRule.ANNOUNCE_ADVANCEMENTS, GameRule.BLOCK_EXPLOSION_DROP_DECAY, GameRule.DISABLE_RAIDS,
            GameRule.DO_DAYLIGHT_CYCLE, GameRule.DO_ENTITY_DROPS, GameRule.DO_FIRE_TICK,
            GameRule.DO_INSOMNIA, GameRule.DO_IMMEDIATE_RESPAWN, GameRule.DO_LIMITED_CRAFTING,
            GameRule.DO_MOB_LOOT, GameRule.DO_MOB_SPAWNING, GameRule.DO_PATROL_SPAWNING,
            GameRule.DO_TILE_DROPS, GameRule.DO_TRADER_SPAWNING, GameRule.DO_VINES_SPREAD,
            GameRule.DO_WEATHER_CYCLE, GameRule.DO_WARDEN_SPAWNING, GameRule.DROWNING_DAMAGE,
            GameRule.ENDER_PEARLS_VANISH_ON_DEATH, GameRule.FALL_DAMAGE, GameRule.FIRE_DAMAGE,
            GameRule.FORGIVE_DEAD_PLAYERS, GameRule.FREEZE_DAMAGE, GameRule.GLOBAL_SOUND_EVENTS,
            GameRule.KEEP_INVENTORY, GameRule.LAVA_SOURCE_CONVERSION, GameRule.MOB_EXPLOSION_DROP_DECAY,
            GameRule.MOB_GRIEFING, GameRule.NATURAL_REGENERATION, GameRule.PROJECTILES_CAN_BREAK_BLOCKS,
            GameRule.PVP, GameRule.SHOW_DEATH_MESSAGES, GameRule.TNT_EXPLODES,
            GameRule.TNT_EXPLOSION_DROP_DECAY, GameRule.UNIVERSAL_ANGER, GameRule.WATER_SOURCE_CONVERSION};
    public static final String[] rulesIfTrue = {""};
    public static final String[] rulesIfFalse = {""};
    public static double[] probabilities = {0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5,
            0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5};
    public static boolean[] randomizeBooleanRules = {true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
            true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true}; */

    public static final BooleanRule[] booleanRules = {new BooleanRule(GameRule.ANNOUNCE_ADVANCEMENTS, "", ""), new BooleanRule(GameRule.BLOCK_EXPLOSION_DROP_DECAY, "", ""), new BooleanRule(GameRule.DISABLE_RAIDS, "", ""),
            new BooleanRule(GameRule.DO_DAYLIGHT_CYCLE, "", ""), new BooleanRule(GameRule.DO_ENTITY_DROPS, "", ""), new BooleanRule(GameRule.DO_FIRE_TICK, "", ""),
            new BooleanRule(GameRule.DO_INSOMNIA, "", ""), new BooleanRule(GameRule.DO_IMMEDIATE_RESPAWN, "", ""), new BooleanRule(GameRule.DO_LIMITED_CRAFTING, "", ""),
            new BooleanRule(GameRule.DO_MOB_LOOT, "", ""), new BooleanRule(GameRule.DO_MOB_SPAWNING, "", ""), new BooleanRule(GameRule.DO_PATROL_SPAWNING, "", ""),
            new BooleanRule(GameRule.DO_TILE_DROPS, "", ""), new BooleanRule(GameRule.DO_TRADER_SPAWNING, "", ""), new BooleanRule(GameRule.DO_VINES_SPREAD, "", ""),
            new BooleanRule(GameRule.DO_WEATHER_CYCLE, "", ""), new BooleanRule(GameRule.DO_WARDEN_SPAWNING, "", ""), new BooleanRule(GameRule.DROWNING_DAMAGE, "", ""),
            new BooleanRule(GameRule.ENDER_PEARLS_VANISH_ON_DEATH, "", ""), new BooleanRule(GameRule.FALL_DAMAGE, "", ""), new BooleanRule(GameRule.FIRE_DAMAGE, "", ""),
            new BooleanRule(GameRule.FORGIVE_DEAD_PLAYERS, "", ""), new BooleanRule(GameRule.FREEZE_DAMAGE, "", ""), new BooleanRule(GameRule.GLOBAL_SOUND_EVENTS, "", ""),
            new BooleanRule(GameRule.KEEP_INVENTORY, "", ""), new BooleanRule(GameRule.LAVA_SOURCE_CONVERSION, "", ""), new BooleanRule(GameRule.MOB_EXPLOSION_DROP_DECAY, "", ""),
            new BooleanRule(GameRule.MOB_GRIEFING, "", ""), new BooleanRule(GameRule.NATURAL_REGENERATION, "", ""), new BooleanRule(GameRule.PROJECTILES_CAN_BREAK_BLOCKS, "", ""),
            new BooleanRule(GameRule.PVP, "", ""), new BooleanRule(GameRule.SHOW_DEATH_MESSAGES, "", ""), new BooleanRule(GameRule.TNT_EXPLODES, "", ""),
            new BooleanRule(GameRule.TNT_EXPLOSION_DROP_DECAY, "", ""), new BooleanRule(GameRule.UNIVERSAL_ANGER, "", ""), new BooleanRule(GameRule.WATER_SOURCE_CONVERSION, "", "")};

    // RANGE GAME RULES
    /* public static final GameRule[] rangeRules = {GameRule.MAX_ENTITY_CRAMMING, GameRule.MINECART_MAX_SPEED, GameRule.PLAYERS_SLEEPING_PERCENTAGE,
            GameRule.RANDOM_TICK_SPEED, GameRule.SNOW_ACCUMULATION_HEIGHT, GameRule.SPAWN_RADIUS};
    public static final String[] descriptions = {""};
    public static int[] lowLimits = {24, 8, 100, 3, 1, 2};
    public static int[] upLimits = {24, 8, 100, 3, 1, 2};
    public static boolean[] randomizeRangeRules = {true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
            true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true}; */

    public static final RangeRule[] rangeRules = {new RangeRule(GameRule.MAX_ENTITY_CRAMMING, "", 24, 24), new RangeRule(GameRule.MINECART_MAX_SPEED, "", 8, 8),
            new RangeRule(GameRule.PLAYERS_SLEEPING_PERCENTAGE, "", 0, 100), new RangeRule(GameRule.RANDOM_TICK_SPEED, "", 3, 3),
            new RangeRule(GameRule.SNOW_ACCUMULATION_HEIGHT, "", 1, 1), new RangeRule(GameRule.SPAWN_RADIUS, "", 2, 2)};

    @Override
    public void onEnable() {
        getCommand("randRules").setExecutor(new RandomizeRules());
        getCommand("tempHardcore").setExecutor(new TemporaryHardcore());
        getCommand("setBooleanRule").setExecutor(new SetBooleanRule());
        getCommand("setRangeRule").setExecutor(new SetRangeRule());



        lastDay = ZonedDateTime.now().getDayOfMonth();

        getServer().getScheduler().runTaskTimer(this, () -> {
            int today = ZonedDateTime.now().getDayOfMonth();
            if (lastDay != today) {
                lastDay = today;
                onNewDay();
            }
        }, 0L, 72000L);

    }

    public void onPlayerDeath(PlayerDeathEvent e) {
        if (hardcore) {
            e.getPlayer().unlistPlayer(e.getPlayer());
        }
    }

    public void onNewDay() {
        // Run /randRules
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
