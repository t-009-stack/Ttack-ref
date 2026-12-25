package i2;

import b1.o1;
import h2.k1;
import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 implements r8.f {
    public final /* synthetic */ u2 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ i4.p0 R;
    public final /* synthetic */ r8.e S;

    public z0(o1 o1Var, long j7, i4.p0 p0Var, r8.e eVar) {
        this.P = o1Var;
        this.Q = j7;
        this.R = p0Var;
        this.S = eVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        y2.r rVar = (y2.r) obj;
        k2.r rVar2 = (k2.r) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            if (rVar2.g(rVar)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            intValue |= i10;
        }
        if ((intValue & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(intValue & 1, z3)) {
            u2 u2Var = this.P;
            boolean g5 = rVar2.g(u2Var);
            Object Q = rVar2.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new k1(4, u2Var);
                rVar2.m0(Q);
            }
            y2.r n9 = f3.y.n(rVar, (r8.c) Q);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, n9);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(d10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar);
            }
            k2.s.D(c10, rVar2, x3.g.f9319d);
            d1.b(this.Q, this.R, this.S, rVar2, 0);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        return c8.a0.f1343a;
    }
}
