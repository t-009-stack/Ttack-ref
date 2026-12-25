package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w4 implements r8.e {
    public final /* synthetic */ y2.r P;
    public final /* synthetic */ r8.e Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ w6 S;
    public final /* synthetic */ n4.v T;
    public final /* synthetic */ r8.c U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ i4.p0 W;
    public final /* synthetic */ s1.p0 X;
    public final /* synthetic */ s1.o0 Y;
    public final /* synthetic */ boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ int f4420a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ int f4421b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ n4.d0 f4422c0;

    /* renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ h1.k f4423d0;

    /* renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ r8.e f4424e0;

    /* renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ r8.e f4425f0;

    /* renamed from: g0, reason: collision with root package name */
    public final /* synthetic */ f3.o0 f4426g0;

    public w4(y2.r rVar, r8.e eVar, boolean z3, w6 w6Var, n4.v vVar, r8.c cVar, boolean z10, i4.p0 p0Var, s1.p0 p0Var2, s1.o0 o0Var, boolean z11, int i10, int i11, n4.d0 d0Var, h1.k kVar, r8.e eVar2, r8.e eVar3, f3.o0 o0Var2) {
        this.P = rVar;
        this.Q = eVar;
        this.R = z3;
        this.S = w6Var;
        this.T = vVar;
        this.U = cVar;
        this.V = z10;
        this.W = p0Var;
        this.X = p0Var2;
        this.Y = o0Var;
        this.Z = z11;
        this.f4420a0 = i10;
        this.f4421b0 = i11;
        this.f4422c0 = d0Var;
        this.f4423d0 = kVar;
        this.f4424e0 = eVar2;
        this.f4425f0 = eVar3;
        this.f4426g0 = o0Var2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        long j7;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            r8.e eVar = this.Q;
            y2.r rVar2 = y2.o.f9663a;
            if (eVar != null) {
                rVar.c0(-1901539802);
                Object Q = rVar.Q();
                if (Q == k2.m.f5607a) {
                    Q = new z(1);
                    rVar.m0(Q);
                }
                rVar2 = j1.d.D(f4.p.b(rVar2, true, (r8.c) Q), 0.0f, i2.d1.d(rVar), 0.0f, 0.0f, 13);
                rVar.q(false);
            } else {
                rVar.c0(-1901156115);
                rVar.q(false);
            }
            y2.r e = this.P.e(rVar2);
            String l10 = i2.h.l(2131623975, rVar);
            float f10 = i2.d1.f4573a;
            if (this.R) {
                e = f4.p.b(e, false, new com.oxprobabillity.hardtack.x2(l10, 21));
            }
            y2.r a10 = j1.u1.a(e, r4.f4340c, r4.f4339b);
            w6 w6Var = this.S;
            boolean z10 = this.R;
            if (z10) {
                j7 = w6Var.f4435j;
            } else {
                j7 = w6Var.f4434i;
            }
            f3.q0 q0Var = new f3.q0(j7);
            r8.e eVar2 = this.f4425f0;
            f3.o0 o0Var = this.f4426g0;
            n4.v vVar = this.T;
            boolean z11 = this.V;
            boolean z12 = this.Z;
            n4.d0 d0Var = this.f4422c0;
            h1.k kVar = this.f4423d0;
            s1.j.b(vVar, this.U, a10, z11, this.W, this.X, this.Y, z12, this.f4420a0, this.f4421b0, d0Var, null, kVar, q0Var, s2.i.c(674541106, new v4(vVar, z11, z12, d0Var, kVar, z10, this.Q, this.f4424e0, eVar2, w6Var, o0Var), rVar), rVar, 0);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
