package com.gamereverse.hub.utils;

/**
 * AnimationUtils - Utility class for animation easing functions
 * Provides smooth animation transitions using easing functions
 */
public class AnimationUtils {
    /**
     * Linear interpolation
     */
    public static float linear(float progress) {
        return progress;
    }

    /**
     * Ease in (slow start, fast end)
     */
    public static float easeIn(float progress) {
        return progress * progress;
    }

    /**
     * Ease out (fast start, slow end)
     */
    public static float easeOut(float progress) {
        return progress * (2 - progress);
    }

    /**
     * Ease in out (slow start, fast middle, slow end)
     */
    public static float easeInOut(float progress) {
        if (progress < 0.5f) {
            return 2 * progress * progress;
        } else {
            return -1 + (4 - 2 * progress) * progress;
        }
    }

    /**
     * Bounce easing function
     */
    public static float easeOutBounce(float progress) {
        if (progress < 0.36363636) {
            return 7.5685f * progress * progress;
        } else if (progress < 0.727272725) {
            progress -= 0.545454545f;
            return 7.5685f * progress * progress + 0.75f;
        } else {
            progress -= 0.909090909f;
            return 7.5685f * progress * progress + 0.9375f;
        }
    }

    /**
     * Cubic ease in
     */
    public static float easeInCubic(float progress) {
        return progress * progress * progress;
    }

    /**
     * Cubic ease out
     */
    public static float easeOutCubic(float progress) {
        float f = progress - 1;
        return f * f * f + 1;
    }

    /**
     * Elastic ease out
     */
    public static float easeOutElastic(float progress) {
        if (progress == 0) return 0;
        if (progress == 1) return 1;

        float p = 0.3f;
        float a = 1;
        float s = p / 4;

        return (float) (a * Math.pow(2, -10 * progress) * Math.sin((progress - s) * (2 * Math.PI) / p) + 1);
    }

    /**
     * Map a value from one range to another
     */
    public static float map(float value, float fromMin, float fromMax, float toMin, float toMax) {
        return toMin + (value - fromMin) * (toMax - toMin) / (fromMax - fromMin);
    }

    /**
     * Clamp a value between min and max
     */
    public static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    /**
     * Smooth step function for smooth transitions
     */
    public static float smoothstep(float edge0, float edge1, float x) {
        x = clamp((x - edge0) / (edge1 - edge0), 0, 1);
        return x * x * (3 - 2 * x);
    }

    /**
     * Get wave effect value using sine
     */
    public static float wave(float time, float amplitude, float frequency) {
        return (float) (Math.sin(time * frequency) * amplitude);
    }

    /**
     * Get pulse effect using sine, oscillates from 0 to 1
     */
    public static float pulse(long currentTime, long duration) {
        long cycle = currentTime % duration;
        float progress = (float) cycle / duration;
        return (float) (Math.sin(progress * Math.PI) * 0.5f + 0.5f);
    }
}
