package m1;

import d9.z;
import f1.n1;
import j1.g2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final n f6563a;

    /* JADX WARN: Type inference failed for: r5v0, types: [v3.o0, java.lang.Object] */
    static {
        ?? obj = new Object();
        n1 n1Var = n1.P;
        f6563a = new n(null, 0, false, 0.0f, obj, 0.0f, false, z.a(h8.i.P), f2.f.a(), 0, new g2(6), new g2(7), d8.v.P, 0, 0, 0, n1Var, 0, 0);
    }

    public static final v a(int i10, int i11, k2.r rVar) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        Object[] objArr = new Object[0];
        l0.a aVar = v.f6541w;
        boolean e = rVar.e(i10) | rVar.e(0);
        Object Q = rVar.Q();
        if (e || Q == k2.m.f5607a) {
            Q = new l1.x(i10, 1);
            rVar.m0(Q);
        }
        return (v) v2.m.e(objArr, aVar, (r8.a) Q, rVar, 0);
    }
}
