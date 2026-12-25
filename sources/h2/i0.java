package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 extends x3.k implements x3.r1, x3.i, x3.v {

    /* renamed from: f0, reason: collision with root package name */
    public l f4176f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f4177g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f4178h0;

    /* renamed from: i0, reason: collision with root package name */
    public b1.y0 f4179i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f4180j0;

    /* renamed from: k0, reason: collision with root package name */
    public float f4181k0;

    /* renamed from: l0, reason: collision with root package name */
    public final k2.j1 f4182l0 = k2.s.x(new u4.j(0));

    /* renamed from: m0, reason: collision with root package name */
    public final r3.l0 f4183m0;

    /* renamed from: n0, reason: collision with root package name */
    public final r3.l0 f4184n0;

    public i0(l lVar, boolean z3, int i10, b1.y0 y0Var) {
        this.f4176f0 = lVar;
        this.f4177g0 = z3;
        this.f4178h0 = i10;
        this.f4179i0 = y0Var;
        r3.l0 a10 = r3.h0.a(new g0(this, 1));
        O0(a10);
        this.f4183m0 = a10;
        r3.l0 a11 = r3.h0.a(new g0(this, 0));
        O0(a11);
        this.f4184n0 = a11;
    }

    public static final float R0(i0 i0Var) {
        return (x3.l.v(i0Var).f9305o0.z(y7.f4470f) * r0.P(i0Var.f4176f0.i())) / r0.P(j2.a0.f5098b);
    }

    @Override // x3.r1
    public final void e0() {
        this.f4183m0.e0();
        this.f4184n0.e0();
    }

    @Override // x3.v
    public final void n(long j7) {
        this.f4182l0.setValue(new u4.j(f2.b.h(j7)));
        this.f4176f0.f4275c.setValue(new u4.f(x3.l.v(this).f9305o0.t0((int) (j7 >> 32))));
    }

    @Override // x3.r1
    public final void y(r3.l lVar, r3.m mVar, long j7) {
        this.f4183m0.y(lVar, mVar, j7);
        this.f4184n0.y(lVar, mVar, j7);
    }
}
