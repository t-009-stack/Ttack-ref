package a2;

import r3.e0;
import x3.m;
import y2.o;
import y2.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final m f107a;

    static {
        float f10 = 40;
        float f11 = 10;
        f107a = new m(f11, f10, f11, f10);
    }

    public static final r a(boolean z3, boolean z10, r8.a aVar) {
        r rVar = o.f9663a;
        if (z3 && f.f113a) {
            if (z10) {
                rVar = new e0(f107a);
            }
            return rVar.e(new a(aVar));
        }
        return rVar;
    }
}
