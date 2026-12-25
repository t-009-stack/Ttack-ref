package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class af implements r8.g {
    public final /* synthetic */ ArrayList P;

    public af(ArrayList arrayList) {
        this.P = arrayList;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        boolean z3;
        int i11;
        int i12;
        l1.d dVar = (l1.d) obj;
        int intValue = ((Number) obj2).intValue();
        k2.r rVar = (k2.r) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            if (rVar.g(dVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i10 = i12 | intValue2;
        } else {
            i10 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            if (rVar.e(intValue)) {
                i11 = 32;
            } else {
                i11 = 16;
            }
            i10 |= i11;
        }
        if ((i10 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            y7.e2 e2Var = (y7.e2) this.P.get(intValue);
            rVar.c0(-2014642142);
            y2.r B = j1.d.B(y2.o.f9663a, 0.0f, 9, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar, 54);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, B);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            w5.J(e9.m1(e2Var.f9997c), pn.b().f1930i, 26, null, null, rVar, 384, 24);
            String str = e2Var.f9996b;
            m4.z zVar = q8.f2058a;
            i4.p0 g5 = q8.g();
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            w5.Q(str, g5, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar, 0, 244);
            w5.Q(x5.T(e2Var.e), q8.b(12, false), pn.b().f1927f, null, 0, null, false, 0.0f, rVar, 0, 248);
            rVar.q(true);
            rVar.q(false);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
