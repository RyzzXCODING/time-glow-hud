package com.alpoyy.timeglow.common;

import net.minecraft.world.World;
import net.minecraft.util.TimeUtils;
import net.minecraft.util.math.MathHelper;

public class TimeManager {
    private static final int MINECRAFT_DAY_LENGTH = 24000; // 24000 ticks = 1 Minecraft day
    private static final int MINECRAFT_HOUR_LENGTH = MINECRAFT_DAY_LENGTH / 24; // 1000 ticks = 1 Minecraft hour

    public TimeManager() {
    }

    /**
     * Gets the current Minecraft world time in ticks.
     */
    public long getWorldTime(World world) {
        if (world == null) {
            return 0L;
        }
        return world.getTime();
    }

    /**
     * Gets the current Minecraft hour (0-23).
     */
    public int getMinecraftHour(World world) {
        if (world == null) {
            return 0;
        }
        int time = world.getTime();
        return (int) (time % MINECRAFT_DAY_LENGTH / MINECRAFT_HOUR_LENGTH);
    }

    /**
     * Gets the current Minecraft minute (0-59).
     */
    public int getMinecraftMinute(World world) {
        if (world == null) {
            return 0;
        }
        int time = world.getTime();
        int minuteTicks = time % MINECRAFT_HOUR_LENGTH;
        return minuteTicks / (MINECRAFT_HOUR_LENGTH / 60);
    }

    /**
     * Gets the current Minecraft time formatted as "HH:MM".
     */
    public String getFormattedTime(World world) {
        if (world == null) {
            return "00:00";
        }
        int hour = getMinecraftHour(world);
        int minute = getMinecraftMinute(world);
        return String.format("%02d:%02d", hour, minute);
    }

    /**
     * Gets the current Minecraft day count.
     * Minecraft day starts at 0 and increments after 24000 ticks.
     */
    public int getMinecraftDay(World world) {
        if (world == null) {
            return 0;
        }
        return (int) (world.getTime() / MINECRAFT_DAY_LENGTH);
    }

    /**
     * Gets the time phase based on Minecraft world time.
     * Phases: Morning (0-6), Day (6-18), Evening (18-21), Night (21-24)
     */
    public TimePhase getTimePhase(World world) {
        if (world == null) {
            return TimePhase.NIGHT;
        }
        int hour = getMinecraftHour(world);
        return TimePhase.fromHour(hour);
    }

    /**
     * Gets the current Minecraft timestamp in real milliseconds for sync purposes.
     */
    public long getWorldTimeInMilliseconds(World world) {
        if (world == null) {
            return 0L;
        }
        return world.getTime();
    }

    /**
     * Checks if it's morning (sunrise period: hours 0-6).
     */
    public boolean isMorning(World world) {
        if (world == null) {
            return false;
        }
        int hour = getMinecraftHour(world);
        return hour >= 0 && hour < 6;
    }

    /**
     * Checks if it's daytime.
     */
    public boolean isDay(World world) {
        if (world == null) {
            return false;
        }
        int hour = getMinecraftHour(world);
        return hour >= 6 && hour < 18;
    }

    /**
     * Checks if it's evening (sunset period: hours 18-21).
     */
    public boolean isEvening(World world) {
        if (world == null) {
            return false;
        }
        int hour = getMinecraftHour(world);
        return hour >= 18 && hour < 21;
    }

    /**
     * Checks if it's night.
     */
    public boolean isNight(World world) {
        if (world == null) {
            return false;
        }
        int hour = getMinecraftHour(world);
        return hour >= 21 || hour < 0;
    }

    /**
     * Gets the approximate progress within the current time phase (0.0 to 1.0).
     */
    public float getPhaseProgress(World world) {
        if (world == null) {
            return 0.0f;
        }
        int hour = getMinecraftHour(world);
        int phase = getTimePhase(world).ordinal();
        int phaseSize = 6; // Each phase is roughly 6 hours
        int phaseStart = phase * phaseSize;
        int currentProgress = hour - phaseStart;
        return currentProgress / (float) phaseSize;
    }
}