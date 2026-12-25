package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class fc implements r8.g {
    public final /* synthetic */ List P;
    public final /* synthetic */ ag Q;

    public fc(List list, ag agVar) {
        this.P = list;
        this.Q = agVar;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        boolean z3;
        String h6;
        String str;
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
            List list = (List) this.P.get(intValue);
            rVar.c0(-1360520346);
            j1.d0 d0Var = j1.u1.f5062a;
            ag agVar = this.Q;
            boolean g5 = rVar.g(agVar) | rVar.i(list);
            Object Q = rVar.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new ba.k(1, agVar, list);
                rVar.m0(Q);
            }
            y2.r B = j1.d.B(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar, 15), 0.0f, 10, 1);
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
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar2 = x3.g.f9322h;
            k2.s.z(rVar, dVar2);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            List list2 = wk.f2347a;
            w5.K(wk.c((s1) list.get(0)), pn.b().f1934m, 40, rVar, 384, 0);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.g(2), y2.c.f9650b0, rVar, 6);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, b1Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar2);
            k2.s.D(c11, rVar, eVar4);
            String str2 = ((s1) list.get(0)).f2162d;
            m4.z zVar = q8.f2058a;
            w5.Q(str2, q8.j(19, q8.f2059b), 0L, null, 2, null, false, 0.0f, rVar, 24576, 236);
            w5.i(((s1) list.get(0)).e, null, q8.e(), 2, null, rVar, 3072, 18);
            if (list.size() > 1 && !s8.j.b(h7.h(((s1) list.get(0)).f2168k), h7.h(((s1) d8.o.o0(list)).f2168k))) {
                h6 = e9.F1("{0} to {1}", new Object[]{h7.h(((s1) list.get(0)).f2168k), h7.h(((s1) d8.o.o0(list)).f2168k)}, null, null, 28);
            } else {
                h6 = h7.h(((s1) list.get(0)).f2168k);
            }
            y0 y0Var = y0.f2389a;
            String e = y0.e(((s1) list.get(0)).d());
            if (e == null || (str = ", ".concat(e)) == null) {
                str = BuildConfig.FLAVOR;
            }
            w5.i(e2.a.i(h6, str), null, q8.b(12, false), 0, null, rVar, 0, 26);
            rVar.q(true);
            w5.J("chevron.right", pn.b().f1927f, 20, null, null, rVar, 390, 24);
            rVar.q(true);
            w5.r(54, rVar, 6, 0);
            rVar.q(false);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
