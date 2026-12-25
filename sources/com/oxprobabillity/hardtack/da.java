package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class da implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.a Q;

    public /* synthetic */ da(int i10, r8.a aVar) {
        this.P = i10;
        this.Q = aVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        h1.k kVar;
        int i10;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.q1) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    w5.n("xmark", e9.F1("Close", new Object[0], null, null, 28), 0L, 0.0f, 0L, false, 0.0f, null, this.Q, rVar, 6, 252);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj2;
                ((Integer) obj3).getClass();
                rVar2.c0(-756081143);
                d1.b1 b1Var = (d1.b1) rVar2.k(d1.y0.f2636a);
                if (b1Var != null) {
                    rVar2.c0(-1604682242);
                    rVar2.q(false);
                    kVar = null;
                } else {
                    rVar2.c0(-1604549624);
                    Object Q = rVar2.Q();
                    if (Q == k2.m.f5607a) {
                        Q = new h1.k();
                        rVar2.m0(Q);
                    }
                    kVar = (h1.k) Q;
                    rVar2.q(false);
                }
                y2.r j7 = d1.n.j(y2.o.f9663a, kVar, b1Var, true, null, null, this.Q);
                rVar2.q(false);
                return j7;
            default:
                v3.p0 p0Var = (v3.p0) obj;
                v3.m0 m0Var = (v3.m0) obj2;
                u4.a aVar = (u4.a) obj3;
                float f10 = ((u4.f) this.Q.a()).P;
                long j9 = aVar.f8670a;
                if (!u4.f.b(f10, Float.NaN)) {
                    i10 = p0Var.P(f10);
                } else {
                    i10 = 0;
                }
                v3.c1 e = m0Var.e(u4.a.a(aVar.f8670a, 0, 0, u4.b.f(j9, i10), 0, 11));
                return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 4));
        }
    }
}
