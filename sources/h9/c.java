package h9;

import i9.t;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final h8.c[] f4502a = new h8.c[0];

    /* renamed from: b, reason: collision with root package name */
    public static final t f4503b = new t("NULL", 0);

    public static final Object a(h8.h hVar, Object obj, Object obj2, r8.e eVar, h8.c cVar) {
        Object e;
        Object n9 = i9.b.n(hVar, obj2);
        try {
            o oVar = new o(cVar, hVar);
            if (eVar == null) {
                e = f2.f.K(eVar, obj, oVar);
            } else {
                w.b(2, eVar);
                e = eVar.e(obj, oVar);
            }
            i9.b.g(hVar, n9);
            if (e == i8.a.P) {
                s8.j.f("frame", cVar);
            }
            return e;
        } catch (Throwable th) {
            i9.b.g(hVar, n9);
            throw th;
        }
    }
}
