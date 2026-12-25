package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d2 implements r8.e {
    public final /* synthetic */ String P;
    public final /* synthetic */ a1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;

    public d2(String str, a1 a1Var, boolean z3, boolean z10, boolean z11) {
        this.P = str;
        this.Q = a1Var;
        this.R = z3;
        this.S = z10;
        this.T = z11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            float f10 = j2.g.f5288g;
            float f11 = j2.g.e;
            y2.o oVar = y2.o.f9663a;
            y2.r j7 = j1.u1.j(oVar, f10, f11);
            v3.n0 d10 = j1.q.d(y2.c.T, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, j7);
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
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new z(1);
                rVar.m0(Q);
            }
            y2.r a10 = f4.p.a(oVar, (r8.c) Q);
            a1 a1Var = this.Q;
            long j9 = a1Var.f4058o;
            boolean z10 = this.S;
            boolean z11 = this.T;
            if (z10 && z11) {
                j9 = a1Var.f4059p;
            } else if (z10 && !z11) {
                j9 = a1Var.f4060q;
            } else if (this.R && z11) {
                j9 = a1Var.f4063t;
            } else if (z11) {
                j9 = a1Var.f4057n;
            }
            long j10 = j9;
            rVar.c0(-969417610);
            k2.u2 a11 = a1.m1.a(j10, g5.i(j2.m.R, rVar), null, rVar, 0, 12);
            rVar.q(false);
            c7.b(this.P, a10, ((f3.s) a11.getValue()).f3588a, 0L, 0L, new t4.k(3), 0L, 0, false, 0, 0, null, rVar, 0, 0, 261112);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
