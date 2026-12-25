package h2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 implements r8.e {
    public final /* synthetic */ int P = 3;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public e1(b1.s1 s1Var, s2.d dVar, h8 h8Var) {
        this.R = s1Var;
        this.Q = dVar;
        this.S = h8Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        int i10 = this.P;
        y2.o oVar = y2.o.f9663a;
        j1.y yVar = j1.y.f5088a;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj3 = this.S;
        Object obj4 = this.Q;
        Object obj5 = this.R;
        boolean z12 = false;
        int i11 = 1;
        switch (i10) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    s2.d dVar = (s2.d) obj4;
                    r8.e eVar = (r8.e) obj3;
                    s2.d dVar2 = (s2.d) obj5;
                    j1.x a10 = j1.w.a(j1.j.f5016g, y2.c.f9650b0, rVar, 6);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, oVar);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar);
                    } else {
                        rVar.p0();
                    }
                    x3.e eVar2 = x3.g.f9320f;
                    k2.s.D(a10, rVar, eVar2);
                    x3.e eVar3 = x3.g.e;
                    k2.s.D(m10, rVar, eVar3);
                    x3.e eVar4 = x3.g.f9321g;
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                        e2.a.s(hashCode, rVar, hashCode, eVar4);
                    }
                    x3.e eVar5 = x3.g.f9319d;
                    k2.s.D(c10, rVar, eVar5);
                    y2.r a11 = yVar.a(false);
                    y2.j jVar = y2.c.P;
                    v3.n0 d10 = j1.q.d(jVar, false);
                    int hashCode2 = Long.hashCode(rVar.T);
                    k2.o1 m11 = rVar.m();
                    y2.r c11 = y2.a.c(rVar, a11);
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(d10, rVar, eVar2);
                    k2.s.D(m11, rVar, eVar3);
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode2))) {
                        e2.a.s(hashCode2, rVar, hashCode2, eVar4);
                    }
                    k2.s.D(c11, rVar, eVar5);
                    dVar.c(yVar, rVar, 6);
                    rVar.q(true);
                    y2.h hVar = y2.c.f9652d0;
                    yVar.getClass();
                    j1.p0 p0Var = new j1.p0(hVar);
                    oVar.e(p0Var);
                    y2.r y5 = j1.d.y(p0Var, g1.f4143a);
                    v3.n0 d11 = j1.q.d(jVar, false);
                    int hashCode3 = Long.hashCode(rVar.T);
                    k2.o1 m12 = rVar.m();
                    y2.r c12 = y2.a.c(rVar, y5);
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(d11, rVar, eVar2);
                    k2.s.D(m12, rVar, eVar3);
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode3))) {
                        e2.a.s(hashCode3, rVar, hashCode3, eVar4);
                    }
                    k2.s.D(c12, rVar, eVar5);
                    i2.h.c(l0.c(j2.h.f5308a, rVar), l8.a(j2.h.f5309b, rVar), s2.i.c(-1103927529, new g(eVar, dVar2, 3), rVar), rVar, 384);
                    rVar.q(true);
                    rVar.q(true);
                    return a0Var;
                }
                rVar.W();
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                r2 r2Var = (r2) obj4;
                if ((intValue2 & 3) != 2) {
                    z12 = true;
                }
                if (rVar2.T(intValue2 & 1, z12)) {
                    c1.f4101a.a(r2Var.b(), r2Var.a(), (h1) obj5, j1.d.y(oVar, q2.f4328f), ((a1) obj3).f4047c, rVar2, 199680);
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Number) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar3.T(intValue3 & 1, z10)) {
                    y2.r B = j1.d.B((y2.r) obj5, 0.0f, o3.f4312d, 1);
                    j1.x0 x0Var = j1.x0.P;
                    y2.r r4 = d1.n.r(j1.d.J(B), (d1.t1) obj3, true);
                    s2.d dVar3 = (s2.d) obj4;
                    j1.x a12 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar3, 0);
                    int hashCode4 = Long.hashCode(rVar3.T);
                    k2.o1 m13 = rVar3.m();
                    y2.r c13 = y2.a.c(rVar3, r4);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar3.f0();
                    if (rVar3.S) {
                        rVar3.l(fVar2);
                    } else {
                        rVar3.p0();
                    }
                    k2.s.D(a12, rVar3, x3.g.f9320f);
                    k2.s.D(m13, rVar3, x3.g.e);
                    x3.e eVar6 = x3.g.f9321g;
                    if (rVar3.S || !s8.j.b(rVar3.Q(), Integer.valueOf(hashCode4))) {
                        e2.a.s(hashCode4, rVar3, hashCode4, eVar6);
                    }
                    k2.s.D(c13, rVar3, x3.g.f9319d);
                    dVar3.c(yVar, rVar3, 6);
                    rVar3.q(true);
                } else {
                    rVar3.W();
                }
                return a0Var;
            default:
                k2.r rVar4 = (k2.r) obj;
                int intValue4 = ((Number) obj2).intValue();
                if ((intValue4 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar4.T(intValue4 & 1, z11)) {
                    y2.m mVar = new y2.m(new q4(i11, (b1.s1) obj5));
                    s2.d dVar4 = (s2.d) obj4;
                    h8 h8Var = (h8) obj3;
                    v3.n0 d12 = j1.q.d(y2.c.P, false);
                    int hashCode5 = Long.hashCode(rVar4.T);
                    k2.o1 m14 = rVar4.m();
                    y2.r c14 = y2.a.c(rVar4, mVar);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar4.f0();
                    if (rVar4.S) {
                        rVar4.l(fVar3);
                    } else {
                        rVar4.p0();
                    }
                    k2.s.D(d12, rVar4, x3.g.f9320f);
                    k2.s.D(m14, rVar4, x3.g.e);
                    x3.e eVar7 = x3.g.f9321g;
                    if (rVar4.S || !s8.j.b(rVar4.Q(), Integer.valueOf(hashCode5))) {
                        e2.a.s(hashCode5, rVar4, hashCode5, eVar7);
                    }
                    k2.s.D(c14, rVar4, x3.g.f9319d);
                    dVar4.c(h8Var, rVar4, 6);
                    rVar4.q(true);
                } else {
                    rVar4.W();
                }
                return a0Var;
        }
    }

    public e1(r2 r2Var, h1 h1Var, a1 a1Var) {
        this.Q = r2Var;
        this.R = h1Var;
        this.S = a1Var;
    }

    public e1(s2.d dVar, r8.e eVar, s2.d dVar2) {
        this.Q = dVar;
        this.S = eVar;
        this.R = dVar2;
    }

    public e1(y2.r rVar, d1.t1 t1Var, s2.d dVar) {
        this.R = rVar;
        this.S = t1Var;
        this.Q = dVar;
    }
}
