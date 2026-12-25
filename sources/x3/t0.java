package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f9400a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9402c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9403d;

    /* renamed from: i, reason: collision with root package name */
    public u4.a f9407i;

    /* renamed from: b, reason: collision with root package name */
    public final v2.h f9401b = new v2.h(1);
    public final j1 e = new j1(0);

    /* renamed from: f, reason: collision with root package name */
    public final m2.e f9404f = new m2.e(new f0[16]);

    /* renamed from: g, reason: collision with root package name */
    public final long f9405g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final m2.e f9406h = new m2.e(new s0[16]);

    public t0(f0 f0Var) {
        this.f9400a = f0Var;
    }

    public static boolean b(f0 f0Var, u4.a aVar) {
        u4.a aVar2;
        boolean E0;
        f0 f0Var2 = f0Var.X;
        j0 j0Var = f0Var.f9312w0;
        if (f0Var2 == null) {
            return false;
        }
        if (aVar != null) {
            if (f0Var2 != null) {
                r0 r0Var = j0Var.f9348q;
                s8.j.c(r0Var);
                E0 = r0Var.E0(aVar.f8670a);
            }
            E0 = false;
        } else {
            r0 r0Var2 = j0Var.f9348q;
            if (r0Var2 != null) {
                aVar2 = r0Var2.f9381c0;
            } else {
                aVar2 = null;
            }
            if (aVar2 != null && f0Var2 != null) {
                s8.j.c(r0Var2);
                E0 = r0Var2.E0(aVar2.f8670a);
            }
            E0 = false;
        }
        f0 u10 = f0Var.u();
        if (E0 && u10 != null) {
            if (u10.X == null) {
                f0.X(u10, false, 3);
                return E0;
            }
            if (f0Var.s() == d0.P) {
                f0.V(u10, false, 3);
                return E0;
            }
            if (f0Var.s() == d0.Q) {
                u10.U(false);
            }
        }
        return E0;
    }

    public static boolean c(f0 f0Var, u4.a aVar) {
        boolean Q;
        if (aVar != null) {
            Q = f0Var.P(aVar);
        } else {
            Q = f0.Q(f0Var);
        }
        f0 u10 = f0Var.u();
        if (Q && u10 != null) {
            if (f0Var.r() == d0.P) {
                f0.X(u10, false, 3);
                return Q;
            }
            if (f0Var.r() == d0.Q) {
                u10.W(false);
            }
        }
        return Q;
    }

    public static boolean h(f0 f0Var) {
        r0 r0Var;
        g0 g0Var;
        if (f0Var.f9312w0.e) {
            if (f0Var.s() != d0.R || ((r0Var = f0Var.f9312w0.f9348q) != null && (g0Var = r0Var.f9385g0) != null && g0Var.e())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean i(f0 f0Var) {
        b0 b0Var;
        if (!f0Var.q()) {
            return false;
        }
        do {
            if (f0Var.r() == d0.R && !f0Var.f9312w0.f9347p.f9425m0.e()) {
                f0 u10 = f0Var.u();
                if (u10 != null) {
                    b0Var = u10.f9312w0.f9336d;
                } else {
                    b0Var = null;
                }
                if (b0Var != b0.P) {
                    return false;
                }
            }
            f0Var = f0Var.u();
            if (f0Var == null) {
                return false;
            }
        } while (!f0Var.I());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r3 < r7) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r7) {
        /*
            r6 = this;
            r0 = 1
            x3.j1 r1 = r6.e
            if (r7 == 0) goto L17
            java.lang.Object r7 = r1.f9349a
            m2.e r7 = (m2.e) r7
            x3.f0 r6 = r6.f9400a
            int r2 = r6.F0
            if (r2 <= 0) goto L17
            r7.g()
            r7.b(r6)
            r6.E0 = r0
        L17:
            java.lang.Object r6 = r1.f9349a
            m2.e r6 = (m2.e) r6
            int r7 = r6.R
            if (r7 == 0) goto L62
            x3.i1 r2 = x3.i1.Q
            java.lang.Object[] r3 = r6.P
            r4 = 0
            d8.l.o0(r3, r2, r4, r7)
            int r7 = r6.R
            java.lang.Object r2 = r1.f9350b
            x3.f0[] r2 = (x3.f0[]) r2
            if (r2 == 0) goto L32
            int r3 = r2.length
            if (r3 >= r7) goto L3a
        L32:
            r2 = 16
            int r2 = java.lang.Math.max(r2, r7)
            x3.f0[] r2 = new x3.f0[r2]
        L3a:
            r3 = 0
            r1.f9350b = r3
        L3d:
            if (r4 >= r7) goto L48
            java.lang.Object[] r5 = r6.P
            r5 = r5[r4]
            r2[r4] = r5
            int r4 = r4 + 1
            goto L3d
        L48:
            r6.g()
            int r7 = r7 - r0
        L4c:
            r6 = -1
            if (r6 >= r7) goto L60
            r6 = r2[r7]
            s8.j.c(r6)
            boolean r0 = r6.E0
            if (r0 == 0) goto L5b
            x3.j1.c(r6)
        L5b:
            r2[r7] = r3
            int r7 = r7 + (-1)
            goto L4c
        L60:
            r1.f9350b = r2
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.t0.a(boolean):void");
    }

    public final void d() {
        m2.e eVar = this.f9406h;
        int i10 = eVar.R;
        if (i10 != 0) {
            Object[] objArr = eVar.P;
            for (int i11 = 0; i11 < i10; i11++) {
                s0 s0Var = (s0) objArr[i11];
                f0 f0Var = s0Var.f9396a;
                boolean z3 = s0Var.f9398c;
                f0 f0Var2 = s0Var.f9396a;
                if (f0Var.H()) {
                    if (!s0Var.f9397b) {
                        f0.X(f0Var2, z3, 2);
                    } else {
                        f0.V(f0Var2, z3, 2);
                    }
                }
            }
            eVar.g();
        }
    }

    public final void e(f0 f0Var) {
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            if (s8.j.b(f0Var2.J(), Boolean.TRUE) && !f0Var2.G0) {
                if (this.f9401b.b(f0Var2)) {
                    f0Var2.K();
                }
                e(f0Var2);
            }
        }
    }

    public final void f(f0 f0Var, boolean z3) {
        boolean q8;
        if (!this.f9402c) {
            u3.a.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z3) {
            q8 = f0Var.f9312w0.e;
        } else {
            q8 = f0Var.q();
        }
        if (q8) {
            u3.a.a("node not yet measured");
        }
        g(f0Var, z3);
    }

    public final void g(f0 f0Var, boolean z3) {
        boolean q8;
        r0 r0Var;
        g0 g0Var;
        boolean q10;
        boolean q11;
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            if ((!z3 && (f0Var2.r() == d0.P || f0Var2.f9312w0.f9347p.f9425m0.e())) || (z3 && (f0Var2.s() == d0.P || ((r0Var = f0Var2.f9312w0.f9348q) != null && (g0Var = r0Var.f9385g0) != null && g0Var.e())))) {
                boolean q12 = l.q(f0Var2);
                j0 j0Var = f0Var2.f9312w0;
                if (q12 && !z3) {
                    if (j0Var.e && this.f9401b.b(f0Var2)) {
                        m(f0Var2, true, false);
                    } else {
                        f(f0Var2, true);
                    }
                }
                if (z3) {
                    q10 = j0Var.e;
                } else {
                    q10 = f0Var2.q();
                }
                if (q10) {
                    m(f0Var2, z3, false);
                }
                if (z3) {
                    q11 = j0Var.e;
                } else {
                    q11 = f0Var2.q();
                }
                if (!q11) {
                    g(f0Var2, z3);
                }
            }
        }
        if (z3) {
            q8 = f0Var.f9312w0.e;
        } else {
            q8 = f0Var.q();
        }
        if (q8) {
            m(f0Var, z3, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean j(y3.p pVar) {
        boolean z3;
        y2.q qVar;
        y2.q qVar2;
        boolean z10;
        f0 f0Var;
        boolean z11;
        v2.h hVar = this.f9401b;
        f0 f0Var2 = this.f9400a;
        if (!f0Var2.H()) {
            u3.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!f0Var2.I()) {
            u3.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f9402c) {
            u3.a.a("performMeasureAndLayout called during measure layout");
        }
        boolean z12 = false;
        if (this.f9407i != null) {
            this.f9402c = true;
            this.f9403d = true;
            try {
                boolean d10 = hVar.d();
                s.r0 r0Var = (s.r0) hVar.Q;
                if (d10) {
                    z3 = false;
                    while (true) {
                        s.r0 r0Var2 = (s.r0) hVar.S;
                        s.r0 r0Var3 = (s.r0) hVar.R;
                        if (!((w1) r0Var.Q).isEmpty()) {
                            f0Var = (f0) ((w1) r0Var.Q).first();
                            r0Var.H(f0Var);
                            if (f0Var.X != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z10 = false;
                        } else if (!((w1) r0Var3.Q).isEmpty()) {
                            f0Var = (f0) ((w1) r0Var3.Q).first();
                            r0Var3.H(f0Var);
                            if (f0Var.X != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z10 = true;
                        } else {
                            if (((w1) r0Var2.Q).isEmpty()) {
                                break;
                            }
                            f0 f0Var3 = (f0) ((w1) r0Var2.Q).first();
                            r0Var2.H(f0Var3);
                            z10 = true;
                            f0Var = f0Var3;
                            z11 = false;
                        }
                        boolean m10 = m(f0Var, z11, z10);
                        if (!z10) {
                            if (f0Var.f9312w0.f9337f) {
                                hVar.a(f0Var, t.Q);
                            }
                            if (f0Var.p()) {
                                hVar.a(f0Var, t.S);
                            }
                        }
                        if (f0Var == f0Var2 && m10) {
                            z3 = true;
                        }
                    }
                    if (pVar != null) {
                        pVar.a();
                    }
                } else {
                    z3 = false;
                }
            } finally {
            }
        } else {
            z3 = false;
        }
        m2.e eVar = this.f9404f;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        int i11 = 0;
        while (i11 < i10) {
            z0 z0Var = ((f0) objArr[i11]).v0;
            s sVar = z0Var.f9444c;
            boolean g5 = d1.g(4194304);
            if (g5) {
                qVar = sVar.G0;
            } else {
                qVar = sVar.G0.T;
                if (qVar == null) {
                    i11++;
                    z12 = false;
                }
            }
            f3.l0 l0Var = c1.B0;
            y2.q Z0 = sVar.Z0(g5);
            while (Z0 != null && (Z0.S & 4194304) != 0) {
                if ((Z0.R & 4194304) != 0) {
                    k kVar = Z0;
                    m2.e eVar2 = null;
                    while (kVar != 0) {
                        if (kVar instanceof v) {
                            ((v) kVar).w0(z0Var.f9444c);
                        } else if ((kVar.R & 4194304) != 0 && (kVar instanceof k)) {
                            y2.q qVar3 = kVar.f9352e0;
                            ?? r15 = z12;
                            qVar2 = kVar;
                            eVar2 = eVar2;
                            while (qVar3 != null) {
                                if ((qVar3.R & 4194304) != 0) {
                                    r15++;
                                    eVar2 = eVar2;
                                    if (r15 == 1) {
                                        qVar2 = qVar3;
                                    } else {
                                        if (eVar2 == null) {
                                            eVar2 = new m2.e(new y2.q[16]);
                                        }
                                        if (qVar2 != null) {
                                            eVar2.b(qVar2);
                                            qVar2 = null;
                                        }
                                        eVar2.b(qVar3);
                                    }
                                }
                                qVar3 = qVar3.U;
                                qVar2 = qVar2;
                                eVar2 = eVar2;
                                r15 = r15;
                            }
                            if (r15 == 1) {
                                z12 = false;
                                kVar = qVar2;
                                eVar2 = eVar2;
                            }
                        }
                        qVar2 = l.e(eVar2);
                        z12 = false;
                        kVar = qVar2;
                        eVar2 = eVar2;
                    }
                }
                if (Z0 != qVar) {
                    Z0 = Z0.U;
                    z12 = false;
                }
            }
            i11++;
            z12 = false;
        }
        eVar.g();
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, x3.f0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void k(f0 f0Var, long j7) {
        y2.q qVar;
        if (f0Var.G0) {
            return;
        }
        f0 f0Var2 = this.f9400a;
        if (f0Var.equals(f0Var2)) {
            u3.a.a("measureAndLayout called on root");
        }
        if (!f0Var2.H()) {
            u3.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!f0Var2.I()) {
            u3.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f9402c) {
            u3.a.a("performMeasureAndLayout called during measure layout");
        }
        if (this.f9407i != null) {
            this.f9402c = true;
            this.f9403d = false;
            try {
                v2.h hVar = this.f9401b;
                ((s.r0) hVar.Q).H(f0Var);
                ((s.r0) hVar.R).H(f0Var);
                ((s.r0) hVar.S).H(f0Var);
                if ((b(f0Var, new u4.a(j7)) || f0Var.f9312w0.f9337f) && s8.j.b(f0Var.J(), Boolean.TRUE)) {
                    f0Var.K();
                }
                e(f0Var);
                c(f0Var, new u4.a(j7));
                if (f0Var.p() && f0Var.I()) {
                    f0Var.T();
                    j1 j1Var = this.e;
                    j1Var.getClass();
                    if (f0Var.F0 > 0) {
                        ((m2.e) j1Var.f9349a).b(f0Var);
                        f0Var.E0 = true;
                    }
                }
                d();
            } finally {
            }
        }
        m2.e eVar = this.f9404f;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            z0 z0Var = ((f0) objArr[i11]).v0;
            s sVar = z0Var.f9444c;
            boolean g5 = d1.g(4194304);
            if (g5) {
                qVar = sVar.G0;
            } else {
                qVar = sVar.G0.T;
                if (qVar == null) {
                }
            }
            f3.l0 l0Var = c1.B0;
            for (y2.q Z0 = sVar.Z0(g5); Z0 != null && (Z0.S & 4194304) != 0; Z0 = Z0.U) {
                if ((Z0.R & 4194304) != 0) {
                    k kVar = Z0;
                    ?? r82 = 0;
                    while (kVar != 0) {
                        if (kVar instanceof v) {
                            ((v) kVar).w0(z0Var.f9444c);
                        } else if ((kVar.R & 4194304) != 0 && (kVar instanceof k)) {
                            y2.q qVar2 = kVar.f9352e0;
                            int i12 = 0;
                            kVar = kVar;
                            r82 = r82;
                            while (qVar2 != null) {
                                if ((qVar2.R & 4194304) != 0) {
                                    i12++;
                                    r82 = r82;
                                    if (i12 == 1) {
                                        kVar = qVar2;
                                    } else {
                                        if (r82 == 0) {
                                            r82 = new m2.e(new y2.q[16]);
                                        }
                                        if (kVar != 0) {
                                            r82.b(kVar);
                                            kVar = 0;
                                        }
                                        r82.b(qVar2);
                                    }
                                }
                                qVar2 = qVar2.U;
                                kVar = kVar;
                                r82 = r82;
                            }
                            if (i12 == 1) {
                            }
                        }
                        kVar = l.e(r82);
                    }
                }
                if (Z0 != qVar) {
                }
            }
        }
        eVar.g();
    }

    public final void l() {
        v2.h hVar = this.f9401b;
        if (hVar.d()) {
            f0 f0Var = this.f9400a;
            if (!f0Var.H()) {
                u3.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!f0Var.I()) {
                u3.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f9402c) {
                u3.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.f9407i != null) {
                this.f9402c = true;
                this.f9403d = false;
                try {
                    if (!((w1) ((s.r0) hVar.S).Q).isEmpty() && !((w1) ((s.r0) hVar.Q).Q).isEmpty()) {
                        if (f0Var.X != null) {
                            o(f0Var, true);
                        } else {
                            n(f0Var);
                        }
                    }
                    o(f0Var, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        this.f9402c = false;
                        this.f9403d = false;
                    }
                }
            }
        }
    }

    public final boolean m(f0 f0Var, boolean z3, boolean z10) {
        u4.a aVar;
        boolean z11;
        v3.b1 placementScope;
        s sVar;
        f0 u10;
        r0 r0Var;
        g0 g0Var;
        boolean z12 = f0Var.G0;
        j0 j0Var = f0Var.f9312w0;
        boolean z13 = false;
        if (z12 || (!f0Var.I() && !j0Var.f9347p.f9421i0 && !i(f0Var) && !s8.j.b(f0Var.J(), Boolean.TRUE) && !h(f0Var) && !j0Var.f9347p.f9425m0.e() && ((r0Var = j0Var.f9348q) == null || (g0Var = r0Var.f9385g0) == null || !g0Var.e()))) {
            return false;
        }
        f0 f0Var2 = this.f9400a;
        if (f0Var == f0Var2) {
            aVar = this.f9407i;
            s8.j.c(aVar);
        } else {
            aVar = null;
        }
        if (z3) {
            if (j0Var.e) {
                z13 = b(f0Var, aVar);
            }
            if (z10 && ((z13 || j0Var.f9337f) && s8.j.b(f0Var.J(), Boolean.TRUE))) {
                f0Var.K();
            }
        } else {
            if (f0Var.q()) {
                z11 = c(f0Var, aVar);
            } else {
                z11 = false;
            }
            if (z10 && f0Var.p() && (f0Var == f0Var2 || ((u10 = f0Var.u()) != null && u10.I() && j0Var.f9347p.f9421i0))) {
                if (f0Var == f0Var2) {
                    if (f0Var.f9309s0 == d0.R) {
                        f0Var.d();
                    }
                    f0 u11 = f0Var.u();
                    if (u11 == null || (sVar = u11.v0.f9444c) == null || (placementScope = sVar.f9363a0) == null) {
                        placementScope = ((y3.t) i0.a(f0Var)).getPlacementScope();
                    }
                    v3.b1.l(placementScope, j0Var.f9347p, 0, 0);
                } else {
                    f0Var.T();
                }
                j1 j1Var = this.e;
                j1Var.getClass();
                if (f0Var.F0 > 0) {
                    ((m2.e) j1Var.f9349a).b(f0Var);
                    f0Var.E0 = true;
                }
            }
            z13 = z11;
        }
        d();
        return z13;
    }

    public final void n(f0 f0Var) {
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            if (f0Var2.r() == d0.P || f0Var2.f9312w0.f9347p.f9425m0.e()) {
                if (l.q(f0Var2)) {
                    o(f0Var2, true);
                } else {
                    n(f0Var2);
                }
            }
        }
    }

    public final void o(f0 f0Var, boolean z3) {
        u4.a aVar;
        if (f0Var.G0) {
            return;
        }
        if (f0Var == this.f9400a) {
            aVar = this.f9407i;
            s8.j.c(aVar);
        } else {
            aVar = null;
        }
        if (z3) {
            b(f0Var, aVar);
        } else {
            c(f0Var, aVar);
        }
    }

    public final boolean p(f0 f0Var, boolean z3) {
        int ordinal = f0Var.f9312w0.f9336d.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal != 2 && ordinal != 3) {
                if (ordinal == 4) {
                    if (!f0Var.q() || z3) {
                        f0Var.f9312w0.f9347p.f9422j0 = true;
                        if (!f0Var.G0 && (f0Var.I() || i(f0Var))) {
                            f0 u10 = f0Var.u();
                            if (u10 == null || !u10.q()) {
                                this.f9401b.a(f0Var, t.R);
                            }
                            if (!this.f9403d) {
                                return true;
                            }
                        }
                    }
                } else {
                    throw new RuntimeException();
                }
            } else {
                this.f9406h.b(new s0(f0Var, false, z3));
            }
        }
        return false;
    }

    public final void q(long j7) {
        boolean b10;
        t tVar;
        u4.a aVar = this.f9407i;
        if (aVar == null) {
            b10 = false;
        } else {
            b10 = u4.a.b(aVar.f8670a, j7);
        }
        if (!b10) {
            if (this.f9402c) {
                u3.a.a("updateRootConstraints called while measuring");
            }
            this.f9407i = new u4.a(j7);
            f0 f0Var = this.f9400a;
            f0 f0Var2 = f0Var.X;
            j0 j0Var = f0Var.f9312w0;
            if (f0Var2 != null) {
                j0Var.e = true;
            }
            j0Var.f9347p.f9422j0 = true;
            if (f0Var2 != null) {
                tVar = t.P;
            } else {
                tVar = t.R;
            }
            this.f9401b.a(f0Var, tVar);
        }
    }
}
