package o6;

import android.os.Build;
import p6.e;
import p6.f;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements c {

    /* renamed from: b, reason: collision with root package name */
    public final e f7076b;

    public d() {
        e eVar;
        if (Build.VERSION.SDK_INT >= 34) {
            eVar = f.f7585b;
        } else {
            eVar = p6.c.e;
        }
        this.f7076b = eVar;
        z.c.a(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
