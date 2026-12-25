package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements v3.z {
    @Override // v3.z
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        float f10;
        boolean z3;
        float t02 = p0Var.t0(u4.a.g(j7));
        if (u4.f.a(t02, y7.f4476l) >= 0) {
            f10 = j2.a0.f5098b;
        } else if (u4.f.a(t02, y7.f4477m) >= 0) {
            f10 = y7.f4478n;
        } else {
            f10 = y7.f4479o;
        }
        int P = p0Var.P(f10);
        boolean z10 = false;
        if (P >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (P >= 0) {
            z10 = true;
        }
        if (!(z10 & z3)) {
            u4.i.a("width and height must be >= 0");
        }
        v3.c1 e = m0Var.e(u4.b.h(P, P, P, P));
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 2));
    }
}
