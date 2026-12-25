package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public float f5001d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f5002e0;

    /* renamed from: f0, reason: collision with root package name */
    public float f5003f0;

    /* renamed from: g0, reason: collision with root package name */
    public float f5004g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f5005h0;

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        int P = p0Var.P(this.f5003f0) + p0Var.P(this.f5001d0);
        int P2 = p0Var.P(this.f5004g0) + p0Var.P(this.f5002e0);
        v3.c1 e = m0Var.e(u4.b.i(j7, -P, -P2));
        return p0Var.x0(u4.b.g(j7, e.P + P), u4.b.f(j7, e.Q + P2), d8.w.P, new d2.d0(18, this, e));
    }
}
