package l1;

import f1.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final p f6106a = new p(null, 0, false, 0.0f, new Object(), 0.0f, false, d9.z.a(h8.i.P), f2.f.a(), u4.b.b(0, 0, 15), d8.v.P, 0, 0, 0, false, n1.P, 0, 0);

    public static final w a(int i10, int i11, k2.r rVar) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        Object[] objArr = new Object[0];
        l0.a aVar = w.f6083x;
        boolean e = rVar.e(i10) | rVar.e(0);
        Object Q = rVar.Q();
        if (e || Q == k2.m.f5607a) {
            Q = new x(i10, 0);
            rVar.m0(Q);
        }
        return (w) v2.m.e(objArr, aVar, (r8.a) Q, rVar, 0);
    }
}
