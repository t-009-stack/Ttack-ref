package h2;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h6 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4167a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4168b;

    public /* synthetic */ h6(int i10, Object obj) {
        this.f4167a = i10;
        this.f4168b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, s8.s] */
    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        v3.c1 e;
        int i10;
        int max;
        int i11;
        int i12;
        int I;
        int i13;
        int I2;
        switch (this.f4167a) {
            case 0:
                m6 m6Var = (m6) this.f4168b;
                int i14 = m6Var.P;
                float[] fArr = m6Var.U;
                f1.n1 n1Var = m6Var.f4299a0;
                int size = list.size();
                int i15 = 0;
                for (int i16 = 0; i16 < size; i16++) {
                    v3.m0 m0Var = (v3.m0) list.get(i16);
                    if (v3.x.i(m0Var) == v5.P) {
                        final v3.c1 e10 = m0Var.e(j7);
                        int size2 = list.size();
                        for (int i17 = 0; i17 < size2; i17++) {
                            v3.m0 m0Var2 = (v3.m0) list.get(i17);
                            if (v3.x.i(m0Var2) == v5.Q) {
                                f1.n1 n1Var2 = f1.n1.P;
                                boolean z3 = true;
                                if (n1Var == n1Var2) {
                                    e = m0Var2.e(u4.a.a(u4.b.j(0, -e10.Q, 1, j7), 0, 0, 0, 0, 14));
                                } else {
                                    e = m0Var2.e(u4.a.a(u4.b.j(-e10.P, 0, 2, j7), 0, 0, 0, 0, 11));
                                }
                                final ?? obj = new Object();
                                float c10 = m6Var.c();
                                if (!s8.j.a(c10, d8.l.g0(fArr)) && !s8.j.a(c10, d8.l.k0(fArr))) {
                                    z3 = false;
                                }
                                int d02 = e.d0(k6.f4247f);
                                if (d02 != Integer.MIN_VALUE) {
                                    i15 = d02;
                                }
                                if (n1Var == n1Var2) {
                                    i10 = Math.max(e.P, e10.P);
                                    int i18 = e10.Q;
                                    int i19 = e.Q;
                                    max = i18 + i19;
                                    i11 = (i10 - e.P) / 2;
                                    i12 = i18 / 2;
                                    i13 = (i10 - e10.P) / 2;
                                    if (i14 > 0 && !z3) {
                                        I2 = u8.b.I((i19 - (i15 * 2)) * c10) + i15;
                                    } else {
                                        I2 = u8.b.I(i19 * c10);
                                    }
                                    obj.P = I2;
                                } else {
                                    i10 = e10.P + e.P;
                                    max = Math.max(e.Q, e10.Q);
                                    i11 = e10.P / 2;
                                    i12 = (max - e.Q) / 2;
                                    if (i14 > 0 && !z3) {
                                        I = u8.b.I((e.P - (i15 * 2)) * c10) + i15;
                                    } else {
                                        I = u8.b.I(e.P * c10);
                                    }
                                    i13 = I;
                                    obj.P = (max - e10.Q) / 2;
                                }
                                final int i20 = i12;
                                final int i21 = i11;
                                final int i22 = i13;
                                m6Var.V.i(i10);
                                m6Var.W.i(max);
                                final v3.c1 c1Var = e;
                                return p0Var.x0(i10, max, d8.w.P, new r8.c() { // from class: h2.g6
                                    @Override // r8.c
                                    public final Object g(Object obj2) {
                                        v3.b1 b1Var = (v3.b1) obj2;
                                        v3.b1.l(b1Var, v3.c1.this, i21, i20);
                                        v3.b1.l(b1Var, e10, i22, obj.P);
                                        return c8.a0.f1343a;
                                    }
                                });
                            }
                        }
                        w4.a.b("Collection contains no element matching the predicate.");
                        throw new RuntimeException();
                    }
                }
                w4.a.b("Collection contains no element matching the predicate.");
                throw new RuntimeException();
            default:
                return p0Var.x0(u4.a.h(j7), u4.a.g(j7), d8.w.P, new s1.h(2, list, this));
        }
    }
}
