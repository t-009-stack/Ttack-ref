package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f9333a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9334b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9335c;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9337f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9338g;

    /* renamed from: h, reason: collision with root package name */
    public int f9339h;

    /* renamed from: i, reason: collision with root package name */
    public int f9340i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9341j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f9342k;

    /* renamed from: l, reason: collision with root package name */
    public int f9343l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9344m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f9345n;

    /* renamed from: o, reason: collision with root package name */
    public int f9346o;

    /* renamed from: q, reason: collision with root package name */
    public r0 f9348q;

    /* renamed from: d, reason: collision with root package name */
    public b0 f9336d = b0.T;

    /* renamed from: p, reason: collision with root package name */
    public final v0 f9347p = new v0(this);

    public j0(f0 f0Var) {
        this.f9333a = f0Var;
    }

    public final c1 a() {
        return this.f9333a.v0.f9445d;
    }

    public final void b() {
        b0 b0Var = this.f9333a.f9312w0.f9336d;
        if (b0Var == b0.R || b0Var == b0.S) {
            if (this.f9347p.f9428p0) {
                g(true);
            } else {
                f(true);
            }
        }
        if (b0Var == b0.S) {
            r0 r0Var = this.f9348q;
            if (r0Var != null && r0Var.f9388j0) {
                i(true);
            } else {
                h(true);
            }
        }
    }

    public final void c(long j7) {
        r0 r0Var = this.f9348q;
        if (r0Var != null) {
            b0 b0Var = b0.Q;
            j0 j0Var = r0Var.U;
            j0Var.f9336d = b0Var;
            v0 v0Var = j0Var.f9347p;
            f0 f0Var = j0Var.f9333a;
            j0Var.e = false;
            r0Var.f9392n0 = j7;
            o1 snapshotObserver = ((y3.t) i0.a(f0Var)).getSnapshotObserver();
            q0 q0Var = r0Var.f9393o0;
            snapshotObserver.f9372a.c(f0Var, snapshotObserver.f9373b, q0Var);
            j0Var.f9337f = true;
            j0Var.f9338g = true;
            if (l.q(f0Var)) {
                v0Var.f9423k0 = true;
                v0Var.f9424l0 = true;
            } else {
                v0Var.f9422j0 = true;
            }
            j0Var.f9336d = b0.T;
        }
    }

    public final void d(int i10) {
        boolean z3;
        j0 j0Var;
        int i11 = this.f9343l;
        this.f9343l = i10;
        boolean z10 = false;
        if (i11 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i10 == 0) {
            z10 = true;
        }
        if (z3 != z10) {
            f0 u10 = this.f9333a.u();
            if (u10 != null) {
                j0Var = u10.f9312w0;
            } else {
                j0Var = null;
            }
            if (j0Var != null) {
                if (i10 == 0) {
                    j0Var.d(j0Var.f9343l - 1);
                } else {
                    j0Var.d(j0Var.f9343l + 1);
                }
            }
        }
    }

    public final void e(int i10) {
        boolean z3;
        j0 j0Var;
        int i11 = this.f9346o;
        this.f9346o = i10;
        boolean z10 = false;
        if (i11 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i10 == 0) {
            z10 = true;
        }
        if (z3 != z10) {
            f0 u10 = this.f9333a.u();
            if (u10 != null) {
                j0Var = u10.f9312w0;
            } else {
                j0Var = null;
            }
            if (j0Var != null) {
                if (i10 == 0) {
                    j0Var.e(j0Var.f9346o - 1);
                } else {
                    j0Var.e(j0Var.f9346o + 1);
                }
            }
        }
    }

    public final void f(boolean z3) {
        if (this.f9342k != z3) {
            this.f9342k = z3;
            if (z3 && !this.f9341j) {
                d(this.f9343l + 1);
            } else if (!z3 && !this.f9341j) {
                d(this.f9343l - 1);
            }
        }
    }

    public final void g(boolean z3) {
        if (this.f9341j != z3) {
            this.f9341j = z3;
            if (z3 && !this.f9342k) {
                d(this.f9343l + 1);
            } else if (!z3 && !this.f9342k) {
                d(this.f9343l - 1);
            }
        }
    }

    public final void h(boolean z3) {
        if (this.f9345n != z3) {
            this.f9345n = z3;
            if (z3 && !this.f9344m) {
                e(this.f9346o + 1);
            } else if (!z3 && !this.f9344m) {
                e(this.f9346o - 1);
            }
        }
    }

    public final void i(boolean z3) {
        if (this.f9344m != z3) {
            this.f9344m = z3;
            if (z3 && !this.f9345n) {
                e(this.f9346o + 1);
            } else if (!z3 && !this.f9345n) {
                e(this.f9346o - 1);
            }
        }
    }

    public final void j() {
        v0 v0Var = this.f9347p;
        j0 j0Var = v0Var.U;
        Object obj = v0Var.f9419g0;
        f0 f0Var = this.f9333a;
        if ((obj != null || j0Var.a().i() != null) && v0Var.f9418f0) {
            v0Var.f9418f0 = false;
            v0Var.f9419g0 = j0Var.a().i();
            f0 u10 = f0Var.u();
            if (u10 != null) {
                f0.X(u10, false, 7);
            }
        }
        r0 r0Var = this.f9348q;
        if (r0Var != null) {
            j0 j0Var2 = r0Var.U;
            if (r0Var.f9391m0 == null) {
                o0 V0 = j0Var2.a().V0();
                s8.j.c(V0);
                if (V0.f9366d0.i() == null) {
                    return;
                }
            }
            if (r0Var.f9390l0) {
                r0Var.f9390l0 = false;
                o0 V02 = j0Var2.a().V0();
                s8.j.c(V02);
                r0Var.f9391m0 = V02.f9366d0.i();
                if (l.q(f0Var)) {
                    f0 u11 = f0Var.u();
                    if (u11 != null) {
                        f0.X(u11, false, 7);
                        return;
                    }
                    return;
                }
                f0 u12 = f0Var.u();
                if (u12 != null) {
                    f0.V(u12, false, 7);
                }
            }
        }
    }
}
