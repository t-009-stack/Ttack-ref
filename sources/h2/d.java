package h2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.e Q;

    public /* synthetic */ d(int i10, r8.e eVar) {
        this.P = i10;
        this.Q = eVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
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
                    y2.r e = j1.d.y(y2.o.f9663a, i.f4173f).e(new j1.p0(y2.c.f9650b0));
                    v3.n0 d10 = j1.q.d(y2.c.P, false);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, e);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(d10, rVar, x3.g.f9320f);
                    k2.s.D(m10, rVar, x3.g.e);
                    x3.e eVar = x3.g.f9321g;
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                        e2.a.s(hashCode, rVar, hashCode, eVar);
                    }
                    k2.s.D(c10, rVar, x3.g.f9319d);
                    this.Q.e(rVar, 0);
                    rVar.q(true);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    y2.r e10 = j1.d.y(new j1.b1(1.0f, false), i.f4174g).e(new j1.p0(y2.c.f9650b0));
                    v3.n0 d11 = j1.q.d(y2.c.P, false);
                    int hashCode2 = Long.hashCode(rVar2.T);
                    k2.o1 m11 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, e10);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d11, rVar2, x3.g.f9320f);
                    k2.s.D(m11, rVar2, x3.g.e);
                    x3.e eVar2 = x3.g.f9321g;
                    if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode2))) {
                        e2.a.s(hashCode2, rVar2, hashCode2, eVar2);
                    }
                    k2.s.D(c11, rVar2, x3.g.f9319d);
                    this.Q.e(rVar2, 0);
                    rVar2.q(true);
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
                    y2.r a10 = j1.q1.a();
                    v3.n0 d12 = j1.q.d(y2.c.P, false);
                    int hashCode3 = Long.hashCode(rVar3.T);
                    k2.o1 m12 = rVar3.m();
                    y2.r c12 = y2.a.c(rVar3, a10);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar3.f0();
                    if (rVar3.S) {
                        rVar3.l(fVar3);
                    } else {
                        rVar3.p0();
                    }
                    k2.s.D(d12, rVar3, x3.g.f9320f);
                    k2.s.D(m12, rVar3, x3.g.e);
                    x3.e eVar3 = x3.g.f9321g;
                    if (rVar3.S || !s8.j.b(rVar3.Q(), Integer.valueOf(hashCode3))) {
                        e2.a.s(hashCode3, rVar3, hashCode3, eVar3);
                    }
                    k2.s.D(c12, rVar3, x3.g.f9319d);
                    this.Q.e(rVar3, 0);
                    rVar3.q(true);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                k2.r rVar4 = (k2.r) obj;
                int intValue4 = ((Number) obj2).intValue();
                if ((intValue4 & 3) != 2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar4.T(intValue4 & 1, z12)) {
                    v3.n0 d13 = j1.q.d(y2.c.V, false);
                    int hashCode4 = Long.hashCode(rVar4.T);
                    k2.o1 m13 = rVar4.m();
                    y2.r c13 = y2.a.c(rVar4, y2.o.f9663a);
                    x3.h.O.getClass();
                    x3.f fVar4 = x3.g.f9317b;
                    rVar4.f0();
                    if (rVar4.S) {
                        rVar4.l(fVar4);
                    } else {
                        rVar4.p0();
                    }
                    k2.s.D(d13, rVar4, x3.g.f9320f);
                    k2.s.D(m13, rVar4, x3.g.e);
                    x3.e eVar4 = x3.g.f9321g;
                    if (rVar4.S || !s8.j.b(rVar4.Q(), Integer.valueOf(hashCode4))) {
                        e2.a.s(hashCode4, rVar4, hashCode4, eVar4);
                    }
                    k2.s.D(c13, rVar4, x3.g.f9319d);
                    this.Q.e(rVar4, 0);
                    rVar4.q(true);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar5 = (k2.r) obj;
                int intValue5 = ((Number) obj2).intValue();
                if ((intValue5 & 3) != 2) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (rVar5.T(intValue5 & 1, z13)) {
                    y2.r b10 = j1.u1.b(j2.k.f5327i, 0.0f, 2);
                    v3.n0 d14 = j1.q.d(y2.c.P, false);
                    int hashCode5 = Long.hashCode(rVar5.T);
                    k2.o1 m14 = rVar5.m();
                    y2.r c14 = y2.a.c(rVar5, b10);
                    x3.h.O.getClass();
                    x3.f fVar5 = x3.g.f9317b;
                    rVar5.f0();
                    if (rVar5.S) {
                        rVar5.l(fVar5);
                    } else {
                        rVar5.p0();
                    }
                    k2.s.D(d14, rVar5, x3.g.f9320f);
                    k2.s.D(m14, rVar5, x3.g.e);
                    x3.e eVar5 = x3.g.f9321g;
                    if (rVar5.S || !s8.j.b(rVar5.Q(), Integer.valueOf(hashCode5))) {
                        e2.a.s(hashCode5, rVar5, hashCode5, eVar5);
                    }
                    k2.s.D(c14, rVar5, x3.g.f9319d);
                    this.Q.e(rVar5, 0);
                    rVar5.q(true);
                } else {
                    rVar5.W();
                }
                return c8.a0.f1343a;
        }
    }
}
