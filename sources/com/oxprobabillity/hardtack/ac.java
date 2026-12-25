package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ac implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ ac(long j7, int i10, String str) {
        this.R = str;
        this.Q = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                e9.Q0((String) this.R, this.Q, (k2.r) obj, k2.s.G(1));
                return c8.a0.f1343a;
            default:
                y2.r rVar = (y2.r) this.R;
                k2.r rVar2 = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue & 1, z3)) {
                    long j7 = this.Q;
                    if (j7 != 9205357640488583168L) {
                        rVar2.c0(-1244013944);
                        y2.r k10 = j1.u1.k(rVar, u4.h.b(j7), u4.h.a(j7), 0.0f, 0.0f, 12);
                        v3.n0 d10 = j1.q.d(y2.c.Q, false);
                        int hashCode = Long.hashCode(rVar2.T);
                        k2.o1 m10 = rVar2.m();
                        y2.r c10 = y2.a.c(rVar2, k10);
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
                        k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                        k2.s.z(rVar2, x3.g.f9322h);
                        k2.s.D(c10, rVar2, x3.g.f9319d);
                        s1.a.b(null, rVar2, 0, 1);
                        rVar2.q(true);
                        rVar2.q(false);
                    } else {
                        rVar2.c0(-1243644858);
                        s1.a.b(rVar, rVar2, 0, 0);
                        rVar2.q(false);
                    }
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ ac(long j7, y2.r rVar) {
        this.Q = j7;
        this.R = rVar;
    }
}
