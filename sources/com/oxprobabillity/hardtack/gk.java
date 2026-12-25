package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class gk implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ k2.z0 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ gk(d1.t1 t1Var, l1.w wVar, Integer num, k2.z0 z0Var, k2.z0 z0Var2) {
        this.R = t1Var;
        this.S = wVar;
        this.T = num;
        this.Q = z0Var;
        this.U = z0Var2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        switch (this.P) {
            case 0:
                d1.t1 t1Var = (d1.t1) this.R;
                l1.w wVar = (l1.w) this.S;
                Integer num = (Integer) this.T;
                k2.z0 z0Var = (k2.z0) this.U;
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    k2.z0 z0Var2 = this.Q;
                    boolean booleanValue = ((Boolean) z0Var2.getValue()).booleanValue();
                    y2.r rVar2 = y2.o.f9663a;
                    if (!booleanValue) {
                        rVar2 = d1.n.r(rVar2, t1Var, false);
                    }
                    y2.r e = rVar2.e(j1.u1.f5064c);
                    j1.j1 f10 = j1.d.f(0.0f, 6, 12, 40, 1);
                    boolean g5 = rVar.g(num);
                    Object Q = rVar.Q();
                    if (g5 || Q == k2.m.f5607a) {
                        Q = new q2(z0Var, num, z0Var2, 4);
                        rVar.m0(Q);
                    }
                    f2.f.c(e, wVar, f10, false, null, null, null, false, null, (r8.c) Q, rVar, 0, 504);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                y2.r rVar3 = (y2.r) this.R;
                s2.d dVar = (s2.d) this.S;
                z1.c cVar = (z1.c) this.T;
                r8.a aVar = (r8.a) this.U;
                k2.r rVar4 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar4.T(intValue2 & 1, z10)) {
                    Object Q2 = rVar4.Q();
                    if (Q2 == k2.m.f5607a) {
                        Q2 = new nj(this.Q, 15);
                        rVar4.m0(Q2);
                    }
                    y2.r m10 = v3.x.m(rVar3, (r8.c) Q2);
                    v3.n0 d10 = j1.q.d(y2.c.P, true);
                    int hashCode = Long.hashCode(rVar4.T);
                    k2.o1 m11 = rVar4.m();
                    y2.r c10 = y2.a.c(rVar4, m10);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar4.f0();
                    if (rVar4.S) {
                        rVar4.l(fVar);
                    } else {
                        rVar4.p0();
                    }
                    k2.s.D(d10, rVar4, x3.g.f9320f);
                    k2.s.D(m11, rVar4, x3.g.e);
                    k2.s.u(rVar4, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar4, x3.g.f9322h);
                    k2.s.D(c10, rVar4, x3.g.f9319d);
                    dVar.e(rVar4, 0);
                    cVar.b(aVar, rVar4, 6);
                    rVar4.q(true);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ gk(y2.r rVar, k2.z0 z0Var, s2.d dVar, z1.c cVar, r8.a aVar) {
        this.R = rVar;
        this.Q = z0Var;
        this.S = dVar;
        this.T = cVar;
        this.U = aVar;
    }
}
