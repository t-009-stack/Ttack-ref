package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s5 implements r8.g {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ r8.a Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public s5(ArrayList arrayList, r8.c cVar, r8.a aVar, String str) {
        this.R = arrayList;
        this.S = cVar;
        this.Q = aVar;
        this.T = str;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        boolean z3;
        long j7;
        int i11;
        int i12;
        boolean z10;
        String str;
        int i13;
        int i14 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj5 = this.T;
        Object obj6 = k2.m.f5607a;
        List list = this.R;
        int i15 = 4;
        r8.a aVar = this.Q;
        Object obj7 = this.S;
        switch (i14) {
            case 0:
                l1.d dVar = (l1.d) obj;
                int intValue = ((Number) obj2).intValue();
                k2.r rVar = (k2.r) obj3;
                int intValue2 = ((Number) obj4).intValue();
                String str2 = (String) obj5;
                r8.c cVar = (r8.c) obj7;
                if ((intValue2 & 6) == 0) {
                    if (!rVar.g(dVar)) {
                        i15 = 2;
                    }
                    i10 = intValue2 | i15;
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
                    c8.j jVar = (c8.j) ((ArrayList) list).get(intValue);
                    rVar.c0(1010835233);
                    String str3 = (String) jVar.P;
                    String str4 = (String) jVar.Q;
                    j1.d0 d0Var = j1.u1.f5062a;
                    boolean g5 = rVar.g(cVar) | rVar.g(str3) | rVar.g(aVar);
                    Object Q = rVar.Q();
                    if (g5 || Q == obj6) {
                        Q = new r5(cVar, str3, aVar, 0);
                        rVar.m0(Q);
                    }
                    y2.r h6 = j1.u1.h(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar, 15), 50, 0.0f, 2);
                    j1.p1 a10 = j1.n1.a(j1.j.f5016g, y2.c.Z, rVar, 54);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, h6);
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
                    if (s8.j.b(str3, str2)) {
                        j7 = pn.b().f1930i;
                    } else {
                        j7 = pn.b().e;
                    }
                    w5.Q(str4, null, j7, null, 0, null, false, 0.0f, rVar, 0, 250);
                    if (s8.j.b(str3, str2)) {
                        rVar.c0(-1623511671);
                        w5.J("checkmark", pn.b().f1930i, 0.0f, null, null, rVar, 6, 28);
                    } else {
                        rVar.c0(1210775544);
                    }
                    rVar.q(false);
                    rVar.q(true);
                    w5.r(0.0f, rVar, 0, 1);
                    rVar.q(false);
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                Object obj8 = (l1.d) obj;
                int intValue3 = ((Number) obj2).intValue();
                k2.r rVar2 = (k2.r) obj3;
                int intValue4 = ((Number) obj4).intValue();
                hl hlVar = (hl) obj7;
                if ((intValue4 & 6) == 0) {
                    if (!rVar2.g(obj8)) {
                        i15 = 2;
                    }
                    i12 = intValue4 | i15;
                } else {
                    i12 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    if (rVar2.e(intValue3)) {
                        i13 = 32;
                    } else {
                        i13 = 16;
                    }
                    i12 |= i13;
                }
                if ((i12 & 147) != 146) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(i12 & 1, z10)) {
                    c8.j jVar2 = (c8.j) list.get(intValue3);
                    rVar2.c0(-869281457);
                    pl plVar = (pl) jVar2.P;
                    cp cpVar = (cp) jVar2.Q;
                    j1.d0 d0Var2 = j1.u1.f5062a;
                    boolean g10 = rVar2.g(aVar) | rVar2.g(hlVar) | rVar2.i(plVar);
                    Object Q2 = rVar2.Q();
                    if (g10 || Q2 == obj6) {
                        Q2 = new r5(aVar, hlVar, plVar);
                        rVar2.m0(Q2);
                    }
                    y2.r B = j1.d.B(j1.u1.h(w5.X(d0Var2, false, null, null, null, (r8.a) Q2, rVar2, 15), 56, 0.0f, 2), 0.0f, 6, 1);
                    j1.p1 a11 = j1.n1.a(j1.j.g(12), y2.c.Z, rVar2, 54);
                    int hashCode2 = Long.hashCode(rVar2.T);
                    k2.o1 m11 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, B);
                    x3.h.O.getClass();
                    r8.a aVar2 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(aVar2);
                    } else {
                        rVar2.p0();
                    }
                    x3.e eVar = x3.g.f9320f;
                    k2.s.D(a11, rVar2, eVar);
                    x3.e eVar2 = x3.g.e;
                    k2.s.D(m11, rVar2, eVar2);
                    Integer valueOf = Integer.valueOf(hashCode2);
                    x3.e eVar3 = x3.g.f9321g;
                    k2.s.u(rVar2, valueOf, eVar3);
                    x3.d dVar2 = x3.g.f9322h;
                    k2.s.z(rVar2, dVar2);
                    x3.e eVar4 = x3.g.f9319d;
                    k2.s.D(c11, rVar2, eVar4);
                    if (plVar instanceof ml) {
                        str = "star.fill";
                    } else if (plVar instanceof ol) {
                        str = "circle.fill";
                    } else if (s8.j.b(plVar, ll.f1909a)) {
                        str = "moon.fill";
                    } else if (s8.j.b(plVar, nl.f1960a)) {
                        str = "sun.max.fill";
                    } else if (plVar instanceof kl) {
                        str = "point.3.connected.trianglepath.dotted";
                    } else {
                        throw new RuntimeException();
                    }
                    w5.J(str, pn.b().f1930i, 0.0f, null, null, rVar2, 0, 28);
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    j1.b1 b1Var = new j1.b1(1.0f, true);
                    j1.x a12 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
                    int hashCode3 = Long.hashCode(rVar2.T);
                    k2.o1 m12 = rVar2.m();
                    y2.r c12 = y2.a.c(rVar2, b1Var);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(aVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a12, rVar2, eVar);
                    k2.s.D(m12, rVar2, eVar2);
                    a1.a.q(hashCode3, rVar2, eVar3, rVar2, dVar2);
                    k2.s.D(c12, rVar2, eVar4);
                    String name = plVar.getName();
                    m4.z zVar = q8.f2058a;
                    w5.Q(name, q8.j(21, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
                    w5.i(plVar.c((il) obj5), null, q8.e(), 2, null, rVar2, 3072, 18);
                    rVar2.q(true);
                    if (cpVar.f1548c > 0.0d) {
                        rVar2.c0(-2091363339);
                        double atan2 = (Math.atan2(cpVar.f1546a, cpVar.f1547b) / 0.017453292519943295d) % 360.0d;
                        if (atan2 != 0.0d && Math.signum(atan2) != Math.signum(360.0d)) {
                            atan2 += 360.0d;
                        }
                        w5.Q(x5.w(atan2) + " " + u8.b.H(Math.asin(f2.e.j(cpVar.f1548c, -1.0d, 1.0d)) / 0.017453292519943295d) + "°", q8.b(15, false), pn.b().f1927f, null, 0, null, false, 0.0f, rVar2, 0, 248);
                    } else {
                        rVar2.c0(-407660850);
                    }
                    rVar2.q(false);
                    rVar2.q(true);
                    w5.r(34, rVar2, 6, 0);
                    rVar2.q(false);
                } else {
                    rVar2.W();
                }
                return a0Var;
        }
    }

    public s5(List list, r8.a aVar, hl hlVar, il ilVar) {
        this.R = list;
        this.Q = aVar;
        this.S = hlVar;
        this.T = ilVar;
    }
}
