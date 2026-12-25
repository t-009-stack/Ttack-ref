package j1;

import h2.q3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k1 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public j1 f5024d0;

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        boolean z3;
        boolean z10;
        boolean z11;
        float b10 = this.f5024d0.b(p0Var.getLayoutDirection());
        float d10 = this.f5024d0.d();
        float c10 = this.f5024d0.c(p0Var.getLayoutDirection());
        float a10 = this.f5024d0.a();
        boolean z12 = false;
        float f10 = 0;
        if (u4.f.a(b10, f10) >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (u4.f.a(d10, f10) >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z13 = z3 & z10;
        if (u4.f.a(c10, f10) >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z14 = z13 & z11;
        if (u4.f.a(a10, f10) >= 0) {
            z12 = true;
        }
        if (!(z12 & z14)) {
            k1.a.a("Padding must be non-negative");
        }
        int P = p0Var.P(b10);
        int P2 = p0Var.P(c10) + P;
        int P3 = p0Var.P(d10);
        int P4 = p0Var.P(a10) + P3;
        v3.c1 e = m0Var.e(u4.b.i(j7, -P2, -P4));
        return p0Var.x0(u4.b.g(j7, e.P + P2), u4.b.f(j7, e.Q + P4), d8.w.P, new q3(e, P, P3, 2));
    }
}
