package dev.lua.bouncingsteve;

/**
 * Global beat clock shared by every rendered living entity.
 *
 * <p>System.nanoTime() is used intentionally: the animation remains smooth and
 * synchronized even when the game is paused or the client tick rate varies.</p>
 */
public final class BounceController {
    public static final float DEFAULT_BPM = 130.0f;
    public static final float MIN_BPM = 30.0f;
    public static final float MAX_BPM = 300.0f;

    private static final float BPM_STEP = 1.0f;

    private static float bpm = DEFAULT_BPM;
    private static boolean enabled = true;
    private static long epochNanos = System.nanoTime();

    private BounceController() {
    }

    /**
     * Returns a value in [0, 1) for the current beat.
     * 0.0 is the contact/squash moment and 0.5 is the middle of the beat.
     */
    public static float phase() {
        return phaseAt(System.nanoTime());
    }

    private static float phaseAt(long now) {
        if (!enabled) {
            return Float.NaN;
        }

        double elapsedSeconds = (now - epochNanos) / 1_000_000_000.0;
        double elapsedBeats = elapsedSeconds * bpm / 60.0;
        return (float) (elapsedBeats - Math.floor(elapsedBeats));
    }

    /** Makes the current instant the start/contact point of a beat. */
    public static void resetToNow() {
        epochNanos = System.nanoTime();
    }

    public static boolean toggle() {
        enabled = !enabled;

        if (enabled) {
            resetToNow();
        }

        return enabled;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static float getBpm() {
        return bpm;
    }

    public static float increaseBpm() {
        return setBpmKeepingPhase(bpm + BPM_STEP);
    }

    public static float decreaseBpm() {
        return setBpmKeepingPhase(bpm - BPM_STEP);
    }

    private static float setBpmKeepingPhase(float requestedBpm) {
        long now = System.nanoTime();
        float oldPhase = phaseAt(now);

        bpm = clamp(requestedBpm, MIN_BPM, MAX_BPM);

        if (enabled && !Float.isNaN(oldPhase)) {
            // Preserve the visual position inside the current beat while changing speed.
            double secondsIntoBeat = oldPhase * 60.0 / bpm;
            epochNanos = now - (long) (secondsIntoBeat * 1_000_000_000.0);
        } else {
            epochNanos = now;
        }

        return bpm;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
