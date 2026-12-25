package x3;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 extends v3.c1 implements v3.m0, a, x0 {
    public final j0 U;
    public boolean V;
    public boolean Y;
    public boolean Z;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f9414b0;

    /* renamed from: d0, reason: collision with root package name */
    public r8.c f9416d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f9417e0;

    /* renamed from: g0, reason: collision with root package name */
    public Object f9419g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f9420h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f9421i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f9422j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f9423k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f9424l0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f9428p0;

    /* renamed from: t0, reason: collision with root package name */
    public float f9432t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f9433u0;
    public r8.c v0;

    /* renamed from: x0, reason: collision with root package name */
    public float f9435x0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f9437z0;
    public int W = Integer.MAX_VALUE;
    public int X = Integer.MAX_VALUE;

    /* renamed from: a0, reason: collision with root package name */
    public d0 f9413a0 = d0.R;

    /* renamed from: c0, reason: collision with root package name */
    public long f9415c0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f9418f0 = true;

    /* renamed from: m0, reason: collision with root package name */
    public final g0 f9425m0 = new g0(this, 0);

    /* renamed from: n0, reason: collision with root package name */
    public final m2.e f9426n0 = new m2.e(new v0[16]);

    /* renamed from: o0, reason: collision with root package name */
    public boolean f9427o0 = true;

    /* renamed from: q0, reason: collision with root package name */
    public long f9429q0 = u4.b.b(0, 0, 15);

    /* renamed from: r0, reason: collision with root package name */
    public final u0 f9430r0 = new u0(this, 1);

    /* renamed from: s0, reason: collision with root package name */
    public final u0 f9431s0 = new u0(this, 0);

    /* renamed from: w0, reason: collision with root package name */
    public long f9434w0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    public final u0 f9436y0 = new u0(this, 2);

    public v0(j0 j0Var) {
        this.U = j0Var;
    }

    public final void C0() {
        this.f9433u0 = true;
        j0 j0Var = this.U;
        f0 u10 = j0Var.f9333a.u();
        float f10 = q().f9276p0;
        f0 f0Var = j0Var.f9333a;
        z0 z0Var = f0Var.v0;
        c1 c1Var = z0Var.f9445d;
        s sVar = z0Var.f9444c;
        while (c1Var != sVar) {
            s8.j.d("null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator", c1Var);
            y yVar = (y) c1Var;
            f10 += yVar.f9276p0;
            c1Var = yVar.f9265e0;
        }
        if (f10 != this.f9432t0) {
            this.f9432t0 = f10;
            if (u10 != null) {
                u10.O();
            }
            if (u10 != null) {
                u10.C();
            }
        }
        if (!q().Z) {
            boolean z3 = this.f9420h0;
            if (!z3 || this.f9425m0.d()) {
                u0();
            }
            if (!z3) {
                if (u10 != null) {
                    u10.C();
                }
                if (this.V && u10 != null) {
                    u10.W(false);
                }
            } else {
                f0Var.v0.f9444c.i1();
            }
        }
        if (u10 != null) {
            j0 j0Var2 = u10.f9312w0;
            if (!this.V && j0Var2.f9336d == b0.R) {
                if (this.X != Integer.MAX_VALUE) {
                    u3.a.b("Place was called on a node which was placed already");
                }
                int i10 = j0Var2.f9340i;
                this.X = i10;
                j0Var2.f9340i = i10 + 1;
            }
        } else {
            this.X = 0;
        }
        y();
    }

    public final void D0(long j7, float f10, r8.c cVar) {
        j0 j0Var = this.U;
        f0 f0Var = j0Var.f9333a;
        f0 f0Var2 = j0Var.f9333a;
        if (f0Var.G0) {
            u3.a.a("place is called on a deactivated node");
        }
        j0Var.f9336d = b0.R;
        this.f9415c0 = j7;
        this.f9417e0 = f10;
        this.f9416d0 = cVar;
        this.f9433u0 = false;
        m1 a10 = i0.a(f0Var2);
        if (!this.f9423k0 && this.f9420h0) {
            c1 a11 = j0Var.a();
            a11.n1(u4.j.c(j7, a11.T), f10, cVar);
            C0();
        } else {
            this.f9425m0.f9328g = false;
            j0Var.f(false);
            this.v0 = cVar;
            this.f9434w0 = j7;
            this.f9435x0 = f10;
            o1 snapshotObserver = ((y3.t) a10).getSnapshotObserver();
            snapshotObserver.f9372a.c(f0Var2, snapshotObserver.f9376f, this.f9436y0);
        }
        j0Var.f9336d = b0.T;
        if (j0Var.a().Z && (j0Var.f9342k || j0Var.f9341j)) {
            requestLayout();
        }
        this.Z = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054 A[Catch: all -> 0x0010, LOOP:0: B:22:0x0052->B:23:0x0054, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x0023, B:13:0x002b, B:15:0x0033, B:18:0x003c, B:21:0x0045, B:23:0x0054, B:25:0x0063, B:28:0x007a, B:30:0x0099, B:31:0x009f, B:33:0x00ab, B:35:0x00b5, B:39:0x00c1, B:41:0x0075), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x0023, B:13:0x002b, B:15:0x0033, B:18:0x003c, B:21:0x0045, B:23:0x0054, B:25:0x0063, B:28:0x007a, B:30:0x0099, B:31:0x009f, B:33:0x00ab, B:35:0x00b5, B:39:0x00c1, B:41:0x0075), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x0023, B:13:0x002b, B:15:0x0033, B:18:0x003c, B:21:0x0045, B:23:0x0054, B:25:0x0063, B:28:0x007a, B:30:0x0099, B:31:0x009f, B:33:0x00ab, B:35:0x00b5, B:39:0x00c1, B:41:0x0075), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean E0(long r11) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.v0.E0(long):boolean");
    }

    @Override // v3.m0
    public final int O(int i10) {
        j0 j0Var = this.U;
        if (l.q(j0Var.f9333a)) {
            r0 r0Var = j0Var.f9348q;
            s8.j.c(r0Var);
            return r0Var.O(i10);
        }
        y0();
        return j0Var.a().O(i10);
    }

    @Override // x3.a
    public final int T() {
        return this.X;
    }

    @Override // x3.a
    public final void W() {
        f0.X(this.U.f9333a, false, 7);
    }

    @Override // v3.m0
    public final int Z(int i10) {
        j0 j0Var = this.U;
        if (l.q(j0Var.f9333a)) {
            r0 r0Var = j0Var.f9348q;
            s8.j.c(r0Var);
            return r0Var.Z(i10);
        }
        y0();
        return j0Var.a().Z(i10);
    }

    @Override // v3.m0
    public final int a0(int i10) {
        j0 j0Var = this.U;
        if (l.q(j0Var.f9333a)) {
            r0 r0Var = j0Var.f9348q;
            s8.j.c(r0Var);
            return r0Var.a0(i10);
        }
        y0();
        return j0Var.a().a0(i10);
    }

    @Override // x3.a
    public final g0 d() {
        return this.f9425m0;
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
        b0 b0Var3 = b0.P;
        g0 g0Var = this.f9425m0;
        if (b0Var == b0Var3) {
            g0Var.f9325c = true;
        } else {
            f0 u11 = j0Var.f9333a.u();
            if (u11 != null) {
                b0Var2 = u11.f9312w0.f9336d;
            }
            if (b0Var2 == b0.R) {
                g0Var.f9326d = true;
            }
        }
        this.f9414b0 = true;
        int d02 = j0Var.a().d0(aVar);
        this.f9414b0 = false;
        return d02;
    }

    @Override // v3.m0
    public final v3.c1 e(long j7) {
        d0 d0Var;
        j0 j0Var = this.U;
        f0 f0Var = j0Var.f9333a;
        d0 d0Var2 = f0Var.f9309s0;
        d0 d0Var3 = d0.R;
        if (d0Var2 == d0Var3) {
            f0Var.c();
        }
        if (l.q(j0Var.f9333a)) {
            r0 r0Var = j0Var.f9348q;
            s8.j.c(r0Var);
            r0Var.Y = d0Var3;
            r0Var.e(j7);
        }
        f0 f0Var2 = j0Var.f9333a;
        f0 u10 = f0Var2.u();
        if (u10 != null) {
            j0 j0Var2 = u10.f9312w0;
            if (this.f9413a0 != d0Var3 && !f0Var2.f9311u0) {
                u3.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int ordinal = j0Var2.f9336d.ordinal();
            if (ordinal != 0) {
                if (ordinal == 2) {
                    d0Var = d0.Q;
                } else {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j0Var2.f9336d);
                }
            } else {
                d0Var = d0.P;
            }
            this.f9413a0 = d0Var;
        } else {
            this.f9413a0 = d0Var3;
        }
        E0(j7);
        return this;
    }

    @Override // v3.c1
    public final int e0() {
        return this.U.a().e0();
    }

    @Override // v3.m0
    public final int f(int i10) {
        j0 j0Var = this.U;
        if (l.q(j0Var.f9333a)) {
            r0 r0Var = j0Var.f9348q;
            s8.j.c(r0Var);
            return r0Var.f(i10);
        }
        y0();
        return j0Var.a().f(i10);
    }

    @Override // v3.c1
    public final int h0() {
        return this.U.a().h0();
    }

    @Override // v3.c1, v3.m0
    public final Object i() {
        return this.f9419g0;
    }

    @Override // x3.x0
    public final void m(boolean z3) {
        j0 j0Var = this.U;
        if (z3 != j0Var.a().X) {
            j0Var.a().X = z3;
            this.f9437z0 = true;
        }
    }

    @Override // x3.a
    public final void n(a1.h hVar) {
        m2.e y5 = this.U.f9333a.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            hVar.g(((f0) objArr[i11]).f9312w0.f9347p);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x002d, B:10:0x0031, B:12:0x0039, B:15:0x0042, B:16:0x0044, B:18:0x0048, B:20:0x004e, B:22:0x0056, B:24:0x0064, B:26:0x006f, B:27:0x0073, B:28:0x005a, B:29:0x0087, B:31:0x008b, B:33:0x008f, B:34:0x0094, B:38:0x001a, B:40:0x001e, B:42:0x0022, B:44:0x002a, B:45:0x0026), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x002d, B:10:0x0031, B:12:0x0039, B:15:0x0042, B:16:0x0044, B:18:0x0048, B:20:0x004e, B:22:0x0056, B:24:0x0064, B:26:0x006f, B:27:0x0073, B:28:0x005a, B:29:0x0087, B:31:0x008b, B:33:0x008f, B:34:0x0094, B:38:0x001a, B:40:0x001e, B:42:0x0022, B:44:0x002a, B:45:0x0026), top: B:2:0x0007 }] */
    @Override // v3.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0(long r9, float r11, r8.c r12) {
        /*
            r8 = this;
            x3.j0 r0 = r8.U
            x3.f0 r1 = r0.f9333a
            x3.f0 r2 = r0.f9333a
            r3 = 1
            r8.f9421i0 = r3     // Catch: java.lang.Throwable -> L17
            long r4 = r8.f9415c0     // Catch: java.lang.Throwable -> L17
            boolean r4 = u4.j.a(r9, r4)     // Catch: java.lang.Throwable -> L17
            r5 = 0
            if (r4 == 0) goto L1a
            boolean r4 = r8.f9437z0     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L2d
            goto L1a
        L17:
            r8 = move-exception
            goto L98
        L1a:
            boolean r4 = r0.f9342k     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L26
            boolean r4 = r0.f9341j     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L26
            boolean r4 = r8.f9437z0     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L2a
        L26:
            r8.f9423k0 = r3     // Catch: java.lang.Throwable -> L17
            r8.f9437z0 = r5     // Catch: java.lang.Throwable -> L17
        L2a:
            r8.w0()     // Catch: java.lang.Throwable -> L17
        L2d:
            x3.r0 r4 = r0.f9348q     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L44
            x3.j0 r6 = r4.U     // Catch: java.lang.Throwable -> L17
            x3.p0 r4 = r4.f9384f0     // Catch: java.lang.Throwable -> L17
            x3.p0 r7 = x3.p0.R     // Catch: java.lang.Throwable -> L17
            if (r4 != r7) goto L44
            x3.f0 r4 = r6.f9333a     // Catch: java.lang.Throwable -> L17
            boolean r4 = x3.l.q(r4)     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L42
            goto L44
        L42:
            r6.f9335c = r3     // Catch: java.lang.Throwable -> L17
        L44:
            x3.r0 r4 = r0.f9348q     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L87
            boolean r4 = r4.s0()     // Catch: java.lang.Throwable -> L17
            if (r4 != r3) goto L87
            x3.c1 r3 = r0.a()     // Catch: java.lang.Throwable -> L17
            x3.c1 r3 = r3.f9266f0     // Catch: java.lang.Throwable -> L17
            if (r3 == 0) goto L5a
            v3.k0 r3 = r3.f9363a0     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L64
        L5a:
            x3.m1 r3 = x3.i0.a(r2)     // Catch: java.lang.Throwable -> L17
            y3.t r3 = (y3.t) r3     // Catch: java.lang.Throwable -> L17
            v3.b1 r3 = r3.getPlacementScope()     // Catch: java.lang.Throwable -> L17
        L64:
            x3.r0 r4 = r0.f9348q     // Catch: java.lang.Throwable -> L17
            s8.j.c(r4)     // Catch: java.lang.Throwable -> L17
            x3.f0 r2 = r2.u()     // Catch: java.lang.Throwable -> L17
            if (r2 == 0) goto L73
            x3.j0 r2 = r2.f9312w0     // Catch: java.lang.Throwable -> L17
            r2.f9339h = r5     // Catch: java.lang.Throwable -> L17
        L73:
            r2 = 2147483647(0x7fffffff, float:NaN)
            r4.X = r2     // Catch: java.lang.Throwable -> L17
            r2 = 32
            long r5 = r9 >> r2
            int r2 = (int) r5     // Catch: java.lang.Throwable -> L17
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r9
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L17
            v3.b1.h(r3, r4, r2, r5)     // Catch: java.lang.Throwable -> L17
        L87:
            x3.r0 r0 = r0.f9348q     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L94
            boolean r0 = r0.f9379a0     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L94
            java.lang.String r0 = "Error: Placement happened before lookahead."
            u3.a.b(r0)     // Catch: java.lang.Throwable -> L17
        L94:
            r8.D0(r9, r11, r12)     // Catch: java.lang.Throwable -> L17
            return
        L98:
            r1.a0(r8)
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.v0.o0(long, float, r8.c):void");
    }

    @Override // x3.a
    public final s q() {
        return this.U.f9333a.v0.f9444c;
    }

    @Override // x3.a
    public final void requestLayout() {
        this.U.f9333a.W(false);
    }

    public final List s0() {
        j0 j0Var = this.U;
        j0Var.f9333a.h0();
        boolean z3 = this.f9427o0;
        m2.e eVar = this.f9426n0;
        if (!z3) {
            return eVar.f();
        }
        f0 f0Var = j0Var.f9333a;
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            if (eVar.R <= i11) {
                eVar.b(f0Var2.f9312w0.f9347p);
            } else {
                v0 v0Var = f0Var2.f9312w0.f9347p;
                Object[] objArr2 = eVar.P;
                Object obj = objArr2[i11];
                objArr2[i11] = v0Var;
            }
        }
        eVar.l(((m2.e) ((m2.b) f0Var.n()).Q).R, eVar.R);
        this.f9427o0 = false;
        return eVar.f();
    }

    public final void u0() {
        boolean z3 = this.f9420h0;
        this.f9420h0 = true;
        j0 j0Var = this.U;
        f0 f0Var = j0Var.f9333a;
        z0 z0Var = f0Var.v0;
        if (!z3) {
            z0Var.f9444c.i1();
            ((y3.t) i0.a(f0Var)).getRectManager().e(j0Var.f9333a, true);
            if (f0Var.q()) {
                f0.X(f0Var, true, 6);
            } else if (f0Var.f9312w0.e) {
                f0.V(f0Var, true, 6);
            }
        }
        c1 c1Var = z0Var.f9444c.f9265e0;
        for (c1 c1Var2 = z0Var.f9445d; !s8.j.b(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.f9265e0) {
            if (c1Var2.f9285z0) {
                c1Var2.e1();
            }
        }
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            if (f0Var2.v() != Integer.MAX_VALUE) {
                f0Var2.f9312w0.f9347p.u0();
                f0.Y(f0Var2);
            }
        }
    }

    public final void v0() {
        if (this.f9420h0) {
            this.f9420h0 = false;
            j0 j0Var = this.U;
            f0 f0Var = j0Var.f9333a;
            f0 f0Var2 = j0Var.f9333a;
            ((y3.t) i0.a(f0Var)).getRectManager().g(f0Var2);
            z0 z0Var = f0Var2.v0;
            c1 c1Var = z0Var.f9444c.f9265e0;
            for (c1 c1Var2 = z0Var.f9445d; !s8.j.b(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.f9265e0) {
                c1Var2.k1();
                c1Var2.p1();
            }
            m2.e y5 = f0Var2.y();
            Object[] objArr = y5.P;
            int i10 = y5.R;
            for (int i11 = 0; i11 < i10; i11++) {
                ((f0) objArr[i11]).f9312w0.f9347p.v0();
            }
        }
    }

    @Override // x3.a
    public final a w() {
        j0 j0Var;
        f0 u10 = this.U.f9333a.u();
        if (u10 != null && (j0Var = u10.f9312w0) != null) {
            return j0Var.f9347p;
        }
        return null;
    }

    public final void w0() {
        j0 j0Var = this.U;
        if (j0Var.f9343l > 0) {
            m2.e y5 = j0Var.f9333a.y();
            Object[] objArr = y5.P;
            int i10 = y5.R;
            for (int i11 = 0; i11 < i10; i11++) {
                f0 f0Var = (f0) objArr[i11];
                j0 j0Var2 = f0Var.f9312w0;
                boolean z3 = j0Var2.f9341j;
                v0 v0Var = j0Var2.f9347p;
                if ((z3 || j0Var2.f9342k) && !v0Var.f9423k0) {
                    f0Var.W(false);
                }
                v0Var.w0();
            }
        }
    }

    @Override // x3.a
    public final void y() {
        this.f9428p0 = true;
        g0 g0Var = this.f9425m0;
        g0Var.h();
        boolean z3 = this.f9423k0;
        j0 j0Var = this.U;
        if (z3) {
            m2.e y5 = j0Var.f9333a.y();
            Object[] objArr = y5.P;
            int i10 = y5.R;
            for (int i11 = 0; i11 < i10; i11++) {
                f0 f0Var = (f0) objArr[i11];
                if (f0Var.q() && f0Var.r() == d0.P && f0.Q(f0Var)) {
                    f0.X(j0Var.f9333a, false, 7);
                }
            }
        }
        if (this.f9424l0 || (!this.f9414b0 && !q().Z && this.f9423k0)) {
            this.f9423k0 = false;
            b0 b0Var = j0Var.f9336d;
            j0Var.f9336d = b0.R;
            j0Var.g(false);
            f0 f0Var2 = j0Var.f9333a;
            o1 snapshotObserver = ((y3.t) i0.a(f0Var2)).getSnapshotObserver();
            snapshotObserver.f9372a.c(f0Var2, snapshotObserver.e, this.f9431s0);
            j0Var.f9336d = b0Var;
            this.f9424l0 = false;
        }
        if (g0Var.f9326d) {
            g0Var.e = true;
        }
        if (g0Var.f9324b && g0Var.e()) {
            g0Var.g();
        }
        this.f9428p0 = false;
    }

    public final void y0() {
        d0 d0Var;
        j0 j0Var = this.U;
        f0.X(j0Var.f9333a, false, 7);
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
