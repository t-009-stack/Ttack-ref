package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ mh Q;

    public /* synthetic */ l(mh mhVar, int i10) {
        this.P = i10;
        this.Q = mhVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        mh mhVar = this.Q;
        int i11 = 2;
        boolean z11 = false;
        switch (i10) {
            case 0:
                boolean z12 = false;
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z12 = true;
                }
                int i12 = 1;
                if (rVar.T(intValue & 1, z12)) {
                    w5.G(s2.i.c(2092761598, new l(mhVar, i12), rVar), rVar, 6);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue2 & 1, z3)) {
                    k2.s.a(h2.s0.f4347a.a(new f3.s(mhVar.e)), s2.i.c(2106418878, new l(mhVar, i11), rVar2), rVar2, 56);
                } else {
                    rVar2.W();
                }
                return a0Var;
            default:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar3.T(intValue3 & 1, z10)) {
                    y2.r f10 = d1.n.f(j1.u1.f5064c, mhVar.f1923a, f3.y.f3602b);
                    Object Q = rVar3.Q();
                    k2.f fVar = k2.m.f5607a;
                    Object obj3 = Q;
                    if (Q == fVar) {
                        b9.f fVar2 = new b9.f(8);
                        rVar3.m0(fVar2);
                        obj3 = fVar2;
                    }
                    y2.r b10 = f4.p.b(f10, false, (r8.c) obj3);
                    v3.n0 d10 = j1.q.d(y2.c.P, false);
                    int hashCode = Long.hashCode(rVar3.T);
                    k2.o1 m10 = rVar3.m();
                    y2.r c10 = y2.a.c(rVar3, b10);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar3.f0();
                    if (rVar3.S) {
                        rVar3.l(fVar3);
                    } else {
                        rVar3.p0();
                    }
                    k2.s.D(d10, rVar3, x3.g.f9320f);
                    k2.s.D(m10, rVar3, x3.g.e);
                    k2.s.u(rVar3, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar3, x3.g.f9322h);
                    k2.s.D(c10, rVar3, x3.g.f9319d);
                    uk.f2252a.getClass();
                    if (!((Boolean) uk.f2254c.u(uk.f2253b[0])).booleanValue()) {
                        rVar3.c0(-928772044);
                        e9.o0(0, rVar3);
                    } else {
                        rVar3.c0(-928771350);
                        p.e(0, rVar3);
                    }
                    rVar3.q(false);
                    rVar3.c0(-928769979);
                    w2.p pVar = j7.f1810a;
                    pVar.getClass();
                    ListIterator listIterator = w2.q.f(pVar).f9190c.listIterator(0);
                    while (listIterator.hasNext()) {
                        i7 i7Var = (i7) listIterator.next();
                        rVar3.a0(-928768987, i7Var);
                        Object Q2 = rVar3.Q();
                        Object obj4 = Q2;
                        if (Q2 == fVar) {
                            k2.j1 x10 = k2.s.x(Boolean.FALSE);
                            rVar3.m0(x10);
                            obj4 = x10;
                        }
                        k2.z0 z0Var = (k2.z0) obj4;
                        Boolean bool = (Boolean) i7Var.f1773b.getValue();
                        bool.booleanValue();
                        boolean g5 = rVar3.g(i7Var);
                        Object Q3 = rVar3.Q();
                        int i13 = 3;
                        h8.c cVar = null;
                        Object obj5 = Q3;
                        if (g5 || Q3 == fVar) {
                            b2.c cVar2 = new b2.c(i7Var, z0Var, cVar, i13);
                            rVar3.m0(cVar2);
                            obj5 = cVar2;
                        }
                        k2.s.h(bool, rVar3, (r8.e) obj5);
                        boolean booleanValue = ((Boolean) z0Var.getValue()).booleanValue();
                        b1.y1 p5 = b1.e.p(260, 6, null);
                        Object Q4 = rVar3.Q();
                        Object obj6 = Q4;
                        if (Q4 == fVar) {
                            b9.f fVar4 = new b9.f(9);
                            rVar3.m0(fVar4);
                            obj6 = fVar4;
                        }
                        b1.z1 z1Var = a1.z0.f102a;
                        a1.e1 a10 = new a1.e1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0((r8.c) obj6, 3), p5), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.a(b1.e.p(200, 6, null), 2));
                        b1.y1 p8 = b1.e.p(240, 6, null);
                        Object Q5 = rVar3.Q();
                        if (Q5 == fVar) {
                            Q5 = new b9.f(4);
                            rVar3.m0(Q5);
                        }
                        a1.j0.b(booleanValue, null, a10, new a1.f1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0((r8.c) Q5, 5), p8), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.b(b1.e.p(200, 6, null), 2)), null, s2.i.c(1247574145, new e(0, i7Var, mhVar), rVar3), rVar3, 200064, 18);
                        rVar3.q(false);
                        fVar = fVar;
                        z11 = false;
                    }
                    boolean z13 = z11;
                    k2.f fVar5 = fVar;
                    rVar3.q(z13);
                    e9.C0(z13 ? 1 : 0, rVar3);
                    String str = (String) rk.e.getValue();
                    Object Q6 = rVar3.Q();
                    Object obj7 = Q6;
                    if (Q6 == fVar5) {
                        b1.v1 v1Var = new b1.v1(7);
                        rVar3.m0(v1Var);
                        obj7 = v1Var;
                    }
                    w5.L("Hardtack", str, (r8.a) obj7, rVar3, 390);
                    rVar3.q(true);
                } else {
                    rVar3.W();
                }
                return a0Var;
        }
    }
}
