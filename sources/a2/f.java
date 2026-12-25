package a2;

import android.os.Build;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f113a;

    static {
        boolean z3;
        if (Build.VERSION.SDK_INT >= 34) {
            z3 = true;
        } else {
            z3 = false;
        }
        f113a = z3;
    }
}
