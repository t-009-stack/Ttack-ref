package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s1 extends y2.q implements x3.w, x3.v1 {

    /* renamed from: d0, reason: collision with root package name */
    public t1 f2587d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f2588e0;

    @Override // x3.w
    public final int C(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (!this.f2588e0) {
            i10 = Integer.MAX_VALUE;
        }
        return m0Var.f(i10);
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        f4.x.j(a0Var);
        final int i10 = 0;
        final int i11 = 1;
        f4.k kVar = new f4.k(new r8.a(this) { // from class: d1.r1
            public final /* synthetic */ s1 Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                int h6;
                int i12 = i10;
                s1 s1Var = this.Q;
                switch (i12) {
                    case 0:
                        h6 = s1Var.f2587d0.f2593a.h();
                        break;
                    default:
                        h6 = s1Var.f2587d0.e.h();
                        break;
                }
                return Float.valueOf(h6);
            }
        }, new r8.a(this) { // from class: d1.r1
            public final /* synthetic */ s1 Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                int h6;
                int i12 = i11;
                s1 s1Var = this.Q;
                switch (i12) {
                    case 0:
                        h6 = s1Var.f2587d0.f2593a.h();
                        break;
                    default:
                        h6 = s1Var.f2587d0.e.h();
                        break;
                }
                return Float.valueOf(h6);
            }
        }, false);
        if (this.f2588e0) {
            f4.z zVar = f4.v.f3697v;
            y8.d dVar = f4.x.f3704a[13];
            a0Var.a(zVar, kVar);
        } else {
            f4.z zVar2 = f4.v.f3696u;
            y8.d dVar2 = f4.x.f3704a[12];
            a0Var.a(zVar2, kVar);
        }
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        f1.n1 n1Var;
        int g5;
        r8.c cVar;
        int i10;
        int i11;
        if (this.f2588e0) {
            n1Var = f1.n1.P;
        } else {
            n1Var = f1.n1.Q;
        }
        n.i(j7, n1Var);
        int i12 = Integer.MAX_VALUE;
        if (this.f2588e0) {
            g5 = Integer.MAX_VALUE;
        } else {
            g5 = u4.a.g(j7);
        }
        if (this.f2588e0) {
            i12 = u4.a.h(j7);
        }
        v3.c1 e = m0Var.e(u4.a.a(j7, 0, i12, 0, g5, 5));
        int i13 = e.P;
        int h6 = u4.a.h(j7);
        if (i13 > h6) {
            i13 = h6;
        }
        int i14 = e.Q;
        int g10 = u4.a.g(j7);
        if (i14 > g10) {
            i14 = g10;
        }
        int i15 = e.Q - i14;
        int i16 = e.P - i13;
        if (!this.f2588e0) {
            i15 = i16;
        }
        t1 t1Var = this.f2587d0;
        k2.g1 g1Var = t1Var.e;
        k2.g1 g1Var2 = t1Var.f2593a;
        g1Var.i(i15);
        w2.f e10 = w2.q.e();
        if (e10 != null) {
            cVar = e10.e();
        } else {
            cVar = null;
        }
        w2.f h10 = w2.q.h(e10);
        try {
            if (g1Var2.h() > i15) {
                g1Var2.i(i15);
            }
            w2.q.k(e10, h10, cVar);
            t1 t1Var2 = this.f2587d0;
            if (this.f2588e0) {
                i10 = i14;
            } else {
                i10 = i13;
            }
            t1Var2.f2594b.i(i10);
            t1 t1Var3 = this.f2587d0;
            if (this.f2588e0) {
                i11 = e.Q;
            } else {
                i11 = e.P;
            }
            t1Var3.f2595c.i(i11);
            return p0Var.x0(i13, i14, d8.w.P, new q1(this, i15, e, 0));
        } catch (Throwable th) {
            w2.q.k(e10, h10, cVar);
            throw th;
        }
    }

    @Override // x3.w
    public final int o0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (!this.f2588e0) {
            i10 = Integer.MAX_VALUE;
        }
        return m0Var.a0(i10);
    }

    @Override // x3.w
    public final int u0(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (this.f2588e0) {
            i10 = Integer.MAX_VALUE;
        }
        return m0Var.O(i10);
    }

    @Override // x3.w
    public final int w(x3.n0 n0Var, v3.m0 m0Var, int i10) {
        if (this.f2588e0) {
            i10 = Integer.MAX_VALUE;
        }
        return m0Var.Z(i10);
    }
}
