package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends k1 {

    /* renamed from: d0, reason: collision with root package name */
    public b1.l1 f95d0;

    /* renamed from: e0, reason: collision with root package name */
    public k2.z0 f96e0;

    /* renamed from: f0, reason: collision with root package name */
    public y f97f0;

    /* renamed from: g0, reason: collision with root package name */
    public long f98g0;

    @Override // y2.q
    public final void I0() {
        this.f98g0 = p.f70a;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        long j9;
        v3.c1 e = m0Var.e(j7);
        if (p0Var.o()) {
            j9 = (e.P << 32) | (e.Q & 4294967295L);
        } else {
            b1.l1 l1Var = this.f95d0;
            if (l1Var == null) {
                j9 = (e.P << 32) | (e.Q & 4294967295L);
                this.f98g0 = j9;
            } else {
                long j10 = (e.Q & 4294967295L) | (e.P << 32);
                b1.k1 a10 = l1Var.a(new w(this, j10, 0), new w(this, j10, 1));
                this.f97f0.getClass();
                j9 = ((u4.l) a10.getValue()).f8678a;
                this.f98g0 = ((u4.l) a10.getValue()).f8678a;
            }
        }
        return p0Var.x0((int) (j9 >> 32), (int) (4294967295L & j9), d8.w.P, new v(this, e, j9));
    }
}
