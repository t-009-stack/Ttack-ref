package o1;

import com.github.luben.zstd.BuildConfig;
import f1.k2;
import java.util.List;
import k2.f1;
import k2.g1;
import k2.j1;
import k2.z0;
import n1.j0;
import n1.l0;
import n1.m0;
import n1.n0;
import n1.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a0 implements k2 {
    public long A;
    public final l0 B;
    public final z0 C;
    public final z0 D;
    public final j1 E;
    public final j1 F;
    public final j1 G;
    public final j1 H;

    /* renamed from: a, reason: collision with root package name */
    public boolean f6944a;

    /* renamed from: b, reason: collision with root package name */
    public r f6945b;

    /* renamed from: c, reason: collision with root package name */
    public final j1 f6946c;

    /* renamed from: d, reason: collision with root package name */
    public final t f6947d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f6948f;

    /* renamed from: g, reason: collision with root package name */
    public long f6949g;

    /* renamed from: h, reason: collision with root package name */
    public long f6950h;

    /* renamed from: i, reason: collision with root package name */
    public float f6951i;

    /* renamed from: j, reason: collision with root package name */
    public float f6952j;

    /* renamed from: k, reason: collision with root package name */
    public final f1.m f6953k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f6954l;

    /* renamed from: m, reason: collision with root package name */
    public int f6955m;

    /* renamed from: n, reason: collision with root package name */
    public n0 f6956n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6957o;

    /* renamed from: p, reason: collision with root package name */
    public final j1 f6958p;

    /* renamed from: q, reason: collision with root package name */
    public u4.c f6959q;

    /* renamed from: r, reason: collision with root package name */
    public final h1.k f6960r;

    /* renamed from: s, reason: collision with root package name */
    public final g1 f6961s;

    /* renamed from: t, reason: collision with root package name */
    public final g1 f6962t;

    /* renamed from: u, reason: collision with root package name */
    public final o0 f6963u;

    /* renamed from: v, reason: collision with root package name */
    public final j f6964v;

    /* renamed from: w, reason: collision with root package name */
    public final f1.a f6965w;

    /* renamed from: x, reason: collision with root package name */
    public final n1.e f6966x;

    /* renamed from: y, reason: collision with root package name */
    public final j1 f6967y;

    /* renamed from: z, reason: collision with root package name */
    public final l1.u f6968z;

    /* JADX WARN: Type inference failed for: r1v4, types: [o1.w] */
    /* JADX WARN: Type inference failed for: r6v4, types: [o1.g, java.lang.Object] */
    public a0(float f10, int i10) {
        double d10 = f10;
        if (-0.5d > d10 || d10 > 0.5d) {
            i1.b.a("currentPageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5");
        }
        this.f6946c = k2.s.x(new e3.b(0L));
        this.f6947d = new t(i10, f10, this);
        this.e = i10;
        this.f6949g = Long.MAX_VALUE;
        final int i11 = 0;
        this.f6953k = new f1.m(new r8.c(this) { // from class: o1.v
            public final /* synthetic */ a0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Long] */
            @Override // r8.c
            public final Object g(Object obj) {
                boolean z3;
                r rVar;
                boolean z10;
                r8.c cVar;
                switch (i11) {
                    case 0:
                        ?? r13 = (Float) obj;
                        float floatValue = r13.floatValue();
                        a0 a0Var = this.Q;
                        long h6 = f2.a.h(a0Var);
                        float f11 = a0Var.f6951i + floatValue;
                        long J = u8.b.J(f11);
                        a0Var.f6951i = f11 - ((float) J);
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j7 = h6 + J;
                            long m10 = f2.e.m(j7, a0Var.f6950h, a0Var.f6949g);
                            boolean z11 = false;
                            if (j7 != m10) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            long j9 = m10 - h6;
                            float f12 = (float) j9;
                            a0Var.f6952j = f12;
                            float f13 = 0.0f;
                            if (Math.abs(j9) != 0) {
                                j1 j1Var = a0Var.G;
                                if (f12 > 0.0f) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                j1Var.setValue(Boolean.valueOf(z10));
                                j1 j1Var2 = a0Var.H;
                                if (f12 < 0.0f) {
                                    z11 = true;
                                }
                                j1Var2.setValue(Boolean.valueOf(z11));
                            }
                            int i12 = (int) j9;
                            int i13 = -i12;
                            r c10 = ((r) a0Var.f6958p.getValue()).c(i13);
                            if (c10 != null && (rVar = a0Var.f6945b) != null) {
                                r c11 = rVar.c(i13);
                                if (c11 != null) {
                                    a0Var.f6945b = c11;
                                } else {
                                    c10 = null;
                                }
                            }
                            if (c10 != null) {
                                a0Var.h(c10, a0Var.f6944a, true);
                                a0Var.C.setValue(c8.a0.f1343a);
                            } else {
                                t tVar = a0Var.f6947d;
                                a0 a0Var2 = (a0) tVar.f7034b;
                                f1 f1Var = (f1) tVar.f7036d;
                                if (a0Var2.o() != 0) {
                                    f13 = i12 / a0Var2.o();
                                }
                                f1Var.i(f1Var.h() + f13);
                                x3.f0 f0Var = (x3.f0) a0Var.f6967y.getValue();
                                if (f0Var != null) {
                                    f0Var.k();
                                }
                            }
                            if (z3) {
                                r13 = Long.valueOf(j9);
                            }
                            floatValue = r13.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        a0 a0Var3 = this.Q;
                        m0 m0Var = (m0) obj;
                        w2.f e = w2.q.e();
                        if (e != null) {
                            cVar = e.e();
                        } else {
                            cVar = null;
                        }
                        r8.c cVar2 = cVar;
                        w2.f h10 = w2.q.h(e);
                        try {
                            m0Var.a(a0Var3.e);
                            w2.q.k(e, h10, cVar2);
                            return c8.a0.f1343a;
                        } catch (Throwable th) {
                            w2.q.k(e, h10, cVar2);
                            throw th;
                        }
                }
            }
        });
        this.f6954l = true;
        this.f6955m = -1;
        this.f6958p = new j1(d0.f6974c, k2.f.S);
        this.f6959q = d0.f6973b;
        this.f6960r = new h1.k();
        this.f6961s = new g1(-1);
        this.f6962t = new g1(i10);
        k2.f fVar = k2.f.V;
        final int i12 = 0;
        k2.s.p(fVar, new r8.a(this) { // from class: o1.w
            public final /* synthetic */ a0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // r8.a
            public final Object a() {
                int h6;
                int h10;
                int k10;
                switch (i12) {
                    case 0:
                        a0 a0Var = this.Q;
                        if (a0Var.f6953k.b()) {
                            h6 = a0Var.f6962t.h();
                        } else {
                            h6 = ((g1) a0Var.f6947d.f7035c).h();
                        }
                        return Integer.valueOf(h6);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        a0 a0Var2 = this.Q;
                        g1 g1Var = a0Var2.f6961s;
                        boolean b10 = a0Var2.f6953k.b();
                        t tVar = a0Var2.f6947d;
                        if (!b10) {
                            h10 = ((g1) tVar.f7035c).h();
                        } else if (g1Var.h() != -1) {
                            h10 = g1Var.h();
                        } else if (Math.abs(((f1) tVar.f7036d).h()) >= Math.abs(Math.min(a0Var2.f6959q.z(d0.f6972a), a0Var2.n() / 2.0f) / a0Var2.n())) {
                            if (((Boolean) a0Var2.G.getValue()).booleanValue()) {
                                h10 = a0Var2.e + 1;
                            } else {
                                h10 = a0Var2.e;
                            }
                        } else {
                            h10 = ((g1) tVar.f7035c).h();
                        }
                        k10 = a0Var2.k(h10);
                        return Integer.valueOf(k10);
                    default:
                        k10 = this.Q.m();
                        return Integer.valueOf(k10);
                }
            }
        });
        final int i13 = 1;
        k2.s.p(fVar, new r8.a(this) { // from class: o1.w
            public final /* synthetic */ a0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // r8.a
            public final Object a() {
                int h6;
                int h10;
                int k10;
                switch (i13) {
                    case 0:
                        a0 a0Var = this.Q;
                        if (a0Var.f6953k.b()) {
                            h6 = a0Var.f6962t.h();
                        } else {
                            h6 = ((g1) a0Var.f6947d.f7035c).h();
                        }
                        return Integer.valueOf(h6);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        a0 a0Var2 = this.Q;
                        g1 g1Var = a0Var2.f6961s;
                        boolean b10 = a0Var2.f6953k.b();
                        t tVar = a0Var2.f6947d;
                        if (!b10) {
                            h10 = ((g1) tVar.f7035c).h();
                        } else if (g1Var.h() != -1) {
                            h10 = g1Var.h();
                        } else if (Math.abs(((f1) tVar.f7036d).h()) >= Math.abs(Math.min(a0Var2.f6959q.z(d0.f6972a), a0Var2.n() / 2.0f) / a0Var2.n())) {
                            if (((Boolean) a0Var2.G.getValue()).booleanValue()) {
                                h10 = a0Var2.e + 1;
                            } else {
                                h10 = a0Var2.e;
                            }
                        } else {
                            h10 = ((g1) tVar.f7035c).h();
                        }
                        k10 = a0Var2.k(h10);
                        return Integer.valueOf(k10);
                    default:
                        k10 = this.Q.m();
                        return Integer.valueOf(k10);
                }
            }
        });
        o0 o0Var = new o0(new r8.c(this) { // from class: o1.v
            public final /* synthetic */ a0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Long] */
            @Override // r8.c
            public final Object g(Object obj) {
                boolean z3;
                r rVar;
                boolean z10;
                r8.c cVar;
                switch (i13) {
                    case 0:
                        ?? r13 = (Float) obj;
                        float floatValue = r13.floatValue();
                        a0 a0Var = this.Q;
                        long h6 = f2.a.h(a0Var);
                        float f11 = a0Var.f6951i + floatValue;
                        long J = u8.b.J(f11);
                        a0Var.f6951i = f11 - ((float) J);
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j7 = h6 + J;
                            long m10 = f2.e.m(j7, a0Var.f6950h, a0Var.f6949g);
                            boolean z11 = false;
                            if (j7 != m10) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            long j9 = m10 - h6;
                            float f12 = (float) j9;
                            a0Var.f6952j = f12;
                            float f13 = 0.0f;
                            if (Math.abs(j9) != 0) {
                                j1 j1Var = a0Var.G;
                                if (f12 > 0.0f) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                j1Var.setValue(Boolean.valueOf(z10));
                                j1 j1Var2 = a0Var.H;
                                if (f12 < 0.0f) {
                                    z11 = true;
                                }
                                j1Var2.setValue(Boolean.valueOf(z11));
                            }
                            int i122 = (int) j9;
                            int i132 = -i122;
                            r c10 = ((r) a0Var.f6958p.getValue()).c(i132);
                            if (c10 != null && (rVar = a0Var.f6945b) != null) {
                                r c11 = rVar.c(i132);
                                if (c11 != null) {
                                    a0Var.f6945b = c11;
                                } else {
                                    c10 = null;
                                }
                            }
                            if (c10 != null) {
                                a0Var.h(c10, a0Var.f6944a, true);
                                a0Var.C.setValue(c8.a0.f1343a);
                            } else {
                                t tVar = a0Var.f6947d;
                                a0 a0Var2 = (a0) tVar.f7034b;
                                f1 f1Var = (f1) tVar.f7036d;
                                if (a0Var2.o() != 0) {
                                    f13 = i122 / a0Var2.o();
                                }
                                f1Var.i(f1Var.h() + f13);
                                x3.f0 f0Var = (x3.f0) a0Var.f6967y.getValue();
                                if (f0Var != null) {
                                    f0Var.k();
                                }
                            }
                            if (z3) {
                                r13 = Long.valueOf(j9);
                            }
                            floatValue = r13.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        a0 a0Var3 = this.Q;
                        m0 m0Var = (m0) obj;
                        w2.f e = w2.q.e();
                        if (e != null) {
                            cVar = e.e();
                        } else {
                            cVar = null;
                        }
                        r8.c cVar2 = cVar;
                        w2.f h10 = w2.q.h(e);
                        try {
                            m0Var.a(a0Var3.e);
                            w2.q.k(e, h10, cVar2);
                            return c8.a0.f1343a;
                        } catch (Throwable th) {
                            w2.q.k(e, h10, cVar2);
                            throw th;
                        }
                }
            }
        });
        this.f6963u = o0Var;
        final int i14 = 2;
        this.f6964v = new j(new Object(), o0Var, new r8.a(this) { // from class: o1.w
            public final /* synthetic */ a0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
            @Override // r8.a
            public final Object a() {
                int h6;
                int h10;
                int k10;
                switch (i14) {
                    case 0:
                        a0 a0Var = this.Q;
                        if (a0Var.f6953k.b()) {
                            h6 = a0Var.f6962t.h();
                        } else {
                            h6 = ((g1) a0Var.f6947d.f7035c).h();
                        }
                        return Integer.valueOf(h6);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        a0 a0Var2 = this.Q;
                        g1 g1Var = a0Var2.f6961s;
                        boolean b10 = a0Var2.f6953k.b();
                        t tVar = a0Var2.f6947d;
                        if (!b10) {
                            h10 = ((g1) tVar.f7035c).h();
                        } else if (g1Var.h() != -1) {
                            h10 = g1Var.h();
                        } else if (Math.abs(((f1) tVar.f7036d).h()) >= Math.abs(Math.min(a0Var2.f6959q.z(d0.f6972a), a0Var2.n() / 2.0f) / a0Var2.n())) {
                            if (((Boolean) a0Var2.G.getValue()).booleanValue()) {
                                h10 = a0Var2.e + 1;
                            } else {
                                h10 = a0Var2.e;
                            }
                        } else {
                            h10 = ((g1) tVar.f7035c).h();
                        }
                        k10 = a0Var2.k(h10);
                        return Integer.valueOf(k10);
                    default:
                        k10 = this.Q.m();
                        return Integer.valueOf(k10);
                }
            }
        });
        this.f6965w = new f1.a(1);
        this.f6966x = new n1.e();
        this.f6967y = k2.s.x(null);
        this.f6968z = new l1.u(this, 2);
        this.A = u4.b.b(0, 0, 15);
        this.B = new l0();
        this.C = n1.m.h();
        this.D = n1.m.h();
        Boolean bool = Boolean.FALSE;
        this.E = k2.s.x(bool);
        this.F = k2.s.x(bool);
        this.G = k2.s.x(bool);
        this.H = k2.s.x(bool);
    }

    public static int j(boolean z3, r rVar) {
        List list = rVar.f7012a;
        int i10 = rVar.f7018h;
        if (z3) {
            int i11 = i10 + 1;
            if (i11 < 0) {
                return Integer.MAX_VALUE;
            }
            return ((f) d8.o.o0(list)).f6977a + i11;
        }
        return (((f) d8.o.h0(list)).f6977a - i10) - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r8.d(r6, r7, r0) != r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r5.i(r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object s(o1.a0 r5, d1.g1 r6, r8.e r7, j8.c r8) {
        /*
            boolean r0 = r8 instanceof o1.z
            if (r0 == 0) goto L13
            r0 = r8
            o1.z r0 = (o1.z) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            o1.z r0 = new o1.z
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.V
            i8.a r1 = i8.a.P
            int r2 = r0.X
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            o1.a0 r5 = r0.S
            za.b.H(r8)
            goto L7f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            j8.i r5 = r0.U
            r7 = r5
            r8.e r7 = (r8.e) r7
            d1.g1 r6 = r0.T
            o1.a0 r5 = r0.S
            za.b.H(r8)
            goto L56
        L41:
            za.b.H(r8)
            r0.S = r5
            r0.T = r6
            r8 = r7
            j8.i r8 = (j8.i) r8
            r0.U = r8
            r0.X = r4
            java.lang.Object r8 = r5.i(r0)
            if (r8 != r1) goto L56
            goto L7e
        L56:
            f1.m r8 = r5.f6953k
            boolean r8 = r8.b()
            if (r8 != 0) goto L6d
            o1.t r8 = r5.f6947d
            java.lang.Object r8 = r8.f7035c
            k2.g1 r8 = (k2.g1) r8
            int r8 = r8.h()
            k2.g1 r2 = r5.f6962t
            r2.i(r8)
        L6d:
            f1.m r8 = r5.f6953k
            r0.S = r5
            r2 = 0
            r0.T = r2
            r0.U = r2
            r0.X = r3
            java.lang.Object r6 = r8.d(r6, r7, r0)
            if (r6 != r1) goto L7f
        L7e:
            return r1
        L7f:
            r6 = -1
            k2.g1 r5 = r5.f6961s
            r5.i(r6)
            c8.a0 r5 = c8.a0.f1343a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.a0.s(o1.a0, d1.g1, r8.e, j8.c):java.lang.Object");
    }

    @Override // f1.k2
    public final boolean a() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final boolean b() {
        return this.f6953k.b();
    }

    @Override // f1.k2
    public final boolean c() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final Object d(d1.g1 g1Var, r8.e eVar, j8.c cVar) {
        return s(this, g1Var, eVar, cVar);
    }

    @Override // f1.k2
    public final float e(float f10) {
        return this.f6953k.e(f10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        if (i(r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r13, b1.y0 r14, j8.c r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof o1.x
            if (r0 == 0) goto L13
            r0 = r15
            o1.x r0 = (o1.x) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            o1.x r0 = new o1.x
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.U
            i8.a r1 = i8.a.P
            int r2 = r0.W
            r3 = 0
            c8.a0 r4 = c8.a0.f1343a
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3e
            if (r2 == r6) goto L35
            if (r2 != r5) goto L2d
            za.b.H(r15)
            return r4
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            int r13 = r0.S
            b1.y0 r14 = r0.T
            za.b.H(r15)
        L3c:
            r10 = r14
            goto L6e
        L3e:
            za.b.H(r15)
            o1.t r15 = r12.f6947d
            java.lang.Object r2 = r15.f7035c
            k2.g1 r2 = (k2.g1) r2
            int r2 = r2.h()
            if (r13 != r2) goto L5a
            java.lang.Object r15 = r15.f7036d
            k2.f1 r15 = (k2.f1) r15
            float r15 = r15.h()
            int r15 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r15 != 0) goto L5a
            goto Lb2
        L5a:
            int r15 = r12.m()
            if (r15 != 0) goto L61
            goto Lb2
        L61:
            r0.T = r14
            r0.S = r13
            r0.W = r6
            java.lang.Object r15 = r12.i(r0)
            if (r15 != r1) goto L3c
            goto Lb1
        L6e:
            double r14 = (double) r3
            r6 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r2 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r2 > 0) goto L7c
            r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 > 0) goto L7c
            goto L92
        L7c:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "pageOffsetFraction "
            r14.<init>(r15)
            r14.append(r3)
            java.lang.String r15 = " is not within the range -0.5 to 0.5"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            i1.b.a(r14)
        L92:
            int r8 = r12.k(r13)
            int r13 = r12.o()
            float r13 = (float) r13
            float r9 = r3 * r13
            o1.y r6 = new o1.y
            r11 = 0
            r7 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            r12 = 0
            r0.T = r12
            r0.W = r5
            d1.g1 r12 = d1.g1.P
            java.lang.Object r12 = r7.d(r12, r6, r0)
            if (r12 != r1) goto Lb2
        Lb1:
            return r1
        Lb2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.a0.f(int, b1.y0, j8.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129 A[Catch: all -> 0x016b, TRY_LEAVE, TryCatch #0 {all -> 0x016b, blocks: (B:28:0x00bd, B:42:0x00cc, B:45:0x00d5, B:48:0x00e2, B:50:0x00ee, B:55:0x0129, B:57:0x011e, B:61:0x0106), top: B:27:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(o1.r r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.a0.h(o1.r, boolean, boolean):void");
    }

    public final Object i(j8.c cVar) {
        Object i10;
        if (this.f6958p.getValue() == d0.f6974c && (i10 = this.f6966x.i(cVar)) == i8.a.P) {
            return i10;
        }
        return c8.a0.f1343a;
    }

    public final int k(int i10) {
        if (m() <= 0) {
            return 0;
        }
        return f2.e.l(i10, 0, m() - 1);
    }

    public final r l() {
        return (r) this.f6958p.getValue();
    }

    public abstract int m();

    public final int n() {
        return ((r) this.f6958p.getValue()).f7013b;
    }

    public final int o() {
        return ((r) this.f6958p.getValue()).f7014c + n();
    }

    public final long p() {
        return ((e3.b) this.f6946c.getValue()).f3041a;
    }

    public final boolean q() {
        if (((int) Float.intBitsToFloat((int) (p() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (p() & 4294967295L))) == 0) {
            return true;
        }
        return false;
    }

    public final void r(float f10, r rVar) {
        boolean z3;
        n0 n0Var;
        n0 n0Var2;
        n0 n0Var3;
        List list = rVar.f7012a;
        if (this.f6954l && !list.isEmpty()) {
            if (f10 > 0.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            int j7 = j(z3, rVar);
            if (j7 >= 0 && j7 < m()) {
                if (j7 != this.f6955m) {
                    if (this.f6957o != z3 && (n0Var3 = this.f6956n) != null) {
                        n0Var3.cancel();
                    }
                    this.f6957o = z3;
                    this.f6955m = j7;
                    this.f6956n = this.f6963u.a(j7, this.A, true, null);
                }
                if (z3) {
                    if ((((f) d8.o.o0(list)).f6985j + (rVar.f7013b + rVar.f7014c)) - rVar.f7017g < f10 && (n0Var2 = this.f6956n) != null) {
                        n0Var2.a();
                        return;
                    }
                    return;
                }
                if (rVar.f7016f - ((f) d8.o.h0(list)).f6985j < (-f10) && (n0Var = this.f6956n) != null) {
                    n0Var.a();
                }
            }
        }
    }

    public final void t(float f10, int i10, boolean z3) {
        t tVar = this.f6947d;
        g1 g1Var = (g1) tVar.f7035c;
        f1 f1Var = (f1) tVar.f7036d;
        if (g1Var.h() != i10 || f1Var.h() != f10) {
            this.f6964v.b();
        }
        ((g1) tVar.f7035c).i(i10);
        ((j0) tVar.f7037f).a(i10);
        f1Var.i(f10);
        tVar.e = null;
        if (z3) {
            x3.f0 f0Var = (x3.f0) this.f6967y.getValue();
            if (f0Var != null) {
                f0Var.k();
                return;
            }
            return;
        }
        this.D.setValue(c8.a0.f1343a);
    }
}
