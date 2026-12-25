package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c2 implements r8.f {
    public final /* synthetic */ long P;
    public final /* synthetic */ k2.z0 Q;
    public final /* synthetic */ d9.x R;
    public final /* synthetic */ l1.w S;
    public final /* synthetic */ x8.d T;
    public final /* synthetic */ i2.z U;
    public final /* synthetic */ j5 V;
    public final /* synthetic */ i2.w W;
    public final /* synthetic */ a1 X;

    public c2(long j7, k2.z0 z0Var, d9.x xVar, l1.w wVar, x8.d dVar, i2.z zVar, j5 j5Var, i2.w wVar2, a1 a1Var) {
        this.P = j7;
        this.Q = z0Var;
        this.R = xVar;
        this.S = wVar;
        this.T = dVar;
        this.U = zVar;
        this.V = j5Var;
        this.W = wVar2;
        this.X = a1Var;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        x8.d dVar;
        k2.r rVar = (k2.r) obj2;
        ((Number) obj3).intValue();
        String l10 = i2.h.l(2131624007, rVar);
        boolean g5 = rVar.g(l10);
        Object Q = rVar.Q();
        k2.f fVar = k2.m.f5607a;
        if (g5 || Q == fVar) {
            Q = new com.oxprobabillity.hardtack.x2(l10, 11);
            rVar.m0(Q);
        }
        y2.o oVar = y2.o.f9663a;
        y2.r b10 = f4.p.b(oVar, false, (r8.c) Q);
        j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
        int hashCode = Long.hashCode(rVar.T);
        k2.o1 m10 = rVar.m();
        y2.r c10 = y2.a.c(rVar, b10);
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
        y2.r B = j1.d.B(j1.u1.i(oVar, (q2.f4324a * 7) - y2.f4457a), q2.f4326c, 0.0f, 2);
        k2.z0 z0Var = this.Q;
        boolean g10 = rVar.g(z0Var);
        d9.x xVar = this.R;
        boolean i10 = g10 | rVar.i(xVar);
        l1.w wVar = this.S;
        boolean g11 = i10 | rVar.g(wVar);
        x8.d dVar2 = this.T;
        boolean i11 = g11 | rVar.i(dVar2);
        i2.z zVar = this.U;
        boolean g12 = i11 | rVar.g(zVar);
        Object Q2 = rVar.Q();
        if (!g12 && Q2 != fVar) {
            dVar = dVar2;
        } else {
            b2.a aVar = new b2.a(xVar, z0Var, wVar, dVar2, zVar, 6);
            dVar = dVar2;
            rVar.m0(aVar);
            Q2 = aVar;
        }
        long j7 = this.P;
        j5 j5Var = this.V;
        i2.w wVar2 = this.W;
        a1 a1Var = this.X;
        q2.n(B, j7, (r8.c) Q2, j5Var, wVar2, dVar, a1Var, rVar, 6);
        g5.c(null, 0.0f, a1Var.f4067x, rVar, 0);
        rVar.q(true);
        return c8.a0.f1343a;
    }
}
