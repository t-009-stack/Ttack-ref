package d1;

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f2522a = ViewConfiguration.getScrollFriction();

    /* renamed from: b, reason: collision with root package name */
    public static final double f2523b;

    /* renamed from: c, reason: collision with root package name */
    public static final double f2524c;

    static {
        double log = Math.log(0.78d) / Math.log(0.9d);
        f2523b = log;
        f2524c = log - 1.0d;
    }
}
