package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v1 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public float f5073d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f5074e0;

    /* renamed from: f0, reason: collision with root package name */
    public float f5075f0;

    /* renamed from: g0, reason: collision with root package name */
    public float f5076g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f5077h0;

    @Override // x3.w
    public final int C(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        long O0 = O0(n0Var);
        if (u4.a.e(O0)) {
            return u4.a.g(O0);
        }
        if (!this.f5077h0) {
            i10 = u4.b.g(O0, i10);
        }
        return u4.b.f(O0, m0Var.f(i10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (r4 != Integer.MAX_VALUE) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long O0(v3.p0 r7) {
        /*
            r6 = this;
            float r0 = r6.f5075f0
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.f5075f0
            int r0 = r7.P(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.f5076g0
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.f5076g0
            int r3 = r7.P(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.f5073d0
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.f5073d0
            int r4 = r7.P(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.f5074e0
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r6 = r6.f5074e0
            int r6 = r7.P(r6)
            if (r6 >= 0) goto L53
            r6 = r2
        L53:
            if (r6 <= r3) goto L56
            r6 = r3
        L56:
            if (r6 == r1) goto L59
            r2 = r6
        L59:
            long r6 = u4.b.a(r4, r0, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.v1.O0(v3.p0):long");
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        int j9;
        int h6;
        int i10;
        int g5;
        long a10;
        long O0 = O0(p0Var);
        if (this.f5077h0) {
            a10 = u4.b.e(j7, O0);
        } else {
            if (!Float.isNaN(this.f5073d0)) {
                j9 = u4.a.j(O0);
            } else {
                j9 = u4.a.j(j7);
                int h10 = u4.a.h(O0);
                if (j9 > h10) {
                    j9 = h10;
                }
            }
            if (!Float.isNaN(this.f5075f0)) {
                h6 = u4.a.h(O0);
            } else {
                h6 = u4.a.h(j7);
                int j10 = u4.a.j(O0);
                if (h6 < j10) {
                    h6 = j10;
                }
            }
            if (!Float.isNaN(this.f5074e0)) {
                i10 = u4.a.i(O0);
            } else {
                i10 = u4.a.i(j7);
                int g10 = u4.a.g(O0);
                if (i10 > g10) {
                    i10 = g10;
                }
            }
            if (!Float.isNaN(this.f5076g0)) {
                g5 = u4.a.g(O0);
            } else {
                g5 = u4.a.g(j7);
                int i11 = u4.a.i(O0);
                if (g5 < i11) {
                    g5 = i11;
                }
            }
            a10 = u4.b.a(j9, h6, i10, g5);
        }
        v3.c1 e = m0Var.e(a10);
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 8));
    }

    @Override // x3.w
    public final int o0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        long O0 = O0(n0Var);
        if (u4.a.e(O0)) {
            return u4.a.g(O0);
        }
        if (!this.f5077h0) {
            i10 = u4.b.g(O0, i10);
        }
        return u4.b.f(O0, m0Var.a0(i10));
    }

    @Override // x3.w
    public final int u0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        long O0 = O0(n0Var);
        if (u4.a.f(O0)) {
            return u4.a.h(O0);
        }
        if (!this.f5077h0) {
            i10 = u4.b.f(O0, i10);
        }
        return u4.b.g(O0, m0Var.O(i10));
    }

    @Override // x3.w
    public final int w(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        long O0 = O0(n0Var);
        if (u4.a.f(O0)) {
            return u4.a.h(O0);
        }
        if (!this.f5077h0) {
            i10 = u4.b.f(O0, i10);
        }
        return u4.b.g(O0, m0Var.Z(i10));
    }
}
