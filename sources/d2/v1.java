package d2;

import com.oxprobabillity.hardtack.kd;
import j1.g2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v1 {
    public boolean A;

    /* renamed from: a, reason: collision with root package name */
    public final s1.n1 f2763a;

    /* renamed from: d, reason: collision with root package name */
    public s1.q0 f2766d;

    /* renamed from: f, reason: collision with root package name */
    public r8.a f2767f;

    /* renamed from: g, reason: collision with root package name */
    public y3.z0 f2768g;

    /* renamed from: h, reason: collision with root package name */
    public d9.x f2769h;

    /* renamed from: i, reason: collision with root package name */
    public s f2770i;

    /* renamed from: j, reason: collision with root package name */
    public m3.a f2771j;

    /* renamed from: k, reason: collision with root package name */
    public d3.v f2772k;

    /* renamed from: l, reason: collision with root package name */
    public final k2.j1 f2773l;

    /* renamed from: m, reason: collision with root package name */
    public final k2.j1 f2774m;

    /* renamed from: n, reason: collision with root package name */
    public long f2775n;

    /* renamed from: o, reason: collision with root package name */
    public i4.o0 f2776o;

    /* renamed from: p, reason: collision with root package name */
    public long f2777p;

    /* renamed from: q, reason: collision with root package name */
    public final k2.j1 f2778q;

    /* renamed from: r, reason: collision with root package name */
    public final k2.j1 f2779r;

    /* renamed from: s, reason: collision with root package name */
    public int f2780s;

    /* renamed from: t, reason: collision with root package name */
    public n4.v f2781t;

    /* renamed from: u, reason: collision with root package name */
    public k1 f2782u;

    /* renamed from: v, reason: collision with root package name */
    public i4.o0 f2783v;

    /* renamed from: w, reason: collision with root package name */
    public final k2.j1 f2784w;

    /* renamed from: x, reason: collision with root package name */
    public final x3.j1 f2785x;

    /* renamed from: y, reason: collision with root package name */
    public final t1 f2786y;

    /* renamed from: z, reason: collision with root package name */
    public final s1 f2787z;

    /* renamed from: b, reason: collision with root package name */
    public n4.p f2764b = s1.o1.f8385a;

    /* renamed from: c, reason: collision with root package name */
    public r8.c f2765c = new g2(17);
    public final k2.j1 e = k2.s.x(new n4.v(0, 7, (String) null));

    public v1(s1.n1 n1Var) {
        this.f2763a = n1Var;
        Boolean bool = Boolean.TRUE;
        this.f2773l = k2.s.x(bool);
        this.f2774m = k2.s.x(bool);
        this.f2775n = 0L;
        this.f2777p = 0L;
        this.f2778q = k2.s.x(null);
        this.f2779r = k2.s.x(null);
        this.f2780s = -1;
        this.f2781t = new n4.v(0L, 7, (String) null);
        this.f2784w = k2.s.x(Boolean.FALSE);
        this.f2785x = new x3.j1(2);
        this.f2786y = new t1(this);
        this.f2787z = new s1(this);
    }

    public static final c8.j a(v1 v1Var) {
        String str;
        i4.o0 o0Var;
        i4.g m10 = v1Var.m();
        if (m10 != null && (str = m10.Q) != null && (o0Var = v1Var.f2783v) != null) {
            long j7 = o0Var.f4778a;
            return new c8.j(str, new i4.o0(i4.f0.b(v1Var.f2764b.y((int) (j7 >> 32)), v1Var.f2764b.y((int) (j7 & 4294967295L)))));
        }
        return null;
    }

    public static final void b(v1 v1Var, i4.o0 o0Var) {
        i4.g m10;
        String str;
        d9.x xVar;
        if (o0Var != null) {
            long j7 = o0Var.f4778a;
            s sVar = v1Var.f2770i;
            if (sVar != null && (m10 = v1Var.m()) != null && (str = m10.Q) != null) {
                n4.p pVar = v1Var.f2764b;
                long b10 = i4.f0.b(pVar.y((int) (j7 >> 32)), pVar.y((int) (j7 & 4294967295L)));
                if (str.length() > 0 && !i4.o0.c(b10) && (xVar = v1Var.f2769h) != null) {
                    d9.z.r(xVar, null, null, new r1(sVar, str, b10, o0Var, v1Var, pVar, null), 3);
                }
            }
        }
    }

    public static final long c(v1 v1Var, n4.v vVar, long j7, boolean z3, boolean z10, y yVar, boolean z11) {
        s1.h1 d10;
        int i10;
        int i11;
        int i12;
        long j9;
        long j10;
        x xVar;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        m3.a aVar;
        int i13;
        s1.q0 q0Var = v1Var.f2766d;
        if (q0Var != null && (d10 = q0Var.d()) != null) {
            n4.p pVar = v1Var.f2764b;
            long j11 = vVar.f6872b;
            i4.g gVar = vVar.f6871a;
            int i14 = i4.o0.f4777c;
            long b10 = i4.f0.b(pVar.y((int) (j11 >> 32)), v1Var.f2764b.y((int) (j11 & 4294967295L)));
            int b11 = d10.b(j7, false);
            if (!z10 && !z3) {
                i10 = (int) (b10 >> 32);
            } else {
                i10 = b11;
            }
            if (z10 && !z3) {
                i11 = (int) (b10 & 4294967295L);
            } else {
                i11 = b11;
            }
            k1 k1Var = v1Var.f2782u;
            if (!z3 && k1Var != null && (i13 = v1Var.f2780s) != -1) {
                i12 = i13;
            } else {
                i12 = -1;
            }
            i4.l0 l0Var = d10.f8323a;
            if (z3) {
                j10 = j11;
                j9 = 4294967295L;
                xVar = null;
            } else {
                j9 = 4294967295L;
                int i15 = (int) (b10 >> 32);
                j10 = j11;
                w wVar = new w(f1.u(l0Var, i15), i15, 1L);
                int i16 = (int) (b10 & 4294967295L);
                xVar = new x(wVar, new w(f1.u(l0Var, i16), i16, 1L), i4.o0.g(b10));
            }
            k1 k1Var2 = new k1(z10, 1, 1, xVar, new u(1L, 1, i10, i11, i12, l0Var));
            if (!k1Var2.e(k1Var)) {
                return j10;
            }
            v1Var.f2782u = k1Var2;
            v1Var.f2780s = b11;
            x a10 = yVar.a(k1Var2);
            long b12 = i4.f0.b(v1Var.f2764b.v(a10.f2793a.f2789b), v1Var.f2764b.v(a10.f2794b.f2789b));
            long j12 = j10;
            if (i4.o0.b(b12, j12)) {
                return j12;
            }
            boolean z17 = true;
            if (i4.o0.g(b12) != i4.o0.g(j12) && i4.o0.b(i4.f0.b((int) (b12 & j9), (int) (b12 >> 32)), j12)) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (i4.o0.c(b12) && i4.o0.c(j12)) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z11 && gVar.Q.length() > 0 && !z12 && !z13 && (aVar = v1Var.f2771j) != null) {
                aVar.a(9);
            }
            v1Var.f2765c.g(e(gVar, b12));
            v1Var.f2783v = new i4.o0(b12);
            if (!z11) {
                v1Var.t(!i4.o0.c(b12));
            }
            s1.q0 q0Var2 = v1Var.f2766d;
            if (q0Var2 != null) {
                q0Var2.f8409q.setValue(Boolean.valueOf(z11));
            }
            s1.q0 q0Var3 = v1Var.f2766d;
            if (q0Var3 != null) {
                if (!i4.o0.c(b12) && f1.w(v1Var, true)) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                q0Var3.f8405m.setValue(Boolean.valueOf(z16));
            }
            s1.q0 q0Var4 = v1Var.f2766d;
            if (q0Var4 != null) {
                if (!i4.o0.c(b12)) {
                    z14 = false;
                    if (f1.w(v1Var, false)) {
                        z15 = true;
                        q0Var4.f8406n.setValue(Boolean.valueOf(z15));
                    }
                } else {
                    z14 = false;
                }
                z15 = z14;
                q0Var4.f8406n.setValue(Boolean.valueOf(z15));
            } else {
                z14 = false;
            }
            s1.q0 q0Var5 = v1Var.f2766d;
            if (q0Var5 != null) {
                if (!i4.o0.c(b12) || !f1.w(v1Var, true)) {
                    z17 = z14;
                }
                q0Var5.f8407o.setValue(Boolean.valueOf(z17));
            }
            return b12;
        }
        return i4.o0.f4776b;
    }

    public static n4.v e(i4.g gVar, long j7) {
        return new n4.v(gVar, j7, (i4.o0) null);
    }

    public final d9.p1 d(boolean z3) {
        d9.x xVar = this.f2769h;
        if (xVar == null) {
            return null;
        }
        return d9.z.r(xVar, null, d9.y.S, new kd(this, z3, (h8.c) null), 1);
    }

    public final void f() {
        d9.x xVar = this.f2769h;
        if (xVar != null) {
            d9.z.r(xVar, null, d9.y.S, new o1(this, null, 1), 1);
        }
    }

    public final void g(e3.b bVar) {
        s1.f0 f0Var;
        s1.h1 h1Var;
        int e;
        if (!i4.o0.c(n().f6872b)) {
            s1.q0 q0Var = this.f2766d;
            if (q0Var != null) {
                h1Var = q0Var.d();
            } else {
                h1Var = null;
            }
            if (bVar != null && h1Var != null) {
                e = this.f2764b.v(h1Var.b(bVar.f3041a, true));
            } else {
                e = i4.o0.e(n().f6872b);
            }
            n4.v a10 = n4.v.a(n(), null, i4.f0.b(e, e), 5);
            this.f2765c.g(a10);
            this.f2783v = new i4.o0(a10.f6872b);
        }
        if (bVar != null && n().f6871a.Q.length() > 0) {
            f0Var = s1.f0.R;
        } else {
            f0Var = s1.f0.P;
        }
        q(f0Var);
        t(false);
    }

    public final void h(boolean z3) {
        d3.v vVar;
        s1.q0 q0Var = this.f2766d;
        if (q0Var != null && !q0Var.b() && (vVar = this.f2772k) != null) {
            d3.v.a(vVar);
        }
        this.f2781t = n();
        t(z3);
        q(s1.f0.Q);
    }

    public final e3.b i() {
        return (e3.b) this.f2779r.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.f2773l.getValue()).booleanValue();
    }

    public final boolean k() {
        return ((Boolean) this.f2774m.getValue()).booleanValue();
    }

    public final long l(boolean z3) {
        s1.h1 d10;
        long j7;
        s1.q0 q0Var = this.f2766d;
        if (q0Var != null && (d10 = q0Var.d()) != null) {
            i4.l0 l0Var = d10.f8323a;
            i4.g m10 = m();
            if (m10 != null) {
                if (s8.j.b(m10.Q, l0Var.f4761a.f4750a.Q)) {
                    n4.v n9 = n();
                    if (z3) {
                        long j9 = n9.f6872b;
                        int i10 = i4.o0.f4777c;
                        j7 = j9 >> 32;
                    } else {
                        long j10 = n9.f6872b;
                        int i11 = i4.o0.f4777c;
                        j7 = j10 & 4294967295L;
                    }
                    return f1.t(l0Var, this.f2764b.y((int) j7), z3, i4.o0.g(n().f6872b));
                }
                return 9205357640488583168L;
            }
            return 9205357640488583168L;
        }
        return 9205357640488583168L;
    }

    public final i4.g m() {
        s1.v0 v0Var;
        s1.q0 q0Var = this.f2766d;
        if (q0Var != null && (v0Var = q0Var.f8394a) != null) {
            return v0Var.f8431a;
        }
        return null;
    }

    public final n4.v n() {
        return (n4.v) this.e.getValue();
    }

    public final void o() {
        d9.p1 p1Var;
        y1.j jVar = (y1.j) this.f2785x.f9349a;
        if (jVar != null && (p1Var = jVar.f9641j0) != null) {
            p1Var.e(null);
            jVar.f9641j0 = null;
        }
    }

    public final void p() {
        d9.x xVar = this.f2769h;
        if (xVar != null) {
            d9.z.r(xVar, null, d9.y.S, new o1(this, null, 2), 1);
        }
    }

    public final void q(s1.f0 f0Var) {
        s1.q0 q0Var = this.f2766d;
        if (q0Var != null) {
            if (q0Var.a() == f0Var) {
                q0Var = null;
            }
            if (q0Var != null) {
                q0Var.f8403k.setValue(f0Var);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (((java.lang.Boolean) r3.f8409q.getValue()).booleanValue() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r() {
        /*
            r4 = this;
            w2.f r0 = w2.q.e()
            if (r0 == 0) goto Lb
            r8.c r1 = r0.e()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            w2.f r2 = w2.q.h(r0)
            boolean r3 = r4.k()     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L34
            s1.q0 r3 = r4.f2766d     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L29
            k2.j1 r3 = r3.f8409q     // Catch: java.lang.Throwable -> L32
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L32
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r3 != 0) goto L29
            goto L34
        L29:
            w2.q.k(r0, r2, r1)
            x3.j1 r4 = r4.f2785x
            r4.f()
            return
        L32:
            r4 = move-exception
            goto L38
        L34:
            w2.q.k(r0, r2, r1)
            return
        L38:
            w2.q.k(r0, r2, r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.v1.r():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(j8.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof d2.u1
            if (r0 == 0) goto L13
            r0 = r5
            d2.u1 r0 = (d2.u1) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            d2.u1 r0 = new d2.u1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            d2.v1 r4 = r0.S
            za.b.H(r5)
            goto L5a
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            za.b.H(r5)
            y3.z0 r5 = r4.f2768g
            if (r5 == 0) goto L64
            r0.S = r4
            r0.V = r3
            y3.h r5 = (y3.h) r5
            y3.i r5 = r5.f9741a
            android.content.ClipboardManager r5 = r5.f9742a
            android.content.ClipDescription r5 = r5.getPrimaryClipDescription()
            r0 = 0
            if (r5 == 0) goto L52
            java.lang.String r2 = "text/*"
            boolean r5 = r5.hasMimeType(r2)
            if (r5 != r3) goto L52
            goto L53
        L52:
            r3 = r0
        L53:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            if (r5 != r1) goto L5a
            return r1
        L5a:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            k2.j1 r4 = r4.f2784w
            r4.setValue(r5)
        L64:
            c8.a0 r4 = c8.a0.f1343a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.v1.s(j8.c):java.lang.Object");
    }

    public final void t(boolean z3) {
        s1.q0 q0Var = this.f2766d;
        if (q0Var != null) {
            q0Var.f8404l.setValue(Boolean.valueOf(z3));
        }
        if (z3) {
            r();
        } else {
            o();
        }
    }
}
