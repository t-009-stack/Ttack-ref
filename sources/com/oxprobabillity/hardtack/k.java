package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class k implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        String F1;
        String F12;
        int i10;
        int i11;
        String str;
        boolean z11;
        c8.a0 a0Var;
        double d10;
        k2.r rVar;
        boolean z12;
        boolean z13;
        int i12 = this.P;
        a8.c1 c1Var = null;
        k2.f fVar = k2.m.f5607a;
        boolean z14 = false;
        c8.a0 a0Var2 = c8.a0.f1343a;
        Object obj3 = this.S;
        Object obj4 = this.R;
        Object obj5 = this.Q;
        switch (i12) {
            case 0:
                m8 m8Var = (m8) obj5;
                om omVar = (om) obj4;
                s2.d dVar = (s2.d) obj3;
                k2.r rVar2 = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z14 = true;
                }
                if (rVar2.T(intValue & 1, z14)) {
                    k2.s1 a10 = p.f2025a.a(m8Var.f1916c);
                    k2.v2 v2Var = w5.f2323a;
                    boolean g5 = rVar2.g(omVar) | rVar2.g(m8Var);
                    Object Q = rVar2.Q();
                    if (g5 || Q == fVar) {
                        a8.b1 b1Var = new a8.b1(1, omVar, om.class, "push", "push(Lcom/oxprobabillity/hardtack/Page;)V", 0, 0, 1);
                        if (m8Var.f1914a != null) {
                            c1Var = new a8.c1(0, omVar, om.class, "pop", "pop()V", 0, 0, 1);
                        }
                        Q = new ag(b1Var, c1Var);
                        rVar2.m0(Q);
                    }
                    k2.s.b(new k2.s1[]{a10, v2Var.a((ag) Q)}, s2.i.c(1149615686, new a8.t(1, m8Var, dVar), rVar2), rVar2, 56);
                } else {
                    rVar2.W();
                }
                return a0Var2;
            case BuildConfig.VERSION_CODE /* 1 */:
                ArrayList arrayList = (ArrayList) obj5;
                k2.z0 z0Var = (k2.z0) obj4;
                k2.z0 z0Var2 = (k2.z0) obj3;
                k2.r rVar3 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar3.T(intValue2 & 1, z3)) {
                    if (((Boolean) z0Var.getValue()).booleanValue()) {
                        rVar3.c0(-315586847);
                        z10 = false;
                        F1 = e9.F1("Can't read this book", new Object[0], null, null, 28);
                        F12 = e9.F1("The file may be damaged. Delete it and download it again.", new Object[0], null, null, 28);
                        i10 = 6;
                        i11 = 56;
                        str = "doc.questionmark";
                    } else {
                        z10 = false;
                        if (((List) z0Var2.getValue()) == null) {
                            rVar3.c0(-315582273);
                            j1.d0 d0Var = j1.u1.f5064c;
                            v3.n0 d11 = j1.q.d(y2.c.T, false);
                            int hashCode = Long.hashCode(rVar3.T);
                            k2.o1 m10 = rVar3.m();
                            y2.r c10 = y2.a.c(rVar3, d0Var);
                            x3.h.O.getClass();
                            x3.f fVar2 = x3.g.f9317b;
                            rVar3.f0();
                            if (rVar3.S) {
                                rVar3.l(fVar2);
                            } else {
                                rVar3.p0();
                            }
                            k2.s.D(d11, rVar3, x3.g.f9320f);
                            k2.s.D(m10, rVar3, x3.g.e);
                            k2.s.u(rVar3, Integer.valueOf(hashCode), x3.g.f9321g);
                            k2.s.z(rVar3, x3.g.f9322h);
                            k2.s.D(c10, rVar3, x3.g.f9319d);
                            w5.F(0.0f, 0L, null, rVar3, 0, 7);
                            rVar3.q(true);
                            z10 = false;
                        } else if (arrayList.isEmpty()) {
                            rVar3.c0(-315579621);
                            F1 = e9.F1("Nothing found", new Object[0], null, null, 28);
                            F12 = e9.F1("Try fewer or simpler words.", new Object[0], null, null, 28);
                            i10 = 6;
                            i11 = 56;
                            str = "magnifyingglass";
                        } else {
                            rVar3.c0(-1192952933);
                        }
                        rVar3.q(z10);
                    }
                    w5.j(str, F1, F12, null, null, rVar3, i10, i11);
                    rVar3 = rVar3;
                    rVar3.q(z10);
                } else {
                    rVar3.W();
                }
                return a0Var2;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                w5.A((String) obj5, (y2.r) obj4, (r8.a) obj3, (k2.r) obj, k2.s.G(1));
                return a0Var2;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                w5.u((String) obj5, (String) obj4, (List) obj3, (k2.r) obj, k2.s.G(1));
                return a0Var2;
            case Logger.INFO /* 4 */:
                Double d12 = (Double) obj5;
                ni niVar = (ni) obj4;
                y7.u uVar = (y7.u) obj3;
                k2.r rVar4 = (k2.r) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar4.T(intValue3 & 1, z11)) {
                    y2.o oVar = y2.o.f9663a;
                    y2.r m11 = j1.u1.m(oVar, 300);
                    y2.j jVar = y2.c.T;
                    v3.n0 d13 = j1.q.d(jVar, false);
                    int hashCode2 = Long.hashCode(rVar4.T);
                    k2.o1 m12 = rVar4.m();
                    y2.r c11 = y2.a.c(rVar4, m11);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar4.f0();
                    if (rVar4.S) {
                        rVar4.l(fVar3);
                    } else {
                        rVar4.p0();
                    }
                    x3.e eVar = x3.g.f9320f;
                    k2.s.D(d13, rVar4, eVar);
                    x3.e eVar2 = x3.g.e;
                    k2.s.D(m12, rVar4, eVar2);
                    Integer valueOf = Integer.valueOf(hashCode2);
                    x3.e eVar3 = x3.g.f9321g;
                    k2.s.u(rVar4, valueOf, eVar3);
                    x3.d dVar2 = x3.g.f9322h;
                    k2.s.z(rVar4, dVar2);
                    x3.e eVar4 = x3.g.f9319d;
                    k2.s.D(c11, rVar4, eVar4);
                    double d14 = 0.0d;
                    if (d12 != null) {
                        a0Var = a0Var2;
                        d10 = d12.doubleValue();
                    } else {
                        a0Var = a0Var2;
                        d10 = 0.0d;
                    }
                    e9.t(c3.h.g(oVar, -((float) d10)), rVar4, 0);
                    float f10 = 0;
                    float f11 = 34;
                    j1.q.a(d1.n.f(j1.u1.n(j1.d.x(oVar, f10, -140), 5, f11), pn.b().f1928g, r1.e.f7867a), rVar4, 0);
                    if (niVar != null) {
                        y7.u uVar2 = niVar.f1958d;
                        if (uVar != null) {
                            rVar4.c0(78972994);
                            j1.d0 d0Var2 = j1.u1.f5064c;
                            double v10 = x5.v(uVar, uVar2);
                            if (d12 != null) {
                                d14 = d12.doubleValue();
                            }
                            y2.r g10 = c3.h.g(d0Var2, (float) (v10 - d14));
                            v3.n0 d15 = j1.q.d(jVar, false);
                            int hashCode3 = Long.hashCode(rVar4.T);
                            k2.o1 m13 = rVar4.m();
                            y2.r c12 = y2.a.c(rVar4, g10);
                            rVar4.f0();
                            if (rVar4.S) {
                                rVar4.l(fVar3);
                            } else {
                                rVar4.p0();
                            }
                            k2.s.D(d15, rVar4, eVar);
                            k2.s.D(m13, rVar4, eVar2);
                            a1.a.q(hashCode3, rVar4, eVar3, rVar4, dVar2);
                            k2.s.D(c12, rVar4, eVar4);
                            w5.J("arrowtriangle.up.fill", pn.b().f1931j, f11, j1.d.x(oVar, f10, -92), null, rVar4, 3462, 16);
                            rVar4.q(true);
                            y2.r q8 = j1.u1.q(oVar, 120);
                            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9651c0, rVar4, 48);
                            int hashCode4 = Long.hashCode(rVar4.T);
                            k2.o1 m14 = rVar4.m();
                            y2.r c13 = y2.a.c(rVar4, q8);
                            rVar4.f0();
                            if (rVar4.S) {
                                rVar4.l(fVar3);
                            } else {
                                rVar4.p0();
                            }
                            k2.s.D(a11, rVar4, eVar);
                            k2.s.D(m14, rVar4, eVar2);
                            a1.a.q(hashCode4, rVar4, eVar3, rVar4, dVar2);
                            k2.s.D(c13, rVar4, eVar4);
                            String T = x5.T(x5.x(uVar, uVar2));
                            m4.z zVar = q8.f2058a;
                            w5.Q(T, q8.j(32, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar4, 0, 252);
                            w5.i(niVar.f1956b, null, q8.e(), 1, null, rVar4, 3072, 18);
                            rVar = rVar4;
                            z12 = true;
                            rVar.q(true);
                            rVar.q(false);
                            rVar.q(z12);
                            return a0Var;
                        }
                    }
                    rVar = rVar4;
                    z12 = true;
                    rVar.c0(79374692);
                    rVar.q(false);
                    rVar.q(z12);
                    return a0Var;
                }
                rVar4.W();
                return a0Var2;
            case 5:
                ((Integer) obj2).getClass();
                e9.i((String) obj5, (r8.a) obj4, (r8.c) obj3, (k2.r) obj, k2.s.G(49));
                return a0Var2;
            case 6:
                ((Integer) obj2).getClass();
                lk.a((String) obj5, (String) obj4, (Integer) obj3, (k2.r) obj, k2.s.G(1));
                return a0Var2;
            case 7:
                ((Integer) obj2).getClass();
                lk.g((String) obj5, (String) obj4, (s2.d) obj3, (k2.r) obj, k2.s.G(385));
                return a0Var2;
            case 8:
                s8.r rVar5 = (s8.r) obj5;
                f1.q2 q2Var = (f1.q2) obj4;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long h6 = q2Var.h(q2Var.d(floatValue - rVar5.P));
                f1.q2 q2Var2 = ((f1.o2) obj3).f3426a;
                rVar5.P += q2Var.d(q2Var.g(q2Var2.c(q2Var2.f3443k, h6, 1)));
                return a0Var2;
            case j1.d.f4947d /* 9 */:
                ((Integer) obj2).getClass();
                i2.h.b((androidx.lifecycle.t) obj5, (r8.c) obj4, (r8.a) obj3, (k2.r) obj, k2.s.G(1));
                return a0Var2;
            case j1.d.f4948f /* 10 */:
                ((Integer) obj2).getClass();
                s1.m0.h((y2.r) obj5, (d2.v1) obj4, (s2.d) obj3, (k2.r) obj, k2.s.G(385));
                return a0Var2;
            default:
                y2.r rVar6 = (y2.r) obj5;
                k2.z0 z0Var3 = (k2.z0) obj4;
                s2.d dVar3 = (s2.d) obj3;
                k2.r rVar7 = (k2.r) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if ((intValue4 & 3) != 2) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (rVar7.T(intValue4 & 1, z13)) {
                    Object Q2 = rVar7.Q();
                    if (Q2 == fVar) {
                        Q2 = new nj(z0Var3, 14);
                        rVar7.m0(Q2);
                    }
                    y2.r m15 = v3.x.m(rVar6, (r8.c) Q2);
                    v3.n0 d16 = j1.q.d(y2.c.P, true);
                    int hashCode5 = Long.hashCode(rVar7.T);
                    k2.o1 m16 = rVar7.m();
                    y2.r c14 = y2.a.c(rVar7, m15);
                    x3.h.O.getClass();
                    x3.f fVar4 = x3.g.f9317b;
                    rVar7.f0();
                    if (rVar7.S) {
                        rVar7.l(fVar4);
                    } else {
                        rVar7.p0();
                    }
                    k2.s.D(d16, rVar7, x3.g.f9320f);
                    k2.s.D(m16, rVar7, x3.g.e);
                    k2.s.u(rVar7, Integer.valueOf(hashCode5), x3.g.f9321g);
                    k2.s.z(rVar7, x3.g.f9322h);
                    k2.s.D(c14, rVar7, x3.g.f9319d);
                    dVar3.e(rVar7, 0);
                    rVar7.q(true);
                } else {
                    rVar7.W();
                }
                return a0Var2;
        }
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.P = i11;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }
}
