package h2;

import java.time.Instant;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g2 implements r8.g {
    public final /* synthetic */ i2.w P;
    public final /* synthetic */ i2.z Q;
    public final /* synthetic */ r8.c R;
    public final /* synthetic */ i2.v S;
    public final /* synthetic */ Long T;
    public final /* synthetic */ h1 U;
    public final /* synthetic */ j5 V;
    public final /* synthetic */ a1 W;

    public g2(i2.w wVar, i2.z zVar, r8.c cVar, i2.v vVar, Long l10, h1 h1Var, j5 j5Var, a1 a1Var) {
        this.P = wVar;
        this.Q = zVar;
        this.R = cVar;
        this.S = vVar;
        this.T = l10;
        this.U = h1Var;
        this.V = j5Var;
        this.W = a1Var;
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
            i2.w wVar = this.P;
            i2.y yVar = (i2.y) wVar;
            yVar.getClass();
            i2.z zVar = this.Q;
            if (intValue > 0) {
                zVar = yVar.e(Instant.ofEpochMilli(zVar.e).atZone(i2.y.e).toLocalDate().plusMonths(intValue));
            }
            y2.r a10 = l1.d.a(dVar);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, a10);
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
            q2.i(zVar, this.R, this.S.S, this.T, this.U, this.V, this.W, wVar.f4627a, rVar, 221184);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
