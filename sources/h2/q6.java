package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q6 implements r8.e {
    public final /* synthetic */ y2.r P;
    public final /* synthetic */ f3.o0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ d1.u T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ h1.k V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ r8.a X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ s2.d Z;

    public q6(y2.r rVar, f3.o0 o0Var, long j7, float f10, d1.u uVar, boolean z3, h1.k kVar, boolean z10, r8.a aVar, float f11, s2.d dVar) {
        this.P = rVar;
        this.Q = o0Var;
        this.R = j7;
        this.S = f10;
        this.T = uVar;
        this.U = z3;
        this.V = kVar;
        this.W = z10;
        this.X = aVar;
        this.Y = f11;
        this.Z = dVar;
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
            v3.k kVar = g3.f4146a;
            y2.r g5 = i2.h.g(q1.c.a(r6.c(this.P.e(p3.f4319a), this.Q, r6.d(this.R, this.S, rVar), this.T, ((u4.c) rVar.k(y3.e1.f9699h)).z(this.Y)), this.U, this.V, h5.a(0.0f, 7, false), this.W, this.X));
            v3.n0 d10 = j1.q.d(y2.c.P, true);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, g5);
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
            this.Z.e(rVar, 0);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
