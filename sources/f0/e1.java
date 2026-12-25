package f0;

import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface e1 extends z1 {

    /* renamed from: j, reason: collision with root package name */
    public static final g f3153j = new g("camerax.core.imageOutput.targetAspectRatio", z.c.class, null);

    /* renamed from: k, reason: collision with root package name */
    public static final g f3154k;

    /* renamed from: l, reason: collision with root package name */
    public static final g f3155l;

    /* renamed from: m, reason: collision with root package name */
    public static final g f3156m;

    /* renamed from: n, reason: collision with root package name */
    public static final g f3157n;

    /* renamed from: o, reason: collision with root package name */
    public static final g f3158o;

    /* renamed from: p, reason: collision with root package name */
    public static final g f3159p;

    /* renamed from: q, reason: collision with root package name */
    public static final g f3160q;

    /* renamed from: r, reason: collision with root package name */
    public static final g f3161r;

    /* renamed from: s, reason: collision with root package name */
    public static final g f3162s;

    static {
        Class cls = Integer.TYPE;
        f3154k = new g("camerax.core.imageOutput.targetRotation", cls, null);
        f3155l = new g("camerax.core.imageOutput.appTargetRotation", cls, null);
        f3156m = new g("camerax.core.imageOutput.mirrorMode", cls, null);
        f3157n = new g("camerax.core.imageOutput.targetResolution", Size.class, null);
        f3158o = new g("camerax.core.imageOutput.defaultResolution", Size.class, null);
        f3159p = new g("camerax.core.imageOutput.maxResolution", Size.class, null);
        f3160q = new g("camerax.core.imageOutput.supportedResolutions", List.class, null);
        f3161r = new g("camerax.core.imageOutput.resolutionSelector", q0.b.class, null);
        f3162s = new g("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void k(e1 e1Var) {
        boolean z3;
        boolean a10 = e1Var.a(f3153j);
        if (((Size) e1Var.i(f3157n, null)) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (a10 && z3) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (((q0.b) e1Var.i(f3161r, null)) != null) {
            if (a10 || z3) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int l() {
        return ((Integer) i(f3154k, 0)).intValue();
    }
}
