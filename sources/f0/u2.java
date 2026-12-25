package f0;

import android.util.Range;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface u2 extends j0.l, d1 {
    public static final g A;
    public static final g B;
    public static final g C;
    public static final g D;
    public static final g E;
    public static final g F;
    public static final g G;
    public static final g H;

    /* renamed from: t, reason: collision with root package name */
    public static final g f3288t = new g("camerax.core.useCase.defaultSessionConfig", g2.class, null);

    /* renamed from: u, reason: collision with root package name */
    public static final g f3289u = new g("camerax.core.useCase.defaultCaptureConfig", r0.class, null);

    /* renamed from: v, reason: collision with root package name */
    public static final g f3290v = new g("camerax.core.useCase.sessionConfigUnpacker", s.i0.class, null);

    /* renamed from: w, reason: collision with root package name */
    public static final g f3291w = new g("camerax.core.useCase.captureConfigUnpacker", s.f0.class, null);

    /* renamed from: x, reason: collision with root package name */
    public static final g f3292x;

    /* renamed from: y, reason: collision with root package name */
    public static final g f3293y;

    /* renamed from: z, reason: collision with root package name */
    public static final g f3294z;

    static {
        Class cls = Integer.TYPE;
        f3292x = new g("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        f3293y = new g("camerax.core.useCase.sessionType", cls, null);
        f3294z = new g("camerax.core.useCase.targetFrameRate", Range.class, null);
        A = new g("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        Class cls2 = Boolean.TYPE;
        B = new g("camerax.core.useCase.zslDisabled", cls2, null);
        C = new g("camerax.core.useCase.highResolutionDisabled", cls2, null);
        D = new g("camerax.core.useCase.captureType", w2.class, null);
        E = new g("camerax.core.useCase.previewStabilizationMode", cls, null);
        F = new g("camerax.core.useCase.videoStabilizationMode", cls, null);
        G = new g("camerax.core.useCase.takePictureManagerProvider", t2.class, null);
        H = new g("camerax.core.useCase.streamUseCase", j2.class, null);
    }

    default j2 j() {
        j2 j2Var = (j2) i(H, j2.Q);
        Objects.requireNonNull(j2Var);
        return j2Var;
    }

    default w2 n() {
        return (w2) b(D);
    }

    default int w() {
        return ((Integer) i(E, 0)).intValue();
    }
}
