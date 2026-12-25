package j1;

import h2.q3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class v0 extends s0 implements x3.w {

    /* renamed from: f0, reason: collision with root package name */
    public e2 f5072f0;

    public v0(e2 e2Var) {
        this.f5072f0 = e2Var;
    }

    @Override // j1.s0
    public final y1 O0(e2 e2Var) {
        return new y1(e2Var, this.f5072f0);
    }

    @Override // j1.s0
    public final void P0() {
        super.P0();
        x3.l.l(this);
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        int d10 = this.f5051e0.d(p0Var, p0Var.getLayoutDirection()) - this.f5050d0.d(p0Var, p0Var.getLayoutDirection());
        int a10 = this.f5051e0.a(p0Var) - this.f5050d0.a(p0Var);
        int c10 = (this.f5051e0.c(p0Var, p0Var.getLayoutDirection()) - this.f5050d0.c(p0Var, p0Var.getLayoutDirection())) + d10;
        int b10 = (this.f5051e0.b(p0Var) - this.f5050d0.b(p0Var)) + a10;
        v3.c1 e = m0Var.e(u4.b.i(j7, -c10, -b10));
        return p0Var.x0(u4.b.g(j7, e.P + c10), u4.b.f(j7, e.Q + b10), d8.w.P, new q3(e, d10, a10, 1));
    }
}
