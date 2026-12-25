package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e4 implements r8.e {
    public final /* synthetic */ long P;
    public final /* synthetic */ r8.a Q;
    public final /* synthetic */ s5 R;
    public final /* synthetic */ j4 S;
    public final /* synthetic */ b1.d T;
    public final /* synthetic */ d9.x U;
    public final /* synthetic */ r8.c V;
    public final /* synthetic */ y2.r W;
    public final /* synthetic */ float X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ f3.o0 Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ long f4120a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ long f4121b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ float f4122c0;

    /* renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ r8.e f4123d0;

    /* renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ r8.e f4124e0;

    /* renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ s2.d f4125f0;

    public e4(long j7, r8.a aVar, s5 s5Var, j4 j4Var, b1.d dVar, d9.x xVar, r8.c cVar, y2.r rVar, float f10, boolean z3, f3.o0 o0Var, long j9, long j10, float f11, r8.e eVar, r8.e eVar2, s2.d dVar2) {
        this.P = j7;
        this.Q = aVar;
        this.R = s5Var;
        this.S = j4Var;
        this.T = dVar;
        this.U = xVar;
        this.V = cVar;
        this.W = rVar;
        this.X = f10;
        this.Y = z3;
        this.Z = o0Var;
        this.f4120a0 = j9;
        this.f4121b0 = j10;
        this.f4122c0 = f11;
        this.f4123d0 = eVar;
        this.f4124e0 = eVar2;
        this.f4125f0 = dVar2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        boolean z10 = false;
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            y2.r s10 = j1.d.s(j1.u1.f5064c);
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new z(7);
                rVar.m0(Q);
            }
            y2.r b10 = f4.p.b(s10, false, (r8.c) Q);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, b10);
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
            s5 s5Var = this.R;
            if (((t5) s5Var.f4360d.f4611h.getValue()) != t5.P) {
                z10 = true;
            }
            boolean z11 = this.S.f4197c;
            long j7 = this.P;
            r8.a aVar = this.Q;
            i4.c(j7, aVar, z10, z11, rVar, 0);
            i4.b(this.T, this.U, aVar, this.V, this.W, s5Var, this.X, this.Y, this.Z, this.f4120a0, this.f4121b0, this.f4122c0, this.f4123d0, this.f4124e0, this.f4125f0, rVar, 70);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
