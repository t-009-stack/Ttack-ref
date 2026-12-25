package h2;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.nj;
import com.oxprobabillity.hardtack.yn;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ b0(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int e;
        boolean z15;
        boolean z16;
        boolean z17;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    y2.r y5 = j1.d.y(j1.u1.a(y2.o.f9663a, v.f4398b, v.f4399c), (j1.j1) this.Q);
                    j1.f fVar = j1.j.e;
                    y2.i iVar = y2.c.Z;
                    s2.d dVar = (s2.d) this.R;
                    j1.p1 a10 = j1.n1.a(fVar, iVar, rVar, 54);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, y5);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar2);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(a10, rVar, x3.g.f9320f);
                    k2.s.D(m10, rVar, x3.g.e);
                    x3.e eVar = x3.g.f9321g;
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                        e2.a.s(hashCode, rVar, hashCode, eVar);
                    }
                    k2.s.D(c10, rVar, x3.g.f9319d);
                    dVar.c(j1.r1.f5049a, rVar, 6);
                    rVar.q(true);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                String str = (String) this.R;
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    String str2 = (String) this.Q;
                    boolean g5 = rVar2.g(str2) | rVar2.g(str);
                    String str3 = (String) this.Q;
                    Object Q = rVar2.Q();
                    if (g5 || Q == k2.m.f5607a) {
                        Q = new yn(str3, str, 1);
                        rVar2.m0(Q);
                    }
                    c7.b(str2, f4.p.b(y2.o.f9663a, false, (r8.c) Q), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar2, 0, 0, 262140);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Number) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar3.T(intValue3 & 1, z11)) {
                    d3.b((k3.e) this.Q, (String) this.R, null, 0L, rVar3, 0, 12);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                String str4 = (String) this.Q;
                k2.r rVar4 = (k2.r) obj;
                int intValue4 = ((Number) obj2).intValue();
                if ((intValue4 & 3) != 2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar4.T(intValue4 & 1, z12)) {
                    boolean g10 = rVar4.g(str4);
                    Object Q2 = rVar4.Q();
                    if (g10 || Q2 == k2.m.f5607a) {
                        Q2 = new com.oxprobabillity.hardtack.x2(str4, 12);
                        rVar4.m0(Q2);
                    }
                    c7.b(str4, f4.p.b(y2.o.f9663a, false, (r8.c) Q2), ((a1) this.R).f4049f, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar4, 0, 0, 262136);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                k2.r rVar5 = (k2.r) obj;
                int intValue5 = ((Number) obj2).intValue();
                if ((intValue5 & 3) != 2) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (rVar5.T(intValue5 & 1, z13)) {
                    c7.a(((k8) this.Q).f4256j, (s2.d) this.R, rVar5, 0);
                } else {
                    rVar5.W();
                }
                return c8.a0.f1343a;
            case 5:
                k2.r rVar6 = (k2.r) obj;
                int intValue6 = ((Number) obj2).intValue();
                if ((intValue6 & 3) != 2) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (rVar6.T(intValue6 & 1, z14)) {
                    a8 a8Var = (a8) this.Q;
                    g7 g7Var = (g7) this.R;
                    j1.p1 a11 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar6, 0);
                    int hashCode2 = Long.hashCode(rVar6.T);
                    k2.o1 m11 = rVar6.m();
                    y2.o oVar = y2.o.f9663a;
                    y2.r c11 = y2.a.c(rVar6, oVar);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar6.f0();
                    if (rVar6.S) {
                        rVar6.l(fVar3);
                    } else {
                        rVar6.p0();
                    }
                    k2.s.D(a11, rVar6, x3.g.f9320f);
                    k2.s.D(m11, rVar6, x3.g.e);
                    x3.e eVar2 = x3.g.f9321g;
                    if (rVar6.S || !s8.j.b(rVar6.Q(), Integer.valueOf(hashCode2))) {
                        e2.a.s(hashCode2, rVar6, hashCode2, eVar2);
                    }
                    k2.s.D(c11, rVar6, x3.g.f9319d);
                    float f10 = j2.a0.f5118w;
                    float f11 = j2.a0.f5116u;
                    y2.r n9 = j1.u1.n(oVar, f10, f11);
                    if (a8Var.c()) {
                        e = a8Var.e() % 24;
                    } else if (a8Var.e() % 12 == 0) {
                        e = 12;
                    } else if (y7.r(a8Var)) {
                        e = a8Var.e() - 12;
                    } else {
                        e = a8Var.e();
                    }
                    y7.k(n9, e, a8Var, 0, g7Var, rVar6, 3078);
                    y7.e(j1.u1.n(oVar, y7.e, j2.a0.f5114s), rVar6, 6);
                    y7.k(j1.u1.n(oVar, f10, f11), a8Var.f(), a8Var, 1, g7Var, rVar6, 3078);
                    rVar6.q(true);
                } else {
                    rVar6.W();
                }
                return c8.a0.f1343a;
            case 6:
                k2.r rVar7 = (k2.r) obj;
                int intValue7 = ((Number) obj2).intValue();
                if ((intValue7 & 3) != 2) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (rVar7.T(intValue7 & 1, z15)) {
                    k2.z0 z0Var = (k2.z0) this.Q;
                    Object Q3 = rVar7.Q();
                    if (Q3 == k2.m.f5607a) {
                        Q3 = new nj(z0Var, 10);
                        rVar7.m0(Q3);
                    }
                    y2.r m12 = v3.x.m(y2.o.f9663a, (r8.c) Q3);
                    s2.d dVar2 = (s2.d) this.R;
                    v3.n0 d10 = j1.q.d(y2.c.P, false);
                    int hashCode3 = Long.hashCode(rVar7.T);
                    k2.o1 m13 = rVar7.m();
                    y2.r c12 = y2.a.c(rVar7, m12);
                    x3.h.O.getClass();
                    x3.f fVar4 = x3.g.f9317b;
                    rVar7.f0();
                    if (rVar7.S) {
                        rVar7.l(fVar4);
                    } else {
                        rVar7.p0();
                    }
                    k2.s.D(d10, rVar7, x3.g.f9320f);
                    k2.s.D(m13, rVar7, x3.g.e);
                    x3.e eVar3 = x3.g.f9321g;
                    if (rVar7.S || !s8.j.b(rVar7.Q(), Integer.valueOf(hashCode3))) {
                        e2.a.s(hashCode3, rVar7, hashCode3, eVar3);
                    }
                    k2.s.D(c12, rVar7, x3.g.f9319d);
                    dVar2.e(rVar7, 0);
                    rVar7.q(true);
                } else {
                    rVar7.W();
                }
                return c8.a0.f1343a;
            case 7:
                k2.r rVar8 = (k2.r) obj;
                int intValue8 = ((Number) obj2).intValue();
                String str5 = (String) this.Q;
                if ((intValue8 & 3) != 2) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (rVar8.T(intValue8 & 1, z16)) {
                    boolean g11 = rVar8.g(str5);
                    Object Q4 = rVar8.Q();
                    if (g11 || Q4 == k2.m.f5607a) {
                        Q4 = new com.oxprobabillity.hardtack.x2(str5, 20);
                        rVar8.m0(Q4);
                    }
                    y2.r b10 = f4.p.b(y2.o.f9663a, false, (r8.c) Q4);
                    s2.d dVar3 = (s2.d) this.R;
                    v3.n0 d11 = j1.q.d(y2.c.P, false);
                    int hashCode4 = Long.hashCode(rVar8.T);
                    k2.o1 m14 = rVar8.m();
                    y2.r c13 = y2.a.c(rVar8, b10);
                    x3.h.O.getClass();
                    x3.f fVar5 = x3.g.f9317b;
                    rVar8.f0();
                    if (rVar8.S) {
                        rVar8.l(fVar5);
                    } else {
                        rVar8.p0();
                    }
                    k2.s.D(d11, rVar8, x3.g.f9320f);
                    k2.s.D(m14, rVar8, x3.g.e);
                    x3.e eVar4 = x3.g.f9321g;
                    if (rVar8.S || !s8.j.b(rVar8.Q(), Integer.valueOf(hashCode4))) {
                        e2.a.s(hashCode4, rVar8, hashCode4, eVar4);
                    }
                    k2.s.D(c13, rVar8, x3.g.f9319d);
                    dVar3.e(rVar8, 0);
                    rVar8.q(true);
                } else {
                    rVar8.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar9 = (k2.r) obj;
                int intValue9 = ((Number) obj2).intValue();
                if ((intValue9 & 3) != 2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (rVar9.T(intValue9 & 1, z17)) {
                    ((r8.f) this.Q).c((i2.a1) this.R, rVar9, 6);
                } else {
                    rVar9.W();
                }
                return c8.a0.f1343a;
        }
    }
}
