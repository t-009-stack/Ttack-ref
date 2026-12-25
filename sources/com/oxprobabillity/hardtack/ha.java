package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ha implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ r9 Q;

    public /* synthetic */ ha(r9 r9Var) {
        this.Q = r9Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        long j7;
        long j9;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    r9 r9Var = this.Q;
                    ArrayList c10 = r9Var.c();
                    boolean z10 = r9Var.e;
                    if (c10.size() > 1) {
                        rVar.c0(501124215);
                        float f10 = 10;
                        y2.r D = j1.d.D(j1.d.B(d1.n.e(j1.u1.f5062a, f3.i0.b(z.c.K(new f3.s(f3.s.b(0.0f, pn.b().f1923a)), new f3.s(pn.b().f1923a)))), jf.f1825a, 0.0f, 2), 0.0f, f10, 0.0f, f10, 5);
                        v3.n0 d10 = j1.q.d(y2.c.T, false);
                        int hashCode = Long.hashCode(rVar.T);
                        k2.o1 m10 = rVar.m();
                        y2.r c11 = y2.a.c(rVar, D);
                        x3.h.O.getClass();
                        r8.a aVar = x3.g.f9317b;
                        rVar.f0();
                        if (rVar.S) {
                            rVar.l(aVar);
                        } else {
                            rVar.p0();
                        }
                        k2.s.D(d10, rVar, x3.g.f9320f);
                        k2.s.D(m10, rVar, x3.g.e);
                        k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                        k2.s.z(rVar, x3.g.f9322h);
                        k2.s.D(c11, rVar, x3.g.f9319d);
                        String F1 = e9.F1("One step at a time", new Object[0], null, null, 28);
                        mh b10 = pn.b();
                        if (z10) {
                            j7 = b10.f1931j;
                        } else {
                            j7 = b10.f1928g;
                        }
                        if (z10) {
                            j9 = pn.b().f1932k;
                        } else {
                            j9 = pn.b().f1929h;
                        }
                        y2.r V = w5.V(j1.u1.r(y2.o.f9663a, 0.0f, 700, 1), "step-mode");
                        boolean g5 = rVar.g(r9Var);
                        Object Q = rVar.Q();
                        if (g5 || Q == k2.m.f5607a) {
                            Q = new aa(r9Var, 0);
                            rVar.m0(Q);
                        }
                        w5.d(F1, "hand.tap.fill", j7, j9, false, false, false, null, V, (r8.a) Q, rVar, 48, 240);
                        rVar.q(true);
                        rVar.q(false);
                    } else {
                        rVar.c0(-1644593755);
                        rVar.q(false);
                    }
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                ((Integer) obj2).getClass();
                e9.F(this.Q, (k2.r) obj, k2.s.G(1));
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ ha(r9 r9Var, int i10) {
        this.Q = r9Var;
    }
}
