package k2;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {
    public int A;
    public int B;
    public boolean C;
    public final q D;
    public final ArrayList E;
    public boolean F;
    public f2 G;
    public g2 H;
    public j2 I;
    public boolean J;
    public o1 K;
    public l2.a L;
    public final l2.b M;
    public a N;
    public l2.c O;
    public b1.z P;
    public final x2.d Q;
    public final h8.h R;
    public boolean S;
    public long T;
    public y U;

    /* renamed from: a, reason: collision with root package name */
    public final x3.b2 f5632a;

    /* renamed from: b, reason: collision with root package name */
    public final w f5633b;

    /* renamed from: c, reason: collision with root package name */
    public final g2 f5634c;

    /* renamed from: d, reason: collision with root package name */
    public final y0.k0 f5635d;
    public final l2.a e;

    /* renamed from: f, reason: collision with root package name */
    public final l2.a f5636f;

    /* renamed from: g, reason: collision with root package name */
    public final h3.c f5637g;

    /* renamed from: h, reason: collision with root package name */
    public final z f5638h;

    /* renamed from: j, reason: collision with root package name */
    public n1 f5640j;

    /* renamed from: k, reason: collision with root package name */
    public int f5641k;

    /* renamed from: l, reason: collision with root package name */
    public int f5642l;

    /* renamed from: m, reason: collision with root package name */
    public int f5643m;

    /* renamed from: o, reason: collision with root package name */
    public int[] f5645o;

    /* renamed from: p, reason: collision with root package name */
    public y0.u f5646p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5647q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5648r;

    /* renamed from: v, reason: collision with root package name */
    public y0.w f5652v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5653w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5655y;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f5639i = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final o0 f5644n = new o0(0, (byte) 0);

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f5649s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final o0 f5650t = new o0(0, (byte) 0);

    /* renamed from: u, reason: collision with root package name */
    public o1 f5651u = s2.h.S;

    /* renamed from: x, reason: collision with root package name */
    public final o0 f5654x = new o0(0, (byte) 0);

    /* renamed from: z, reason: collision with root package name */
    public int f5656z = -1;

    public r(x3.b2 b2Var, w wVar, g2 g2Var, y0.k0 k0Var, l2.a aVar, l2.a aVar2, h3.c cVar, z zVar) {
        boolean z3;
        this.f5632a = b2Var;
        this.f5633b = wVar;
        this.f5634c = g2Var;
        this.f5635d = k0Var;
        this.e = aVar;
        this.f5636f = aVar2;
        this.f5637g = cVar;
        this.f5638h = zVar;
        if (!wVar.f() && !wVar.d()) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.C = z3;
        this.D = new q(0, this);
        this.E = new ArrayList();
        f2 c10 = g2Var.c();
        c10.c();
        this.G = c10;
        g2 g2Var2 = new g2();
        if (wVar.f()) {
            g2Var2.b();
        }
        if (wVar.d()) {
            g2Var2.Z = new y0.w();
        }
        this.H = g2Var2;
        j2 d10 = g2Var2.d();
        d10.e(true);
        this.I = d10;
        this.M = new l2.b(this, aVar);
        f2 c11 = this.H.c();
        try {
            a a10 = c11.a(0);
            c11.c();
            this.N = a10;
            this.O = new l2.c();
            this.Q = new x2.d(this);
            h8.h j7 = wVar.j();
            h8.h D = D();
            this.R = j7.G(D == null ? h8.i.P : D);
        } catch (Throwable th) {
            c11.c();
            throw th;
        }
    }

    public static final int S(int i10, int i11, r rVar, boolean z3) {
        boolean z10;
        int i12;
        b2 b2Var;
        Object obj;
        f2 f2Var = rVar.G;
        if (f2Var.j(i10)) {
            int i13 = f2Var.i(i10);
            Object p5 = f2Var.p(i10, f2Var.f5555b);
            if (i13 == 206 && s8.j.b(p5, u.e)) {
                Object h6 = f2Var.h(i10, 0);
                o oVar = null;
                if (h6 instanceof b2) {
                    b2Var = (b2) h6;
                } else {
                    b2Var = null;
                }
                if (b2Var != null) {
                    obj = b2Var.f5540a;
                } else {
                    obj = null;
                }
                if (obj instanceof o) {
                    oVar = (o) obj;
                }
                if (oVar != null) {
                    for (r rVar2 : oVar.P.e) {
                        g2 g2Var = rVar2.f5634c;
                        if (g2Var.Q > 0 && (g2Var.P[1] & 67108864) != 0) {
                            z zVar = rVar2.f5638h;
                            synchronized (zVar.S) {
                                zVar.p();
                                y0.h0 h0Var = zVar.f5720c0;
                                zVar.f5720c0 = f2.e.o();
                                try {
                                    zVar.f5728k0.i0(h0Var);
                                } finally {
                                }
                            }
                            l2.a aVar = new l2.a();
                            rVar2.L = aVar;
                            f2 c10 = rVar2.f5634c.c();
                            try {
                                rVar2.G = c10;
                                l2.b bVar = rVar2.M;
                                l2.a aVar2 = bVar.f6110b;
                                try {
                                    bVar.f6110b = aVar;
                                    rVar2.R(0);
                                    l2.b bVar2 = rVar2.M;
                                    bVar2.b();
                                    if (bVar2.f6111c) {
                                        bVar2.f6110b.f6107h.Z(l2.c0.f6123c);
                                        if (bVar2.f6111c) {
                                            bVar2.d(false);
                                            bVar2.d(false);
                                            bVar2.f6110b.f6107h.Z(l2.m.f6147c);
                                            bVar2.f6111c = false;
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                                c10.c();
                            }
                        }
                        rVar.f5633b.r(rVar2.f5638h);
                    }
                }
                return f2Var.o(i10);
            }
            if (!f2Var.l(i10)) {
                return f2Var.o(i10);
            }
        } else if (f2Var.d(i10)) {
            int i14 = f2Var.f5555b[(i10 * 5) + 3] + i10;
            int i15 = 0;
            for (int i16 = i10 + 1; i16 < i14; i16 += f2Var.f5555b[(i16 * 5) + 3]) {
                boolean l10 = f2Var.l(i16);
                if (l10) {
                    rVar.M.c();
                    l2.b bVar3 = rVar.M;
                    Object n9 = f2Var.n(i16);
                    bVar3.c();
                    bVar3.f6115h.add(n9);
                }
                if (!l10 && !z3) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (l10) {
                    i12 = 0;
                } else {
                    i12 = i11 + i15;
                }
                i15 += S(i16, i12, rVar, z10);
                if (l10) {
                    rVar.M.c();
                    rVar.M.a();
                }
            }
            if (!f2Var.l(i10)) {
                return i15;
            }
        } else if (!f2Var.l(i10)) {
            return f2Var.o(i10);
        }
        return 1;
    }

    public final o1 A() {
        return m();
    }

    public final t1 B() {
        if (this.A == 0) {
            ArrayList arrayList = this.E;
            if (!arrayList.isEmpty()) {
                return (t1) arrayList.get(arrayList.size() - 1);
            }
            return null;
        }
        return null;
    }

    public final boolean C() {
        if (F() && !this.f5653w) {
            t1 B = B();
            if (B == null || (B.f5677b & 4) == 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final x2.d D() {
        if (this.f5633b.k()) {
            return this.Q;
        }
        return null;
    }

    public final boolean E() {
        return this.S;
    }

    public final boolean F() {
        t1 B;
        if (!this.S && !this.f5655y && !this.f5653w && (B = B()) != null && (B.f5677b & 8) == 0) {
            return true;
        }
        return false;
    }

    public final void G(ArrayList arrayList) {
        l2.a aVar = this.f5636f;
        l2.b bVar = this.M;
        l2.a aVar2 = bVar.f6110b;
        try {
            bVar.f6110b = aVar;
            aVar.f6107h.Z(l2.a0.f6108c);
            if (arrayList.size() <= 0) {
                bVar.b();
                bVar.f6110b.f6107h.Z(l2.n.f6148c);
                bVar.f6113f = 0;
            } else {
                c8.j jVar = (c8.j) arrayList.get(0);
                y0 y0Var = (y0) jVar.P;
                y0Var.getClass();
                throw null;
            }
        } finally {
            bVar.f6110b = aVar2;
        }
    }

    public final void H(o1 o1Var, Object obj) {
        boolean z3;
        a0(126665345, null);
        I();
        n0(obj);
        long j7 = this.T;
        try {
            this.T = 126665345;
            if (this.S) {
                j2.z(this.I);
            }
            if (this.S || s8.j.b(this.G.f(), o1Var)) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                O(o1Var);
            }
            X(u.f5684c, 202, o1Var, 0);
            this.K = null;
            this.f5653w = z3;
            throw null;
        } finally {
        }
    }

    public final Object I() {
        boolean z3 = this.S;
        f fVar = m.f5607a;
        if (z3) {
            if (this.f5648r) {
                u.a("A call to createNode(), emitNode() or useNode() expected");
                return fVar;
            }
        } else {
            Object m10 = this.G.m();
            if (!this.f5655y || (m10 instanceof e2)) {
                return m10;
            }
        }
        return fVar;
    }

    public final List J() {
        z zVar;
        w wVar = this.f5633b;
        v h6 = wVar.h();
        if (h6 != null) {
            zVar = (z) h6;
        } else {
            zVar = null;
        }
        if (zVar != null) {
            g2 g2Var = zVar.U;
            f2 c10 = g2Var.c();
            try {
                Integer l10 = f2.a.l(c10, wVar, 0, c10.f5556c);
                if (l10 != null) {
                    c10 = g2Var.c();
                    try {
                        ArrayList O = f2.a.O(c10, l10.intValue(), 0);
                        c10.c();
                        return d8.o.v0(O, zVar.f5728k0.J());
                    } finally {
                    }
                }
            } finally {
            }
        }
        return d8.v.P;
    }

    public final int K(int i10) {
        int q8 = this.G.q(i10) + 1;
        int i11 = 0;
        while (q8 < i10) {
            if (!this.G.k(q8)) {
                i11++;
            }
            q8 += i2.a(q8, this.G.f5555b);
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r10 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(k2.z r9, k2.z r10, java.lang.Integer r11, java.util.List r12, r8.a r13) {
        /*
            r8 = this;
            boolean r0 = r8.F
            int r1 = r8.f5641k
            r2 = 1
            r8.F = r2     // Catch: java.lang.Throwable -> L24
            r2 = 0
            r8.f5641k = r2     // Catch: java.lang.Throwable -> L24
            int r3 = r12.size()     // Catch: java.lang.Throwable -> L24
            r4 = r2
        Lf:
            r5 = 0
            if (r4 >= r3) goto L2c
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L24
            c8.j r6 = (c8.j) r6     // Catch: java.lang.Throwable -> L24
            java.lang.Object r7 = r6.P     // Catch: java.lang.Throwable -> L24
            k2.t1 r7 = (k2.t1) r7     // Catch: java.lang.Throwable -> L24
            java.lang.Object r6 = r6.Q     // Catch: java.lang.Throwable -> L24
            if (r6 == 0) goto L26
            r8.h0(r7, r6)     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r9 = move-exception
            goto L62
        L26:
            r8.h0(r7, r5)     // Catch: java.lang.Throwable -> L24
        L29:
            int r4 = r4 + 1
            goto Lf
        L2c:
            if (r9 == 0) goto L59
            if (r11 == 0) goto L35
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L24
            goto L36
        L35:
            r11 = -1
        L36:
            if (r10 == 0) goto L53
            boolean r12 = r10.equals(r9)     // Catch: java.lang.Throwable -> L24
            if (r12 != 0) goto L53
            if (r11 < 0) goto L53
            r9.f5724g0 = r10     // Catch: java.lang.Throwable -> L24
            r9.f5725h0 = r11     // Catch: java.lang.Throwable -> L24
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L4d
            r9.f5724g0 = r5     // Catch: java.lang.Throwable -> L24
            r9.f5725h0 = r2     // Catch: java.lang.Throwable -> L24
            goto L57
        L4d:
            r10 = move-exception
            r9.f5724g0 = r5     // Catch: java.lang.Throwable -> L24
            r9.f5725h0 = r2     // Catch: java.lang.Throwable -> L24
            throw r10     // Catch: java.lang.Throwable -> L24
        L53:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L24
        L57:
            if (r10 != 0) goto L5d
        L59:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L24
        L5d:
            r8.F = r0
            r8.f5641k = r1
            return r10
        L62:
            r8.F = r0
            r8.f5641k = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.r.L(k2.z, k2.z, java.lang.Integer, java.util.List, r8.a):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (r3.f5626b < r5) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M() {
        /*
            Method dump skipped, instructions count: 861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.r.M():void");
    }

    public final void N() {
        int i10;
        R(this.G.f5559g);
        l2.b bVar = this.M;
        bVar.d(false);
        o0 o0Var = bVar.f6112d;
        r rVar = bVar.f6109a;
        f2 f2Var = rVar.G;
        if (f2Var.f5556c > 0 && o0Var.b(-2) != (i10 = f2Var.f5561i)) {
            if (!bVar.f6111c && bVar.e) {
                bVar.d(false);
                bVar.f6110b.f6107h.Z(l2.q.f6151c);
                bVar.f6111c = true;
            }
            if (i10 > 0) {
                a a10 = f2Var.a(i10);
                o0Var.d(i10);
                bVar.d(false);
                l2.l0 l0Var = bVar.f6110b.f6107h;
                l0Var.Z(l2.p.f6150c);
                f2.b.C(l0Var, 0, a10);
                bVar.f6111c = true;
            }
        }
        bVar.f6110b.f6107h.Z(l2.y.f6162c);
        int i11 = bVar.f6113f;
        f2 f2Var2 = rVar.G;
        bVar.f6113f = f2Var2.f5555b[(f2Var2.f5559g * 5) + 3] + i11;
    }

    public final void O(o1 o1Var) {
        y0.w wVar = this.f5652v;
        if (wVar == null) {
            wVar = new y0.w();
            this.f5652v = wVar;
        }
        wVar.i(this.G.f5559g, o1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P(int r7, int r8, int r9) {
        /*
            r6 = this;
            k2.f2 r0 = r6.G
            if (r7 != r8) goto L5
            goto L1a
        L5:
            if (r7 == r9) goto L6b
            if (r8 != r9) goto Lb
            goto L6b
        Lb:
            int r1 = r0.q(r7)
            if (r1 != r8) goto L14
            r9 = r8
            goto L6b
        L14:
            int r1 = r0.q(r8)
            if (r1 != r7) goto L1c
        L1a:
            r9 = r7
            goto L6b
        L1c:
            int r1 = r0.q(r7)
            int r2 = r0.q(r8)
            if (r1 != r2) goto L2b
            int r9 = r0.q(r7)
            goto L6b
        L2b:
            r1 = 0
            r2 = r7
            r3 = r1
        L2e:
            if (r2 <= 0) goto L39
            if (r2 == r9) goto L39
            int r2 = r0.q(r2)
            int r3 = r3 + 1
            goto L2e
        L39:
            r2 = r8
            r4 = r1
        L3b:
            if (r2 <= 0) goto L46
            if (r2 == r9) goto L46
            int r2 = r0.q(r2)
            int r4 = r4 + 1
            goto L3b
        L46:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4a:
            if (r2 >= r9) goto L53
            int r5 = r0.q(r5)
            int r2 = r2 + 1
            goto L4a
        L53:
            int r4 = r4 - r3
            r9 = r8
        L55:
            if (r1 >= r4) goto L5e
            int r9 = r0.q(r9)
            int r1 = r1 + 1
            goto L55
        L5e:
            r1 = r9
            r9 = r5
        L60:
            if (r9 == r1) goto L6b
            int r9 = r0.q(r9)
            int r1 = r0.q(r1)
            goto L60
        L6b:
            if (r7 <= 0) goto L7f
            if (r7 == r9) goto L7f
            boolean r1 = r0.l(r7)
            if (r1 == 0) goto L7a
            l2.b r1 = r6.M
            r1.a()
        L7a:
            int r7 = r0.q(r7)
            goto L6b
        L7f:
            r6.p(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.r.P(int, int, int):void");
    }

    public final Object Q() {
        boolean z3 = this.S;
        f fVar = m.f5607a;
        if (z3) {
            if (this.f5648r) {
                u.a("A call to createNode(), emitNode() or useNode() expected");
                return fVar;
            }
        } else {
            Object m10 = this.G.m();
            if (!this.f5655y || (m10 instanceof e2)) {
                if (m10 instanceof b2) {
                    return ((b2) m10).f5540a;
                }
                return m10;
            }
        }
        return fVar;
    }

    public final void R(int i10) {
        boolean l10 = this.G.l(i10);
        l2.b bVar = this.M;
        if (l10) {
            bVar.c();
            Object n9 = this.G.n(i10);
            bVar.c();
            bVar.f6115h.add(n9);
        }
        S(i10, 0, this, l10);
        bVar.c();
        if (l10) {
            bVar.a();
        }
    }

    public final boolean T(int i10, boolean z3) {
        if ((i10 & 1) == 0 && (this.S || this.f5655y)) {
            b1.z zVar = this.P;
            if (zVar != null && B() != null) {
                zVar.getClass();
            }
        } else if (!z3 && F()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.r.U():void");
    }

    public final void V() {
        int i10;
        f2 f2Var = this.G;
        int i11 = f2Var.f5561i;
        if (i11 >= 0) {
            i10 = f2Var.f5555b[(i11 * 5) + 1] & 67108863;
        } else {
            i10 = 0;
        }
        this.f5642l = i10;
        f2Var.t();
    }

    public final void W() {
        if (this.f5642l != 0) {
            u.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (!this.S) {
            t1 B = B();
            if (B != null) {
                int i10 = B.f5677b;
                if ((i10 & 128) == 0) {
                    B.f5677b = i10 | 16;
                }
            }
            if (this.f5649s.isEmpty()) {
                V();
            } else {
                M();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(java.lang.Object r29, int r30, java.lang.Object r31, int r32) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.r.X(java.lang.Object, int, java.lang.Object, int):void");
    }

    public final void Y() {
        X(null, -127, null, 0);
    }

    public final void Z(int i10, c1 c1Var) {
        X(c1Var, i10, null, 0);
    }

    public final void a() {
        j();
        this.f5639i.clear();
        this.f5644n.f5617b = 0;
        this.f5650t.f5617b = 0;
        this.f5654x.f5617b = 0;
        this.f5652v = null;
        l2.c cVar = this.O;
        cVar.f6122i.V();
        cVar.f6121h.V();
        this.T = 0;
        this.A = 0;
        this.f5648r = false;
        this.S = false;
        this.f5655y = false;
        this.F = false;
        this.f5656z = -1;
        f2 f2Var = this.G;
        if (!f2Var.f5558f) {
            f2Var.c();
        }
        if (!this.I.f5589w) {
            y();
        }
    }

    public final void a0(int i10, Object obj) {
        X(obj, i10, null, 0);
    }

    public final void b(Object obj, r8.e eVar) {
        if (this.S) {
            l2.l0 l0Var = this.O.f6121h;
            l0Var.Z(l2.g0.f6131c);
            f2.b.C(l0Var, 0, obj);
            s8.j.d("null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>", eVar);
            s8.w.b(2, eVar);
            f2.b.C(l0Var, 1, eVar);
            return;
        }
        l2.b bVar = this.M;
        bVar.b();
        l2.l0 l0Var2 = bVar.f6110b.f6107h;
        l0Var2.Z(l2.g0.f6131c);
        s8.j.d("null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>", eVar);
        s8.w.b(2, eVar);
        f2.b.D(l0Var2, 0, obj, 1, eVar);
    }

    public final void b0(Object obj, boolean z3) {
        if (z3) {
            f2 f2Var = this.G;
            if (f2Var.f5563k <= 0) {
                if ((f2Var.f5555b[(f2Var.f5559g * 5) + 1] & 1073741824) == 0) {
                    p1.a("Expected a node group");
                }
                f2Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            l2.b bVar = this.M;
            bVar.getClass();
            bVar.d(false);
            l2.l0 l0Var = bVar.f6110b.f6107h;
            l0Var.Z(l2.f0.f6129c);
            f2.b.C(l0Var, 0, obj);
        }
        this.G.u();
    }

    public final boolean c(double d10) {
        Object I = I();
        if ((I instanceof Double) && d10 == ((Number) I).doubleValue()) {
            return false;
        }
        n0(Double.valueOf(d10));
        return true;
    }

    public final void c0(int i10) {
        int i11;
        int i12;
        if (this.f5640j != null) {
            X(null, i10, null, 0);
            return;
        }
        if (this.f5648r) {
            u.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ i10, 3) ^ this.f5643m;
        this.f5643m++;
        f2 f2Var = this.G;
        boolean z3 = this.S;
        f fVar = m.f5607a;
        if (z3) {
            f2Var.f5563k++;
            this.I.Q(i10, fVar, fVar, false);
            x(false, null);
            return;
        }
        if (f2Var.g() == i10 && ((i12 = f2Var.f5559g) >= f2Var.f5560h || (f2Var.f5555b[(i12 * 5) + 1] & 536870912) == 0)) {
            f2Var.u();
            x(false, null);
            return;
        }
        if (f2Var.f5563k <= 0 && (i11 = f2Var.f5559g) != f2Var.f5560h) {
            int i13 = this.f5641k;
            N();
            this.M.e(i13, f2Var.s());
            s.j(this.f5649s, i11, f2Var.f5559g);
        }
        f2Var.f5563k++;
        this.S = true;
        this.K = null;
        if (this.I.f5589w) {
            j2 d10 = this.H.d();
            this.I = d10;
            d10.M();
            this.J = false;
            this.K = null;
        }
        j2 j2Var = this.I;
        j2Var.d();
        int i14 = j2Var.f5586t;
        j2Var.Q(i10, fVar, fVar, false);
        this.N = j2Var.b(i14);
        x(false, null);
    }

    public final boolean d(float f10) {
        Object I = I();
        if ((I instanceof Float) && f10 == ((Number) I).floatValue()) {
            return false;
        }
        n0(Float.valueOf(f10));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final k2.r d0(int r7) {
        /*
            r6 = this;
            r6.c0(r7)
            boolean r7 = r6.S
            h3.c r0 = r6.f5637g
            java.util.ArrayList r1 = r6.E
            k2.z r2 = r6.f5638h
            if (r7 == 0) goto L26
            k2.t1 r7 = new k2.t1
            r7.<init>(r2)
            r1.add(r7)
            r6.n0(r7)
            int r1 = r6.B
            r7.e = r1
            int r1 = r7.f5677b
            r1 = r1 & (-17)
            r7.f5677b = r1
            r0.i()
            return r6
        L26:
            k2.f2 r7 = r6.G
            int r7 = r7.f5561i
            java.util.ArrayList r3 = r6.f5649s
            int r7 = k2.s.r(r3, r7)
            if (r7 < 0) goto L39
            java.lang.Object r7 = r3.remove(r7)
            k2.p0 r7 = (k2.p0) r7
            goto L3a
        L39:
            r7 = 0
        L3a:
            k2.f2 r3 = r6.G
            java.lang.Object r3 = r3.m()
            k2.f r4 = k2.m.f5607a
            boolean r4 = s8.j.b(r3, r4)
            if (r4 == 0) goto L51
            k2.t1 r3 = new k2.t1
            r3.<init>(r2)
            r6.n0(r3)
            goto L58
        L51:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            s8.j.d(r2, r3)
            k2.t1 r3 = (k2.t1) r3
        L58:
            r2 = 0
            r4 = 1
            if (r7 != 0) goto L70
            int r7 = r3.f5677b
            r5 = r7 & 64
            if (r5 == 0) goto L64
            r5 = r4
            goto L65
        L64:
            r5 = r2
        L65:
            if (r5 == 0) goto L6b
            r7 = r7 & (-65)
            r3.f5677b = r7
        L6b:
            if (r5 == 0) goto L6e
            goto L70
        L6e:
            r7 = r2
            goto L71
        L70:
            r7 = r4
        L71:
            int r5 = r3.f5677b
            if (r7 == 0) goto L78
            r7 = r5 | 8
            goto L7a
        L78:
            r7 = r5 & (-9)
        L7a:
            r3.f5677b = r7
            r1.add(r3)
            int r7 = r6.B
            r3.e = r7
            int r7 = r3.f5677b
            r7 = r7 & (-17)
            r3.f5677b = r7
            r0.i()
            int r7 = r3.f5677b
            r0 = r7 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lbc
            r7 = r7 & (-257(0xfffffffffffffeff, float:NaN))
            r7 = r7 | 512(0x200, float:7.17E-43)
            r3.f5677b = r7
            l2.b r7 = r6.M
            l2.a r7 = r7.f6110b
            l2.l0 r7 = r7.f6107h
            l2.d0 r0 = l2.d0.f6125c
            r7.Z(r0)
            f2.b.C(r7, r2, r3)
            boolean r7 = r6.f5655y
            if (r7 != 0) goto Lbc
            int r7 = r3.f5677b
            r0 = r7 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto Lbc
            r6.f5655y = r4
            k2.f2 r0 = r6.G
            int r0 = r0.f5561i
            r6.f5656z = r0
            r7 = r7 | 1024(0x400, float:1.435E-42)
            r3.f5677b = r7
        Lbc:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.r.d0(int):k2.r");
    }

    public final boolean e(int i10) {
        Object I = I();
        if ((I instanceof Integer) && i10 == ((Number) I).intValue()) {
            return false;
        }
        n0(Integer.valueOf(i10));
        return true;
    }

    public final void e0(Object obj) {
        if (!this.S && this.G.g() == 207 && !s8.j.b(this.G.f(), obj) && this.f5656z < 0) {
            this.f5656z = this.G.f5559g;
            this.f5655y = true;
        }
        X(null, 207, obj, 0);
    }

    public final boolean f(long j7) {
        Object I = I();
        if ((I instanceof Long) && j7 == ((Number) I).longValue()) {
            return false;
        }
        n0(Long.valueOf(j7));
        return true;
    }

    public final void f0() {
        X(null, 125, null, 2);
        this.f5648r = true;
    }

    public final boolean g(Object obj) {
        if (!s8.j.b(I(), obj)) {
            n0(obj);
            return true;
        }
        return false;
    }

    public final void g0() {
        this.f5643m = 0;
        this.G = this.f5634c.c();
        X(null, 100, null, 0);
        w wVar = this.f5633b;
        wVar.t();
        o1 i10 = wVar.i();
        this.f5654x.d(this.f5653w ? 1 : 0);
        this.f5653w = g(i10);
        this.K = null;
        if (!this.f5647q) {
            this.f5647q = wVar.e();
        }
        if (!this.C) {
            this.C = wVar.f();
        }
        if (this.C) {
            v2 v2Var = x2.e.f9255a;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>", v2Var);
            i10 = ((s2.h) i10).c(v2Var, new w2(D()));
        }
        this.f5651u = i10;
        Set set = (Set) s.y(i10, x2.g.f9256a);
        if (set != null) {
            set.add(z());
            wVar.o(set);
        }
        X(null, Long.hashCode(wVar.g()), null, 0);
    }

    public final boolean h(boolean z3) {
        Object I = I();
        if ((I instanceof Boolean) && z3 == ((Boolean) I).booleanValue()) {
            return false;
        }
        n0(Boolean.valueOf(z3));
        return true;
    }

    public final boolean h0(t1 t1Var, Object obj) {
        a aVar = t1Var.f5678c;
        if (aVar != null) {
            int a10 = this.G.f5554a.a(aVar);
            if (this.F && a10 >= this.G.f5559g) {
                ArrayList arrayList = this.f5649s;
                int r4 = s.r(arrayList, a10);
                if (r4 < 0) {
                    int i10 = -(r4 + 1);
                    if (!(obj instanceof f0)) {
                        obj = null;
                    }
                    arrayList.add(i10, new p0(t1Var, a10, obj));
                    return true;
                }
                p0 p0Var = (p0) arrayList.get(r4);
                if (obj instanceof f0) {
                    Object obj2 = p0Var.f5627c;
                    if (obj2 == null) {
                        p0Var.f5627c = obj;
                        return true;
                    }
                    if (obj2 instanceof y0.i0) {
                        ((y0.i0) obj2).a(obj);
                        return true;
                    }
                    y0.i0 i0Var = y0.p0.f9598a;
                    y0.i0 i0Var2 = new y0.i0(2);
                    i0Var2.j(obj2);
                    i0Var2.j(obj);
                    p0Var.f5627c = i0Var2;
                    return true;
                }
                p0Var.f5627c = null;
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean i(Object obj) {
        if (I() != obj) {
            n0(obj);
            return true;
        }
        return false;
    }

    public final void i0(y0.h0 h0Var) {
        ArrayList arrayList = this.f5649s;
        for (int v10 = z.c.v(arrayList); -1 < v10; v10--) {
            p0 p0Var = (p0) arrayList.get(v10);
            a aVar = p0Var.f5625a.f5678c;
            if (aVar != null && aVar.a()) {
                int i10 = p0Var.f5626b;
                int i11 = aVar.f5535a;
                if (i10 != i11) {
                    p0Var.f5626b = i11;
                }
            } else {
                arrayList.remove(v10);
            }
        }
        Object[] objArr = h0Var.f9571b;
        Object[] objArr2 = h0Var.f9572c;
        long[] jArr = h0Var.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j7 = jArr[i12];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j7) < 128) {
                            int i15 = (i12 << 3) + i14;
                            Object obj = objArr[i15];
                            Object obj2 = objArr2[i15];
                            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl", obj);
                            t1 t1Var = (t1) obj;
                            a aVar2 = t1Var.f5678c;
                            if (aVar2 != null) {
                                int i16 = aVar2.f5535a;
                                if (obj2 == f.U) {
                                    obj2 = null;
                                }
                                arrayList.add(new p0(t1Var, i16, obj2));
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                }
                if (i12 == length) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        d8.s.V(arrayList, s.f5660a);
    }

    public final void j() {
        this.f5640j = null;
        this.f5641k = 0;
        this.f5642l = 0;
        this.T = 0L;
        this.f5648r = false;
        l2.b bVar = this.M;
        bVar.f6111c = false;
        bVar.f6112d.f5617b = 0;
        bVar.f6113f = 0;
        bVar.e = true;
        bVar.f6114g = 0;
        bVar.f6115h.clear();
        bVar.f6116i = -1;
        bVar.f6117j = -1;
        bVar.f6118k = -1;
        bVar.f6119l = 0;
        this.E.clear();
        this.f5645o = null;
        this.f5646p = null;
    }

    public final void j0(int i10, int i11) {
        if (o0(i10) != i11) {
            if (i10 < 0) {
                y0.u uVar = this.f5646p;
                if (uVar == null) {
                    uVar = new y0.u();
                    this.f5646p = uVar;
                }
                uVar.f(i10, i11);
                return;
            }
            int[] iArr = this.f5645o;
            if (iArr == null) {
                iArr = new int[this.G.f5556c];
                d8.l.c0(-1, iArr);
                this.f5645o = iArr;
            }
            iArr[i10] = i11;
        }
    }

    public final Object k(r1 r1Var) {
        return s.y(m(), r1Var);
    }

    public final void k0(int i10, int i11) {
        int o02 = o0(i10);
        if (o02 != i11) {
            int i12 = i11 - o02;
            ArrayList arrayList = this.f5639i;
            int size = arrayList.size() - 1;
            while (i10 != -1) {
                int o03 = o0(i10) + i12;
                j0(i10, o03);
                int i13 = size;
                while (true) {
                    if (-1 < i13) {
                        n1 n1Var = (n1) arrayList.get(i13);
                        if (n1Var != null && n1Var.a(i10, o03)) {
                            size = i13 - 1;
                            break;
                        }
                        i13--;
                    } else {
                        break;
                    }
                }
                if (i10 < 0) {
                    i10 = this.G.f5561i;
                } else if (!this.G.l(i10)) {
                    i10 = this.G.q(i10);
                } else {
                    return;
                }
            }
        }
    }

    public final void l(r8.a aVar) {
        if (!this.f5648r) {
            u.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f5648r = false;
        if (!this.S) {
            u.a("createNode() can only be called when inserting");
        }
        o0 o0Var = this.f5644n;
        int i10 = o0Var.f5616a[o0Var.f5617b - 1];
        j2 j2Var = this.I;
        a b10 = j2Var.b(j2Var.f5588v);
        this.f5642l++;
        l2.c cVar = this.O;
        l2.l0 l0Var = cVar.f6121h;
        l0Var.Z(l2.r.f6152d);
        f2.b.C(l0Var, 0, aVar);
        l0Var.f6143j[l0Var.f6144k - l0Var.f6141h[l0Var.f6142i - 1].f6137a] = i10;
        f2.b.C(l0Var, 1, b10);
        l2.l0 l0Var2 = cVar.f6122i;
        l0Var2.Z(l2.r.e);
        l0Var2.f6143j[l0Var2.f6144k - l0Var2.f6141h[l0Var2.f6142i - 1].f6137a] = i10;
        f2.b.C(l0Var2, 0, b10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [p2.e, s2.g] */
    public final s2.h l0(o1 o1Var, s2.h hVar) {
        s2.h hVar2 = (s2.h) o1Var;
        hVar2.getClass();
        ?? eVar = new p2.e(hVar2);
        eVar.V = hVar2;
        eVar.putAll(hVar);
        s2.h build = eVar.build();
        Z(204, u.f5685d);
        I();
        n0(build);
        I();
        n0(hVar);
        q(false);
        return build;
    }

    public final o1 m() {
        o1 o1Var;
        o1 o1Var2 = this.K;
        if (o1Var2 != null) {
            return o1Var2;
        }
        int i10 = this.G.f5561i;
        boolean z3 = this.S;
        c1 c1Var = u.f5684c;
        if (z3 && this.J) {
            int i11 = this.I.f5588v;
            while (i11 > 0) {
                if (this.I.s(i11) == 202 && s8.j.b(this.I.t(i11), c1Var)) {
                    Object q8 = this.I.q(i11);
                    s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap", q8);
                    o1 o1Var3 = (o1) q8;
                    this.K = o1Var3;
                    return o1Var3;
                }
                j2 j2Var = this.I;
                i11 = j2Var.E(i11, j2Var.f5569b);
            }
        }
        if (this.G.f5556c > 0) {
            while (i10 > 0) {
                if (this.G.i(i10) == 202) {
                    f2 f2Var = this.G;
                    if (s8.j.b(f2Var.p(i10, f2Var.f5555b), c1Var)) {
                        y0.w wVar = this.f5652v;
                        if (wVar == null || (o1Var = (o1) wVar.b(i10)) == null) {
                            f2 f2Var2 = this.G;
                            Object b10 = f2Var2.b(i10, f2Var2.f5555b);
                            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap", b10);
                            o1Var = (o1) b10;
                        }
                        this.K = o1Var;
                        return o1Var;
                    }
                }
                i10 = this.G.q(i10);
            }
        }
        o1 o1Var4 = this.f5651u;
        this.K = o1Var4;
        return o1Var4;
    }

    public final void m0(Object obj) {
        if (obj instanceof a2) {
            b2 b2Var = new b2((a2) obj, this.f5643m - 1);
            if (this.S) {
                l2.l0 l0Var = this.M.f6110b.f6107h;
                l0Var.Z(l2.w.f6160c);
                f2.b.C(l0Var, 0, b2Var);
            }
            this.f5635d.add(obj);
            obj = b2Var;
        }
        n0(obj);
    }

    public final x2.a n() {
        Collection collection;
        Object obj;
        if (!this.f5633b.k()) {
            return null;
        }
        e8.c e = z.c.e();
        j2 j2Var = this.I;
        e.addAll(f2.a.d(j2Var, null, j2Var.f5586t, null));
        f2 f2Var = this.G;
        boolean z3 = f2Var.f5558f;
        int[] iArr = f2Var.f5555b;
        if (!z3 && f2Var.f5556c != 0) {
            x2.j jVar = new x2.j(f2Var);
            int i10 = f2Var.f5561i;
            Object valueOf = Integer.valueOf(f2Var.f5564l - i2.c(i10, iArr));
            while (i10 >= 0) {
                if (f2Var.k(i10)) {
                    obj = f2Var.p(i10, iArr);
                } else {
                    obj = m.f5607a;
                }
                jVar.d(f2Var.i(i10), obj, f2Var.f5554a.f(i10), valueOf);
                valueOf = f2Var.a(i10);
                i10 = f2Var.q(i10);
            }
            collection = (ArrayList) jVar.f6743a;
        } else {
            collection = d8.v.P;
        }
        e.addAll(collection);
        e.addAll(J());
        return new x2.a(z.c.c(e));
    }

    public final void n0(Object obj) {
        if (this.S) {
            j2 j2Var = this.I;
            if (j2Var.f5580n > 0 && j2Var.f5575i != j2Var.f5577k) {
                y0.w wVar = j2Var.f5585s;
                if (wVar == null) {
                    wVar = new y0.w();
                }
                j2Var.f5585s = wVar;
                int i10 = j2Var.f5588v;
                Object b10 = wVar.b(i10);
                if (b10 == null) {
                    b10 = new y0.d0();
                    wVar.i(i10, b10);
                }
                ((y0.d0) b10).a(obj);
                return;
            }
            j2Var.F(obj);
            return;
        }
        f2 f2Var = this.G;
        boolean z3 = f2Var.f5566n;
        l2.b bVar = this.M;
        if (z3) {
            int c10 = (f2Var.f5564l - i2.c(f2Var.f5561i, f2Var.f5555b)) - 1;
            if (bVar.f6109a.G.f5561i - bVar.f6113f < 0) {
                f2 f2Var2 = this.G;
                a a10 = f2Var2.a(f2Var2.f5561i);
                l2.l0 l0Var = bVar.f6110b.f6107h;
                l0Var.Z(l2.r.f6153f);
                f2.b.D(l0Var, 0, obj, 1, a10);
                l0Var.f6143j[l0Var.f6144k - l0Var.f6141h[l0Var.f6142i - 1].f6137a] = c10;
                return;
            }
            bVar.d(true);
            l2.l0 l0Var2 = bVar.f6110b.f6107h;
            l0Var2.Z(l2.r.f6154g);
            f2.b.C(l0Var2, 0, obj);
            l0Var2.f6143j[l0Var2.f6144k - l0Var2.f6141h[l0Var2.f6142i - 1].f6137a] = c10;
            return;
        }
        a a11 = f2Var.a(f2Var.f5561i);
        l2.l0 l0Var3 = bVar.f6110b.f6107h;
        l0Var3.Z(l2.e.f6126c);
        f2.b.D(l0Var3, 0, a11, 1, obj);
    }

    public final void o(y0.h0 h0Var, r8.e eVar) {
        ArrayList arrayList = this.f5649s;
        if (this.F) {
            u.a("Reentrant composition is not supported");
        }
        this.f5637g.i();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(w2.l.j().g());
            this.f5652v = null;
            i0(h0Var);
            this.f5641k = 0;
            this.F = true;
            try {
                g0();
                Object I = I();
                if (I != eVar && eVar != null) {
                    n0(eVar);
                }
                q qVar = this.D;
                m2.e o10 = s.o();
                try {
                    o10.b(qVar);
                    c1 c1Var = u.f5682a;
                    if (eVar != null) {
                        Z(200, c1Var);
                        s8.w.b(2, eVar);
                        eVar.e(this, 1);
                        q(false);
                    } else if (this.f5653w && I != null && !I.equals(m.f5607a)) {
                        Z(200, c1Var);
                        s8.w.b(2, I);
                        r8.e eVar2 = (r8.e) I;
                        s8.w.b(2, eVar2);
                        eVar2.e(this, 1);
                        q(false);
                    } else {
                        U();
                    }
                    o10.k(o10.R - 1);
                    w();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.f5589w) {
                        u.a("Check failed");
                    }
                    y();
                } catch (Throwable th) {
                    o10.k(o10.R - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final int o0(int i10) {
        int i11;
        if (i10 < 0) {
            y0.u uVar = this.f5646p;
            if (uVar == null || uVar.c(i10) < 0) {
                return 0;
            }
            int c10 = uVar.c(i10);
            if (c10 >= 0) {
                return uVar.f9609c[c10];
            }
            z0.a.e("Cannot find value for key " + i10);
            throw null;
        }
        int[] iArr = this.f5645o;
        if (iArr != null && (i11 = iArr[i10]) >= 0) {
            return i11;
        }
        return this.G.o(i10);
    }

    public final void p(int i10, int i11) {
        if (i10 > 0 && i10 != i11) {
            p(this.G.q(i10), i11);
            if (this.G.l(i10)) {
                Object n9 = this.G.n(i10);
                l2.b bVar = this.M;
                bVar.c();
                bVar.f6115h.add(n9);
            }
        }
    }

    public final void p0() {
        if (!this.f5648r) {
            u.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f5648r = false;
        if (this.S) {
            u.a("useNode() called while inserting");
        }
        f2 f2Var = this.G;
        Object n9 = f2Var.n(f2Var.f5561i);
        l2.b bVar = this.M;
        bVar.c();
        bVar.f6115h.add(n9);
        if (this.f5655y && (n9 instanceof i)) {
            bVar.b();
            bVar.f6110b.f6107h.Z(l2.i0.f6135c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05ba  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(boolean r43) {
        /*
            Method dump skipped, instructions count: 1616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.r.q(boolean):void");
    }

    public final void r() {
        q(false);
        t1 B = B();
        if (B != null) {
            int i10 = B.f5677b;
            if ((i10 & 1) != 0) {
                B.f5677b = i10 | 2;
            }
        }
    }

    public final void s() {
        q(true);
    }

    public final void t() {
        q(false);
    }

    public final t1 u() {
        t1 t1Var;
        t1 t1Var2;
        a a10;
        d1.q1 q1Var;
        ArrayList arrayList = this.E;
        if (!arrayList.isEmpty()) {
            t1Var = (t1) arrayList.remove(arrayList.size() - 1);
        } else {
            t1Var = null;
        }
        if (t1Var != null) {
            t1Var.f5677b &= -9;
            this.f5637g.i();
            int i10 = this.B;
            y0.c0 c0Var = t1Var.f5680f;
            if (c0Var != null && (t1Var.f5677b & 16) == 0) {
                Object[] objArr = c0Var.f9555b;
                int[] iArr = c0Var.f9556c;
                long[] jArr = c0Var.f9554a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    loop0: while (true) {
                        long j7 = jArr[i11];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j7 & 255) < 128) {
                                    int i14 = (i11 << 3) + i13;
                                    Object obj = objArr[i14];
                                    if (iArr[i14] != i10) {
                                        q1Var = new d1.q1(t1Var, i10, c0Var, 1);
                                        break loop0;
                                    }
                                }
                                j7 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            q1Var = null;
            l2.b bVar = this.M;
            if (q1Var != null) {
                l2.l0 l0Var = bVar.f6110b.f6107h;
                l0Var.Z(l2.l.f6140c);
                f2.b.D(l0Var, 0, q1Var, 1, this.f5638h);
            }
            int i15 = t1Var.f5677b;
            if ((i15 & 512) != 0) {
                t1Var.f5677b = i15 & (-513);
                l2.l0 l0Var2 = bVar.f6110b.f6107h;
                l0Var2.Z(l2.o.f6149c);
                f2.b.C(l0Var2, 0, t1Var);
                int i16 = t1Var.f5677b;
                t1Var.f5677b = i16 & (-129);
                if ((i16 & 1024) != 0) {
                    t1Var.f5677b = i16 & (-1153);
                    if (this.f5656z == this.G.f5561i) {
                        this.f5655y = false;
                        this.f5656z = -1;
                    }
                }
            }
        }
        if (t1Var != null) {
            int i17 = t1Var.f5677b;
            if ((i17 & 16) == 0 && ((i17 & 1) != 0 || this.f5647q)) {
                if (t1Var.f5678c == null) {
                    if (this.S) {
                        j2 j2Var = this.I;
                        a10 = j2Var.b(j2Var.f5588v);
                    } else {
                        f2 f2Var = this.G;
                        a10 = f2Var.a(f2Var.f5561i);
                    }
                    t1Var.f5678c = a10;
                }
                t1Var.f5677b &= -5;
                t1Var2 = t1Var;
                q(false);
                return t1Var2;
            }
        }
        t1Var2 = null;
        q(false);
        return t1Var2;
    }

    public final void v() {
        if (this.F || this.f5656z != 0) {
            p1.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.f5656z = -1;
        this.f5655y = false;
    }

    public final void w() {
        boolean z3 = false;
        q(false);
        this.f5633b.c();
        q(false);
        l2.b bVar = this.M;
        if (bVar.f6111c) {
            bVar.d(false);
            bVar.d(false);
            bVar.f6110b.f6107h.Z(l2.m.f6147c);
            bVar.f6111c = false;
        }
        bVar.b();
        if (bVar.f6112d.f5617b != 0) {
            u.a("Missed recording an endGroup()");
        }
        if (!this.f5639i.isEmpty()) {
            u.a("Start/end imbalance");
        }
        j();
        this.G.c();
        if (this.f5654x.c() != 0) {
            z3 = true;
        }
        this.f5653w = z3;
    }

    public final void x(boolean z3, n1 n1Var) {
        this.f5639i.add(this.f5640j);
        this.f5640j = n1Var;
        int i10 = this.f5642l;
        o0 o0Var = this.f5644n;
        o0Var.d(i10);
        o0Var.d(this.f5643m);
        o0Var.d(this.f5641k);
        if (z3) {
            this.f5641k = 0;
        }
        this.f5642l = 0;
        this.f5643m = 0;
    }

    public final void y() {
        g2 g2Var = new g2();
        if (this.C) {
            g2Var.b();
        }
        if (this.f5633b.d()) {
            g2Var.Z = new y0.w();
        }
        this.H = g2Var;
        j2 d10 = g2Var.d();
        d10.e(true);
        this.I = d10;
    }

    public final x2.c z() {
        y yVar = this.U;
        if (yVar == null) {
            y yVar2 = new y(this.f5638h);
            this.U = yVar2;
            return yVar2;
        }
        return yVar;
    }
}
