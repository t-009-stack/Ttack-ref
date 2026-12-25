package a1;

import b1.z1;
import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final b1.y0 f59a = b1.e.o(0.0f, 0.0f, null, 7);

    public static final u2 a(long j7, b1.y0 y0Var, String str, k2.r rVar, int i10, int i11) {
        if ((i11 & 2) != 0) {
            y0Var = f59a;
        }
        b1.y0 y0Var2 = y0Var;
        if ((i11 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean g5 = rVar.g(f3.s.f(j7));
        Object Q = rVar.Q();
        if (g5 || Q == k2.m.f5607a) {
            z1 z1Var = new z1(d.T, new h(1, f3.s.f(j7)));
            rVar.m0(z1Var);
            Q = z1Var;
        }
        return b1.h.c(new f3.s(j7), (z1) Q, y0Var2, null, str2, rVar, (i10 << 6) & 57344, 8);
    }
}
