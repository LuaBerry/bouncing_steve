package dev.lua.bouncingsteve;

/**
 * Converts the shared beat phase into a smooth squash-and-stretch transform.
 *
 * <p>One half of every beat is used to open/stretch, and the other half is
 * used to squash again. There is no separate hold section at either end.</p>
 */
public final class BounceAnimation {
    /*
     * Y축 크기.
     *
     * 기존 애니메이션과 대략 같은 높이 범위를 유지한다.
     * 0.62 = 최대 압축 시 원래 높이의 62%
     * 1.13 = 최대 스트레치 시 원래 높이의 113%
     */
    public static final float MIN_VERTICAL_SCALE = 0.62f;
    public static final float MAX_VERTICAL_SCALE = 1.13f;

    /*
     * X/Z축 크기.
     *
     * 1.75 = 최대 압축 시 원래 너비의 175%
     * 0.94 = 공중에서 길게 펴질 때 약간 가늘어짐
     */
    public static final float MAX_HORIZONTAL_SCALE = 1.75f;
    public static final float MIN_HORIZONTAL_SCALE = 0.94f;

    // 기존 점프 높이는 유지
    public static final float HOP_HEIGHT_BLOCKS = 0.10f;

    private BounceAnimation() {
    }

    public static Transform current() {
        float phase = BounceController.phase();

        if (Float.isNaN(phase)) {
            return Transform.IDENTITY;
        }

        /*
         * phase 0.0:
         * 정확한 비트/착지 순간. 완전히 눌린 상태.
         *
         * phase 0.5:
         * 박자의 정중앙. 완전히 펴진 상태.
         *
         * phase 1.0:
         * 다음 비트/착지 순간. 다시 완전히 눌린 상태.
         *
         * sin² 곡선을 사용하므로:
         * 0.0 -> 0.5 동안 천천히 펴지고
         * 0.5 -> 1.0 동안 천천히 눌린다.
         *
         * 눌린 상태나 펴진 상태를 따로 유지하는 구간은 없다.
         */
        float wave = (float) Math.sin(Math.PI * phase);
        float openProgress = wave * wave;

        float verticalScale = lerp(
                MIN_VERTICAL_SCALE,
                MAX_VERTICAL_SCALE,
                openProgress
        );

        float horizontalScale = lerp(
                MAX_HORIZONTAL_SCALE,
                MIN_HORIZONTAL_SCALE,
                openProgress
        );

        float lift = HOP_HEIGHT_BLOCKS * openProgress;

        return new Transform(
                horizontalScale,
                verticalScale,
                lift
        );
    }

    private static float lerp(
            float start,
            float end,
            float progress
    ) {
        return start + (end - start) * progress;
    }

    public record Transform(
            float horizontalScale,
            float verticalScale,
            float lift
    ) {
        private static final Transform IDENTITY =
                new Transform(1.0f, 1.0f, 0.0f);
    }
}
