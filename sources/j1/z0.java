package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public x0 f5092d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f5093e0;

    @Override // x3.w
    public final int C(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        return m0Var.f(i10);
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        int Z;
        if (this.f5092d0 == x0.P) {
            Z = m0Var.O(u4.a.g(j7));
        } else {
            Z = m0Var.Z(u4.a.g(j7));
        }
        if (Z < 0) {
            Z = 0;
        }
        if (Z < 0) {
            u4.i.a("width must be >= 0");
        }
        long h6 = u4.b.h(Z, Z, 0, Integer.MAX_VALUE);
        if (this.f5093e0) {
            h6 = u4.b.e(j7, h6);
        }
        v3.c1 e = m0Var.e(h6);
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 7));
    }

    @Override // x3.w
    public final int o0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        return m0Var.a0(i10);
    }

    @Override // x3.w
    public final int u0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (this.f5092d0 == x0.P) {
            return m0Var.O(i10);
        }
        return m0Var.Z(i10);
    }

    @Override // x3.w
    public final int w(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (this.f5092d0 == x0.P) {
            return m0Var.O(i10);
        }
        return m0Var.Z(i10);
    }
}
