package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w7 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ a8 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ long S;

    public w7(int i10, a8 a8Var, int i11, long j7) {
        this.P = i10;
        this.Q = a8Var;
        this.R = i11;
        this.S = j7;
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
            boolean c10 = this.Q.c();
            int i10 = this.P;
            int i11 = this.R;
            String t3 = y7.t(i10, i11, rVar, c10);
            v3.n0 d10 = j1.q.d(y2.c.T, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c11 = y2.a.c(rVar, oVar);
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
            k2.s.D(c11, rVar, x3.g.f9319d);
            boolean g5 = rVar.g(t3);
            Object Q = rVar.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new com.oxprobabillity.hardtack.x2(t3, 19);
                rVar.m0(Q);
            }
            c7.b(d0.a(i11, null, 14), f4.p.b(oVar, false, (r8.c) Q), this.S, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar, 0, 0, 262136);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
