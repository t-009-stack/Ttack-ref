package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public float f5025d0;

    @Override // x3.w
    public final int C(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (i10 != Integer.MAX_VALUE) {
            return Math.round(i10 / this.f5025d0);
        }
        return m0Var.f(i10);
    }

    public final long O0(long j7, boolean z3) {
        int round;
        int g5 = u4.a.g(j7);
        if (g5 != Integer.MAX_VALUE && (round = Math.round(g5 * this.f5025d0)) > 0) {
            if (!z3 || d.t(j7, round, g5)) {
                return (round << 32) | (g5 & 4294967295L);
            }
            return 0L;
        }
        return 0L;
    }

    public final long P0(long j7, boolean z3) {
        int round;
        int h6 = u4.a.h(j7);
        if (h6 != Integer.MAX_VALUE && (round = Math.round(h6 / this.f5025d0)) > 0) {
            if (!z3 || d.t(j7, h6, round)) {
                return (h6 << 32) | (round & 4294967295L);
            }
            return 0L;
        }
        return 0L;
    }

    public final long Q0(long j7, boolean z3) {
        int i10 = u4.a.i(j7);
        int round = Math.round(i10 * this.f5025d0);
        if (round > 0) {
            if (!z3 || d.t(j7, round, i10)) {
                return (round << 32) | (i10 & 4294967295L);
            }
            return 0L;
        }
        return 0L;
    }

    public final long R0(long j7, boolean z3) {
        int j9 = u4.a.j(j7);
        int round = Math.round(j9 / this.f5025d0);
        if (round > 0) {
            if (!z3 || d.t(j7, j9, round)) {
                return (j9 << 32) | (round & 4294967295L);
            }
            return 0L;
        }
        return 0L;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        boolean z3;
        boolean z10 = true;
        long P0 = P0(j7, true);
        if (u4.l.a(P0, 0L)) {
            P0 = O0(j7, true);
            if (u4.l.a(P0, 0L)) {
                P0 = R0(j7, true);
                if (u4.l.a(P0, 0L)) {
                    P0 = Q0(j7, true);
                    if (u4.l.a(P0, 0L)) {
                        P0 = P0(j7, false);
                        if (u4.l.a(P0, 0L)) {
                            P0 = O0(j7, false);
                            if (u4.l.a(P0, 0L)) {
                                P0 = R0(j7, false);
                                if (u4.l.a(P0, 0L)) {
                                    P0 = Q0(j7, false);
                                    if (u4.l.a(P0, 0L)) {
                                        P0 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!u4.l.a(P0, 0L)) {
            int i10 = (int) (P0 >> 32);
            int i11 = (int) (4294967295L & P0);
            if (i10 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i11 < 0) {
                z10 = false;
            }
            if (!(z3 & z10)) {
                u4.i.a("width and height must be >= 0");
            }
            j7 = u4.b.h(i10, i10, i11, i11);
        }
        v3.c1 e = m0Var.e(j7);
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 5));
    }

    @Override // x3.w
    public final int o0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (i10 != Integer.MAX_VALUE) {
            return Math.round(i10 / this.f5025d0);
        }
        return m0Var.a0(i10);
    }

    @Override // x3.w
    public final int u0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (i10 != Integer.MAX_VALUE) {
            return Math.round(i10 * this.f5025d0);
        }
        return m0Var.O(i10);
    }

    @Override // x3.w
    public final int w(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (i10 != Integer.MAX_VALUE) {
            return Math.round(i10 * this.f5025d0);
        }
        return m0Var.Z(i10);
    }
}
