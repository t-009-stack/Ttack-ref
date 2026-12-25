package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h2 implements r8.e {
    public final /* synthetic */ l1.w P;
    public final /* synthetic */ x8.d Q;
    public final /* synthetic */ i2.w R;
    public final /* synthetic */ i2.z S;
    public final /* synthetic */ r8.c T;
    public final /* synthetic */ i2.v U;
    public final /* synthetic */ Long V;
    public final /* synthetic */ h1 W;
    public final /* synthetic */ j5 X;
    public final /* synthetic */ a1 Y;

    public h2(l1.w wVar, x8.d dVar, i2.w wVar2, i2.z zVar, r8.c cVar, i2.v vVar, Long l10, h1 h1Var, j5 j5Var, a1 a1Var) {
        this.P = wVar;
        this.Q = dVar;
        this.R = wVar2;
        this.S = zVar;
        this.T = cVar;
        this.U = vVar;
        this.V = l10;
        this.W = h1Var;
        this.X = j5Var;
        this.Y = a1Var;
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
            Object Q = rVar.Q();
            Object obj3 = k2.m.f5607a;
            if (Q == obj3) {
                Q = new z(5);
                rVar.m0(Q);
            }
            y2.r b10 = f4.p.b(y2.o.f9663a, false, (r8.c) Q);
            c1 c1Var = c1.f4101a;
            b1.w wVar = new b1.w(new a1.i1());
            b1.y0 i10 = g5.i(j2.m.R, rVar);
            boolean g5 = rVar.g(wVar);
            l1.w wVar2 = this.P;
            boolean g10 = g5 | rVar.g(wVar2);
            Object Q2 = rVar.Q();
            if (g10 || Q2 == obj3) {
                a1.p1 p1Var = new a1.p1(28, new b2.s(16, wVar2, g1.l.f3784b));
                float f10 = g1.j.f3783a;
                Q2 = new g1.f(p1Var, wVar, i10);
                rVar.m0(Q2);
            }
            g1.f fVar = (g1.f) Q2;
            boolean i11 = rVar.i(this.Q) | rVar.i(this.R) | rVar.g(this.S) | rVar.g(this.T);
            Object obj4 = this.U;
            boolean g11 = i11 | rVar.g(obj4) | rVar.g(this.V) | rVar.i(this.W) | rVar.g(this.X);
            Object obj5 = this.Y;
            boolean g12 = g11 | rVar.g(obj5);
            Object Q3 = rVar.Q();
            if (g12 || Q3 == obj3) {
                Object f2Var = new f2(this.Q, this.R, this.S, this.T, obj4, this.V, this.W, this.X, obj5, 0);
                rVar.m0(f2Var);
                Q3 = f2Var;
            }
            f2.f.d(b10, wVar2, null, null, null, fVar, false, null, (r8.c) Q3, rVar, 0);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
