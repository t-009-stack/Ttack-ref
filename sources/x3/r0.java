package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 extends v3.c1 implements v3.m0, a, x0 {
    public final j0 U;
    public boolean V;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f9379a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f9380b0;

    /* renamed from: c0, reason: collision with root package name */
    public u4.a f9381c0;

    /* renamed from: e0, reason: collision with root package name */
    public r8.c f9383e0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f9388j0;

    /* renamed from: m0, reason: collision with root package name */
    public Object f9391m0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f9395q0;
    public int W = Integer.MAX_VALUE;
    public int X = Integer.MAX_VALUE;
    public d0 Y = d0.R;

    /* renamed from: d0, reason: collision with root package name */
    public long f9382d0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public p0 f9384f0 = p0.R;

    /* renamed from: g0, reason: collision with root package name */
    public final g0 f9385g0 = new g0(this, 1);

    /* renamed from: h0, reason: collision with root package name */
    public final m2.e f9386h0 = new m2.e(new r0[16]);

    /* renamed from: i0, reason: collision with root package name */
    public boolean f9387i0 = true;

    /* renamed from: k0, reason: collision with root package name */
    public final q0 f9389k0 = new q0(this, 0);

    /* renamed from: l0, reason: collision with root package name */
    public boolean f9390l0 = true;

    /* renamed from: n0, reason: collision with root package name */
    public long f9392n0 = u4.b.b(0, 0, 15);

    /* renamed from: o0, reason: collision with root package name */
    public final q0 f9393o0 = new q0(this, 2);

    /* renamed from: p0, reason: collision with root package name */
    public final q0 f9394p0 = new q0(this, 1);

    public r0(j0 j0Var) {
        this.U = j0Var;
        this.f9391m0 = j0Var.f9347p.f9419g0;
    }

    public final void C0() {
        b0 b0Var;
        this.f9395q0 = true;
        j0 j0Var = this.U;
        f0 u10 = j0Var.f9333a.u();
        p0 p0Var = this.f9384f0;
        if ((p0Var != p0.P && !j0Var.f9335c) || (p0Var != p0.Q && j0Var.f9335c)) {
            v0();
            if (this.V && u10 != null) {
                u10.U(false);
            }
        }
        if (u10 != null) {
            j0 j0Var2 = u10.f9312w0;
            if (!this.V && ((b0Var = j0Var2.f9336d) == b0.R || b0Var == b0.S)) {
                if (this.X != Integer.MAX_VALUE) {
                    u3.a.b("Place was called on a node which was placed already");
                }
                int i10 = j0Var2.f9339h;
                this.X = i10;
                j0Var2.f9339h = i10 + 1;
            }
        } else {
            this.X = 0;
        }
        y();
    }

    public final void D0(long j7, r8.c cVar) {
        b0 b0Var;
        j0 j0Var = this.U;
        f0 f0Var = j0Var.f9333a;
        f0 f0Var2 = j0Var.f9333a;
        try {
            f0 u10 = f0Var.u();
            if (u10 != null) {
                b0Var = u10.f9312w0.f9336d;
            } else {
                b0Var = null;
            }
            b0 b0Var2 = b0.S;
            if (b0Var == b0Var2) {
                j0Var.f9335c = false;
            }
            if (f0Var2.G0) {
                u3.a.a("place is called on a deactivated node");
            }
            j0Var.f9336d = b0Var2;
            boolean z3 = true;
            this.f9379a0 = true;
            this.f9395q0 = false;
            if (!u4.j.a(j7, this.f9382d0)) {
                if (j0Var.f9345n || j0Var.f9344m) {
                    j0Var.f9337f = true;
                }
                w0();
            }
            m1 a10 = i0.a(f0Var2);
            this.f9382d0 = j7;
            if (!j0Var.f9337f) {
                if (this.f9384f0 == p0.R) {
                    z3 = false;
                }
                if (z3) {
                    o0 V0 = j0Var.a().V0();
                    s8.j.c(V0);
                    V0.O0(u4.j.c(j7, V0.T));
                    C0();
                    this.f9383e0 = cVar;
                    j0Var.f9336d = b0.T;
                }
            }
            j0Var.h(false);
            this.f9385g0.f9328g = false;
            o1 snapshotObserver = ((y3.t) a10).getSnapshotObserver();
            snapshotObserver.f9372a.c(f0Var2, snapshotObserver.f9377g, this.f9394p0);
            this.f9383e0 = cVar;
            j0Var.f9336d = b0.T;
        } catch (Throwable th) {
            f0Var.a0(th);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x0081, B:34:0x008b, B:38:0x009c, B:39:0x00a1, B:41:0x00b7, B:46:0x0084), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[Catch: all -> 0x0010, LOOP:0: B:28:0x0062->B:29:0x0064, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x0081, B:34:0x008b, B:38:0x009c, B:39:0x00a1, B:41:0x00b7, B:46:0x0084), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x0081, B:34:0x008b, B:38:0x009c, B:39:0x00a1, B:41:0x00b7, B:46:0x0084), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x0081, B:34:0x008b, B:38:0x009c, B:39:0x00a1, B:41:0x00b7, B:46:0x0084), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x0081, B:34:0x008b, B:38:0x009c, B:39:0x00a1, B:41:0x00b7, B:46:0x0084), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean E0(long r13) {
        /*
            Method dump skipped, instructions count: 198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.r0.E0(long):boolean");
    }

    @Override // v3.m0
    public final int O(int i10) {
        y0();
        o0 V0 = this.U.a().V0();
        s8.j.c(V0);
        return V0.O(i10);
    }

    @Override // x3.a
    public final int T() {
        return this.X;
    }

    @Override // x3.a
    public final void W() {
        f0.V(this.U.f9333a, false, 7);
    }

    @Override // v3.m0
    public final int Z(int i10) {
        y0();
        o0 V0 = this.U.a().V0();
        s8.j.c(V0);
        return V0.Z(i10);
    }

    @Override // v3.m0
    public final int a0(int i10) {
        y0();
        o0 V0 = this.U.a().V0();
        s8.j.c(V0);
        return V0.a0(i10);
    }

    @Override // x3.a
    public final g0 d() {
        return this.f9385g0;
    }

    @Override // v3.c1
    public final int d0(v3.a aVar) {
        b0 b0Var;
        j0 j0Var = this.U;
        f0 u10 = j0Var.f9333a.u();
        b0 b0Var2 = null;
        if (u10 != null) {
            b0Var = u10.f9312w0.f9336d;
        } else {
            b0Var = null;
        }
        b0 b0Var3 = b0.Q;
        g0 g0Var = this.f9385g0;
        if (b0Var == b0Var3) {
            g0Var.f9325c = true;
        } else {
            f0 u11 = j0Var.f9333a.u();
            if (u11 != null) {
                b0Var2 = u11.f9312w0.f9336d;
            }
            if (b0Var2 == b0.S) {
                g0Var.f9326d = true;
            }
        }
        this.Z = true;
        o0 V0 = j0Var.a().V0();
        s8.j.c(V0);
        int d02 = V0.d0(aVar);
        this.Z = false;
        return d02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 == x3.b0.S) goto L13;
     */
    @Override // v3.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v3.c1 e(long r6) {
        /*
            r5 = this;
            x3.j0 r0 = r5.U
            x3.f0 r1 = r0.f9333a
            x3.f0 r1 = r1.u()
            r2 = 0
            if (r1 == 0) goto L10
            x3.j0 r1 = r1.f9312w0
            x3.b0 r1 = r1.f9336d
            goto L11
        L10:
            r1 = r2
        L11:
            x3.b0 r3 = x3.b0.Q
            if (r1 == r3) goto L25
            x3.f0 r1 = r0.f9333a
            x3.f0 r1 = r1.u()
            if (r1 == 0) goto L21
            x3.j0 r1 = r1.f9312w0
            x3.b0 r2 = r1.f9336d
        L21:
            x3.b0 r1 = x3.b0.S
            if (r2 != r1) goto L28
        L25:
            r1 = 0
            r0.f9334b = r1
        L28:
            x3.f0 r1 = r0.f9333a
            x3.f0 r2 = r1.u()
            if (r2 == 0) goto L72
            x3.j0 r2 = r2.f9312w0
            x3.d0 r3 = r5.Y
            x3.d0 r4 = x3.d0.R
            if (r3 == r4) goto L42
            boolean r1 = r1.f9311u0
            if (r1 == 0) goto L3d
            goto L42
        L3d:
            java.lang.String r1 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            u3.a.b(r1)
        L42:
            x3.b0 r1 = r2.f9336d
            int r1 = r1.ordinal()
            if (r1 == 0) goto L6d
            r3 = 1
            if (r1 == r3) goto L6d
            r3 = 2
            if (r1 == r3) goto L6a
            r3 = 3
            if (r1 != r3) goto L54
            goto L6a
        L54:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            r6.<init>(r7)
            x3.b0 r7 = r2.f9336d
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L6a:
            x3.d0 r1 = x3.d0.Q
            goto L6f
        L6d:
            x3.d0 r1 = x3.d0.P
        L6f:
            r5.Y = r1
            goto L76
        L72:
            x3.d0 r1 = x3.d0.R
            r5.Y = r1
        L76:
            x3.f0 r0 = r0.f9333a
            x3.d0 r1 = r0.f9309s0
            x3.d0 r2 = x3.d0.R
            if (r1 != r2) goto L81
            r0.c()
        L81:
            r5.E0(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.r0.e(long):v3.c1");
    }

    @Override // v3.c1
    public final int e0() {
        o0 V0 = this.U.a().V0();
        s8.j.c(V0);
        return V0.e0();
    }

    @Override // v3.m0
    public final int f(int i10) {
        y0();
        o0 V0 = this.U.a().V0();
        s8.j.c(V0);
        return V0.f(i10);
    }

    @Override // v3.c1
    public final int h0() {
        o0 V0 = this.U.a().V0();
        s8.j.c(V0);
        return V0.h0();
    }

    @Override // v3.c1, v3.m0
    public final Object i() {
        return this.f9391m0;
    }

    @Override // x3.x0
    public final void m(boolean z3) {
        Boolean bool;
        o0 V0;
        j0 j0Var = this.U;
        o0 V02 = j0Var.a().V0();
        if (V02 != null) {
            bool = Boolean.valueOf(V02.X);
        } else {
            bool = null;
        }
        if (!Boolean.valueOf(z3).equals(bool) && (V0 = j0Var.a().V0()) != null) {
            V0.X = z3;
        }
    }

    @Override // x3.a
    public final void n(a1.h hVar) {
        m2.e y5 = this.U.f9333a.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            r0 r0Var = ((f0) objArr[i11]).f9312w0.f9348q;
            s8.j.c(r0Var);
            hVar.g(r0Var);
        }
    }

    @Override // v3.c1
    public final void o0(long j7, float f10, r8.c cVar) {
        D0(j7, cVar);
    }

    @Override // x3.a
    public final s q() {
        return this.U.f9333a.v0.f9444c;
    }

    @Override // x3.a
    public final void requestLayout() {
        this.U.f9333a.U(false);
    }

    public final boolean s0() {
        j0 j0Var = this.U;
        if (!l.q(j0Var.f9333a) && !j0Var.f9335c) {
            return false;
        }
        return true;
    }

    public final void u0(boolean z3) {
        if (!z3 || !s0()) {
            if (z3 || s0()) {
                this.f9384f0 = p0.R;
                m2.e y5 = this.U.f9333a.y();
                Object[] objArr = y5.P;
                int i10 = y5.R;
                for (int i11 = 0; i11 < i10; i11++) {
                    r0 r0Var = ((f0) objArr[i11]).f9312w0.f9348q;
                    s8.j.c(r0Var);
                    r0Var.u0(true);
                }
            }
        }
    }

    public final void v0() {
        p0 p0Var = this.f9384f0;
        j0 j0Var = this.U;
        boolean z3 = j0Var.f9335c;
        f0 f0Var = j0Var.f9333a;
        if (z3) {
            this.f9384f0 = p0.Q;
        } else {
            this.f9384f0 = p0.P;
        }
        if (p0Var != p0.P && j0Var.e) {
            f0.V(f0Var, true, 6);
        }
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            r0 r0Var = f0Var2.f9312w0.f9348q;
            if (r0Var != null) {
                if (r0Var.X != Integer.MAX_VALUE) {
                    r0Var.v0();
                    f0.Y(f0Var2);
                }
            } else {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
        }
    }

    @Override // x3.a
    public final a w() {
        j0 j0Var;
        f0 u10 = this.U.f9333a.u();
        if (u10 != null && (j0Var = u10.f9312w0) != null) {
            return j0Var.f9348q;
        }
        return null;
    }

    public final void w0() {
        j0 j0Var = this.U;
        if (j0Var.f9346o > 0) {
            m2.e y5 = j0Var.f9333a.y();
            Object[] objArr = y5.P;
            int i10 = y5.R;
            for (int i11 = 0; i11 < i10; i11++) {
                f0 f0Var = (f0) objArr[i11];
                j0 j0Var2 = f0Var.f9312w0;
                if ((j0Var2.f9344m || j0Var2.f9345n) && !j0Var2.f9337f) {
                    f0Var.U(false);
                }
                r0 r0Var = j0Var2.f9348q;
                if (r0Var != null) {
                    r0Var.w0();
                }
            }
        }
    }

    @Override // x3.a
    public final void y() {
        u4.a aVar;
        this.f9388j0 = true;
        g0 g0Var = this.f9385g0;
        g0Var.h();
        j0 j0Var = this.U;
        boolean z3 = j0Var.f9337f;
        f0 f0Var = j0Var.f9333a;
        if (z3) {
            m2.e y5 = f0Var.y();
            Object[] objArr = y5.P;
            int i10 = y5.R;
            for (int i11 = 0; i11 < i10; i11++) {
                f0 f0Var2 = (f0) objArr[i11];
                j0 j0Var2 = f0Var2.f9312w0;
                if (j0Var2.e && f0Var2.s() == d0.P) {
                    r0 r0Var = j0Var2.f9348q;
                    s8.j.c(r0Var);
                    r0 r0Var2 = j0Var2.f9348q;
                    if (r0Var2 != null) {
                        aVar = r0Var2.f9381c0;
                    } else {
                        aVar = null;
                    }
                    s8.j.c(aVar);
                    if (r0Var.E0(aVar.f8670a)) {
                        f0.V(f0Var, false, 7);
                    }
                }
            }
        }
        r rVar = q().H0;
        s8.j.c(rVar);
        if (j0Var.f9338g || (!this.Z && !rVar.Z && j0Var.f9337f)) {
            j0Var.f9337f = false;
            b0 b0Var = j0Var.f9336d;
            j0Var.f9336d = b0.S;
            j0Var.i(false);
            o1 snapshotObserver = ((y3.t) i0.a(f0Var)).getSnapshotObserver();
            snapshotObserver.f9372a.c(f0Var, snapshotObserver.f9378h, this.f9389k0);
            j0Var.f9336d = b0Var;
            if (j0Var.f9344m && rVar.Z) {
                requestLayout();
            }
            j0Var.f9338g = false;
        }
        if (g0Var.f9326d) {
            g0Var.e = true;
        }
        if (g0Var.f9324b && g0Var.e()) {
            g0Var.g();
        }
        this.f9388j0 = false;
    }

    public final void y0() {
        d0 d0Var;
        j0 j0Var = this.U;
        f0.V(j0Var.f9333a, false, 7);
        f0 f0Var = j0Var.f9333a;
        f0 u10 = f0Var.u();
        if (u10 != null && f0Var.f9309s0 == d0.R) {
            int ordinal = u10.f9312w0.f9336d.ordinal();
            if (ordinal != 0) {
                if (ordinal != 2) {
                    d0Var = u10.f9309s0;
                } else {
                    d0Var = d0.Q;
                }
            } else {
                d0Var = d0.P;
            }
            f0Var.f9309s0 = d0Var;
        }
    }
}
