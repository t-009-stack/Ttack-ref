package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j implements r8.g {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        long j7;
        int i10;
        int i11 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        boolean z3 = false;
        Object[] objArr = 0;
        Object obj5 = this.S;
        Object obj6 = this.R;
        Object obj7 = this.Q;
        switch (i11) {
            case 0:
                m8 m8Var = (m8) obj2;
                k2.r rVar = (k2.r) obj3;
                ((Integer) obj4).getClass();
                s8.j.f("$this$AnimatedContent", (a1.s) obj);
                s8.j.f("e", m8Var);
                ((v2.c) obj7).a(m8Var.f1915b, s2.i.c(61807366, new k(m8Var, (om) obj6, (s2.d) obj5, objArr == true ? 1 : 0), rVar), rVar, 48);
                return a0Var;
            default:
                Integer num = (Integer) obj7;
                k2.z0 z0Var = (k2.z0) obj6;
                k2.z0 z0Var2 = (k2.z0) obj5;
                int intValue = ((Integer) obj2).intValue();
                k2.r rVar2 = (k2.r) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                s8.j.f("$this$items", (l1.d) obj);
                if ((intValue2 & 48) == 0) {
                    if (rVar2.e(intValue)) {
                        i10 = 32;
                    } else {
                        i10 = 16;
                    }
                    intValue2 |= i10;
                }
                if ((intValue2 & 145) != 144) {
                    z3 = true;
                }
                if (rVar2.T(intValue2 & 1, z3)) {
                    int i12 = intValue + 1;
                    if (num != null && i12 == num.intValue()) {
                        j7 = f3.s.b(0.2f, pn.b().f1928g);
                    } else {
                        j7 = f3.s.f3585f;
                    }
                    f3.k0 k0Var = f3.y.f3602b;
                    y2.o oVar = y2.o.f9663a;
                    y2.r B = j1.d.B(d1.n.f(oVar, j7, k0Var), 0.0f, (float) 0.5d, 1);
                    j1.p1 a10 = j1.n1.a(j1.j.g(12), y2.c.Y, rVar2, 6);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.r c10 = y2.a.c(rVar2, B);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a10, rVar2, x3.g.f9320f);
                    k2.s.D(m10, rVar2, x3.g.e);
                    k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar2, x3.g.f9322h);
                    k2.s.D(c10, rVar2, x3.g.f9319d);
                    String valueOf = String.valueOf(i12);
                    m4.z zVar = q8.f2058a;
                    w5.Q(valueOf, q8.a(12.5d), f3.s.b(0.7f, pn.b().f1927f), j1.u1.q(oVar, 44), 0, new t4.k(6), false, 0.0f, rVar2, 3072, 208);
                    h2.c7.c((i4.g) ((List) z0Var.getValue()).get(intValue), null, pn.b().e, 0L, 0L, 0L, 0, ((Boolean) z0Var2.getValue()).booleanValue(), 0, 0, null, null, q8.a(12.5d), rVar2, 0, 0, 253946);
                    rVar2.q(true);
                } else {
                    rVar2.W();
                }
                return a0Var;
        }
    }
}
