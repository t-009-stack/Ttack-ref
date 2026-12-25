package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c2 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public float f4942d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f4943e0;

    @Override // x3.w
    public final int C(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        int i11;
        int f10 = m0Var.f(i10);
        if (!Float.isNaN(this.f4943e0)) {
            i11 = n0Var.P(this.f4943e0);
        } else {
            i11 = 0;
        }
        if (f10 < i11) {
            return i11;
        }
        return f10;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        int j9;
        int i10;
        int i11 = 0;
        if (!Float.isNaN(this.f4942d0) && u4.a.j(j7) == 0) {
            int P = p0Var.P(this.f4942d0);
            j9 = u4.a.h(j7);
            if (P < 0) {
                P = 0;
            }
            if (P <= j9) {
                j9 = P;
            }
        } else {
            j9 = u4.a.j(j7);
        }
        int h6 = u4.a.h(j7);
        if (!Float.isNaN(this.f4943e0) && u4.a.i(j7) == 0) {
            int P2 = p0Var.P(this.f4943e0);
            i10 = u4.a.g(j7);
            if (P2 >= 0) {
                i11 = P2;
            }
            if (i11 <= i10) {
                i10 = i11;
            }
        } else {
            i10 = u4.a.i(j7);
        }
        v3.c1 e = m0Var.e(u4.b.a(j9, h6, i10, u4.a.g(j7)));
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 9));
    }

    @Override // x3.w
    public final int o0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        int i11;
        int a02 = m0Var.a0(i10);
        if (!Float.isNaN(this.f4943e0)) {
            i11 = n0Var.P(this.f4943e0);
        } else {
            i11 = 0;
        }
        if (a02 < i11) {
            return i11;
        }
        return a02;
    }

    @Override // x3.w
    public final int u0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        int i11;
        int O = m0Var.O(i10);
        if (!Float.isNaN(this.f4942d0)) {
            i11 = n0Var.P(this.f4942d0);
        } else {
            i11 = 0;
        }
        if (O < i11) {
            return i11;
        }
        return O;
    }

    @Override // x3.w
    public final int w(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        int i11;
        int Z = m0Var.Z(i10);
        if (!Float.isNaN(this.f4942d0)) {
            i11 = n0Var.P(this.f4942d0);
        } else {
            i11 = 0;
        }
        if (Z < i11) {
            return i11;
        }
        return Z;
    }
}
