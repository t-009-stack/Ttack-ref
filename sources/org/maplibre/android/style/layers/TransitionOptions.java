package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class TransitionOptions {

    @a
    private long delay;

    @a
    private long duration;

    @a
    private boolean enablePlacementTransitions;

    public TransitionOptions(long j7, long j9, boolean z3) {
        this.duration = j7;
        this.delay = j9;
        this.enablePlacementTransitions = z3;
    }

    @a
    @Deprecated
    public static TransitionOptions fromTransitionOptions(long j7, long j9) {
        return new TransitionOptions(j7, j9, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TransitionOptions transitionOptions = (TransitionOptions) obj;
            if (this.duration == transitionOptions.duration && this.delay == transitionOptions.delay && this.enablePlacementTransitions == transitionOptions.enablePlacementTransitions) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.duration;
        int i10 = ((int) (j7 ^ (j7 >>> 32))) * 31;
        long j9 = this.delay;
        return ((i10 + ((int) ((j9 >>> 32) ^ j9))) * 31) + (this.enablePlacementTransitions ? 1 : 0);
    }

    public final String toString() {
        return "TransitionOptions{duration=" + this.duration + ", delay=" + this.delay + ", enablePlacementTransitions=" + this.enablePlacementTransitions + '}';
    }

    @a
    public static TransitionOptions fromTransitionOptions(long j7, long j9, boolean z3) {
        return new TransitionOptions(j7, j9, z3);
    }
}
