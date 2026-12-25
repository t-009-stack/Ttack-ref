package h2;

import android.content.res.Configuration;
import com.oxprobabillity.hardtack.xl;
import com.oxprobabillity.hardtack.yf;
import com.oxprobabillity.hardtack.yl;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class y7 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4466a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4467b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4468c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4469d;
    public static final float e;

    /* renamed from: f, reason: collision with root package name */
    public static final float f4470f;

    /* renamed from: g, reason: collision with root package name */
    public static final float f4471g;

    /* renamed from: h, reason: collision with root package name */
    public static final y0.v f4472h;

    /* renamed from: i, reason: collision with root package name */
    public static final y0.v f4473i;

    /* renamed from: j, reason: collision with root package name */
    public static final y0.v f4474j;

    /* renamed from: k, reason: collision with root package name */
    public static final float f4475k;

    /* renamed from: l, reason: collision with root package name */
    public static final float f4476l;

    /* renamed from: m, reason: collision with root package name */
    public static final float f4477m;

    /* renamed from: n, reason: collision with root package name */
    public static final float f4478n;

    /* renamed from: o, reason: collision with root package name */
    public static final float f4479o;

    static {
        float f10 = j2.a0.f5098b;
        f4466a = 101 / f10;
        f4467b = 69 / f10;
        f4468c = 36;
        float f11 = 24;
        f4469d = f11;
        e = f11;
        f4470f = 74;
        f4471g = 48;
        f4472h = y0.j.a(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);
        y0.v a10 = y0.j.a(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        f4473i = a10;
        y0.v vVar = new y0.v(a10.f9613b);
        int[] iArr = a10.f9612a;
        int i10 = a10.f9613b;
        for (int i11 = 0; i11 < i10; i11++) {
            vVar.a((iArr[i11] % 12) + 12);
        }
        f4474j = vVar;
        f4475k = 12;
        f4476l = 384;
        f4477m = 330;
        f4478n = 238;
        f4479o = 200;
    }

    public static final void a(y2.r rVar, float f10, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        rVar2.d0(-1041042571);
        if (rVar2.g(rVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i12 & 1, z3)) {
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = new q7(f10);
                rVar2.m0(Q);
            }
            v3.n0 n0Var = (v3.n0) Q;
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, rVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(n0Var, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar);
            }
            k2.s.D(c10, rVar2, x3.g.f9319d);
            dVar.e(rVar2, 6);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xl(rVar, f10, dVar, i10);
        }
    }

    public static final void b(a8 a8Var, g7 g7Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        boolean i13;
        int i14;
        rVar.d0(-934561141);
        if ((i10 & 6) == 0) {
            if ((i10 & 8) == 0) {
                i13 = rVar.g(a8Var);
            } else {
                i13 = rVar.i(a8Var);
            }
            if (i13) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(g7Var)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            k2.s.b(new k2.s1[]{c7.f4109a.a(l8.a(j2.a0.f5119x, rVar)), y3.e1.f9705n.a(u4.m.P)}, s2.i.c(-477913269, new b0(5, a8Var, g7Var), rVar), rVar, 56);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new o7(a8Var, g7Var, i10, 2);
        }
    }

    public static final void c(int i10, l lVar, g7 g7Var, k2.r rVar, y2.r rVar2, boolean z3) {
        int i11;
        boolean z10;
        y0.v vVar;
        int i12;
        int i13;
        int i14;
        int i15;
        rVar.d0(-478841003);
        if ((i10 & 6) == 0) {
            if (rVar.g(rVar2)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(lVar)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar.g(g7Var)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.h(z3)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            y2.r e10 = c3.h.e(d1.n.f(rVar2, g7Var.f4150a, r1.e.f7867a).e(new e0(lVar, z3, lVar.f4273a.b(), g5.i(j2.m.P, rVar))), new d2.d0(11, lVar, g7Var));
            if (lVar.f4273a.b() == 1) {
                vVar = f4472h;
            } else {
                vVar = f4473i;
            }
            a1.j0.e(vVar, e10, g5.i(j2.m.R, rVar), null, s2.i.c(747010833, new f6(1, g7Var, lVar, z3), rVar), rVar, 24576);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new n7(rVar2, lVar, g7Var, z3, i10);
        }
    }

    public static final void d(y2.r rVar, final l lVar, int i10, final boolean z3, k2.r rVar2, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z10;
        boolean z11;
        boolean z12;
        y2.j jVar;
        k2.r rVar3 = rVar2;
        rVar3.d0(-206784607);
        if (rVar3.g(rVar)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i16 = i11 | i12;
        if (rVar3.i(lVar)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i17 = i16 | i13;
        if (rVar3.e(i10)) {
            i14 = 256;
        } else {
            i14 = 128;
        }
        int i18 = i17 | i14;
        if (rVar3.h(z3)) {
            i15 = 2048;
        } else {
            i15 = 1024;
        }
        int i19 = i18 | i15;
        if ((i19 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar3.T(i19 & 1, z10)) {
            i4.p0 a10 = l8.a(j2.a0.f5099c, rVar3);
            u4.c cVar = (u4.c) rVar3.k(y3.e1.f9699h);
            final float z13 = cVar.z(f4470f);
            Object Q = rVar3.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(new e3.b(0L));
                rVar3.m0(Q);
            }
            final k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar3.Q();
            if (Q2 == fVar) {
                Q2 = k2.s.x(new u4.j(0L));
                rVar3.m0(Q2);
            }
            final k2.z0 z0Var2 = (k2.z0) Q2;
            Object Q3 = rVar3.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.x(e3.c.e);
                rVar3.m0(Q3);
            }
            k2.z0 z0Var3 = (k2.z0) Q3;
            Object Q4 = rVar3.Q();
            if (Q4 == fVar) {
                Q4 = k2.s.n(rVar3);
                rVar3.m0(Q4);
            }
            final d9.x xVar = (d9.x) Q4;
            String t3 = t(lVar.f4273a.b(), i10, rVar3, lVar.f4273a.c());
            String a11 = d0.a(i10, null, 15);
            boolean g5 = rVar3.g(lVar);
            Object Q5 = rVar3.Q();
            if (g5 || Q5 == fVar) {
                Q5 = k2.s.q(new a8.e1(lVar, cVar, z0Var3, 14));
                rVar3.m0(Q5);
            }
            final k2.u2 u2Var = (k2.u2) Q5;
            y2.j jVar2 = y2.c.T;
            Object Q6 = rVar3.Q();
            if (Q6 == fVar) {
                z11 = true;
                Q6 = new com.oxprobabillity.hardtack.b6(z0Var2, z0Var3, z0Var, 1 == true ? 1 : 0);
                rVar3.m0(Q6);
            } else {
                z11 = true;
            }
            y2.r m10 = v3.x.m(rVar, (r8.c) Q6);
            v3.k kVar = g3.f4146a;
            y2.r n9 = d1.n.n(j1.u1.m(m10.e(p3.f4319a), f4471g), z11, null);
            boolean i20 = rVar3.i(xVar) | rVar3.i(lVar) | rVar3.d(z13);
            if ((i19 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean g10 = i20 | z12 | rVar3.g(u2Var);
            Object Q7 = rVar3.Q();
            if (!g10 && Q7 != fVar) {
                jVar = jVar2;
            } else {
                jVar = jVar2;
                r8.c cVar2 = new r8.c() { // from class: h2.l7
                    @Override // r8.c
                    public final Object g(Object obj) {
                        f4.a0 a0Var = (f4.a0) obj;
                        final d9.x xVar2 = d9.x.this;
                        final l lVar2 = lVar;
                        final float f10 = z13;
                        final boolean z14 = z3;
                        final k2.z0 z0Var4 = z0Var;
                        final k2.z0 z0Var5 = z0Var2;
                        r8.a aVar = new r8.a() { // from class: h2.m7
                            @Override // r8.a
                            public final Object a() {
                                d9.z.r(d9.x.this, null, null, new t7(lVar2, f10, z14, z0Var4, z0Var5, null), 3);
                                return Boolean.TRUE;
                            }
                        };
                        y8.d[] dVarArr = f4.x.f3704a;
                        a0Var.a(f4.m.f3638b, new f4.a(null, aVar));
                        f4.x.g(a0Var, ((Boolean) u2Var.getValue()).booleanValue());
                        return c8.a0.f1343a;
                    }
                };
                rVar3.m0(cVar2);
                Q7 = cVar2;
            }
            y2.r b10 = f4.p.b(n9, true, (r8.c) Q7);
            v3.n0 d10 = j1.q.d(jVar, false);
            int hashCode = Long.hashCode(rVar3.T);
            k2.o1 m11 = rVar3.m();
            y2.r c10 = y2.a.c(rVar3, b10);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar2);
            } else {
                rVar3.p0();
            }
            k2.s.D(d10, rVar3, x3.g.f9320f);
            k2.s.D(m11, rVar3, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar3.S || !s8.j.b(rVar3.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar3, hashCode, eVar);
            }
            k2.s.D(c10, rVar3, x3.g.f9319d);
            boolean g11 = rVar3.g(t3);
            Object Q8 = rVar3.Q();
            if (g11 || Q8 == fVar) {
                Q8 = new com.oxprobabillity.hardtack.x2(t3, 18);
                rVar3.m0(Q8);
            }
            c7.b(a11, f4.p.a(y2.o.f9663a, (r8.c) Q8), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, a10, rVar2, 0, 0, 131068);
            rVar3 = rVar2;
            rVar3.q(true);
        } else {
            rVar3.W();
        }
        k2.t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.a4(rVar, lVar, i10, z3, i11);
        }
    }

    public static final void e(y2.r rVar, k2.r rVar2, int i10) {
        boolean z3;
        k2.r rVar3 = rVar2;
        rVar3.d0(2100674302);
        if ((i10 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar3.T(i10 & 1, z3)) {
            i4.p0 a10 = i4.p0.a((i4.p0) rVar3.k(c7.f4109a), 0L, 0L, null, null, 0L, null, 3, 0, 0L, new t4.i(t4.f.f8568b, 17, 0), 15695871);
            Object Q = rVar3.Q();
            if (Q == k2.m.f5607a) {
                Q = new z(12);
                rVar3.m0(Q);
            }
            y2.r a11 = f4.p.a(rVar, (r8.c) Q);
            v3.n0 d10 = j1.q.d(y2.c.T, false);
            int hashCode = Long.hashCode(rVar3.T);
            k2.o1 m10 = rVar3.m();
            y2.r c10 = y2.a.c(rVar3, a11);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar);
            } else {
                rVar3.p0();
            }
            k2.s.D(d10, rVar3, x3.g.f9320f);
            k2.s.D(m10, rVar3, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar3.S || !s8.j.b(rVar3.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar3, hashCode, eVar);
            }
            k2.s.D(c10, rVar3, x3.g.f9319d);
            c7.b(":", null, l0.c(j2.z.f5444a, rVar3), 0L, 0L, null, 0L, 0, false, 0, 0, a10, rVar2, 6, 0, 131066);
            rVar3 = rVar2;
            rVar3.q(true);
        } else {
            rVar3.W();
        }
        k2.t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new yf(rVar, i10, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (s8.j.b(r21.Q(), java.lang.Integer.valueOf(r6)) != false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(h2.a8 r19, h2.g7 r20, k2.r r21, int r22) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.y7.f(h2.a8, h2.g7, k2.r, int):void");
    }

    public static final void g(y2.r rVar, a8 a8Var, g7 g7Var, k2.r rVar2, int i10) {
        y2.r rVar3;
        int i11;
        g7 g7Var2;
        boolean z3;
        int i12;
        boolean i13;
        int i14;
        int i15;
        rVar2.d0(1261215927);
        if ((i10 & 6) == 0) {
            rVar3 = rVar;
            if (rVar2.g(rVar3)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            rVar3 = rVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i10 & 64) == 0) {
                i13 = rVar2.g(a8Var);
            } else {
                i13 = rVar2.i(a8Var);
            }
            if (i13) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            g7Var2 = g7Var;
            if (rVar2.g(g7Var2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        } else {
            g7Var2 = g7Var;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = v7.f4412b;
                rVar2.m0(Q);
            }
            f3.o0 a10 = m5.a(j2.a0.f5106k, rVar2);
            s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape", a10);
            r1.d dVar = (r1.d) a10;
            r1.b bVar = k5.f4242i;
            r1.d b10 = r1.d.b(dVar, null, bVar, bVar, null, 9);
            r1.d b11 = r1.d.b(dVar, bVar, null, null, bVar, 6);
            int i16 = (i11 & 896) | (i11 & 14) | 3072 | (i11 & 112);
            i(rVar3, a8Var, g7Var2, (v3.n0) Q, b10, b11, rVar2, i16);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new i7(rVar, a8Var, g7Var, i10, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, y2.r] */
    public static final void h(int i10, l lVar, g7 g7Var, k2.r rVar, y2.r rVar2, boolean z3) {
        int i11;
        boolean z10;
        y2.r rVar3;
        int i12;
        int i13;
        int i14;
        int i15;
        rVar.d0(1432307537);
        if ((i10 & 6) == 0) {
            if (rVar.i(lVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(rVar2)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar.g(g7Var)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.h(z3)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            rVar.Y();
            if ((i10 & 1) != 0 && !rVar.C()) {
                rVar.W();
            }
            rVar.r();
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new z(14);
                rVar.m0(Q);
            }
            rVar3 = rVar2;
            y2.r b10 = f4.p.b(rVar3, false, (r8.c) Q);
            j1.p1 a10 = j1.n1.a(j1.j.f5011a, y2.c.Z, rVar, 48);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, b10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            f(lVar, g7Var, rVar, (i11 & 14) | ((i11 >> 3) & 112));
            j1.d.g(rVar, j1.u1.q(y2.o.f9663a, f4468c));
            c((i11 & 7168) | ((i11 << 3) & 112) | (i11 & 896), lVar, g7Var, rVar, new Object(), z3);
            rVar.q(true);
        } else {
            rVar3 = rVar2;
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new n7(lVar, rVar3, g7Var, z3, i10, 1);
        }
    }

    public static final void i(y2.r rVar, final a8 a8Var, g7 g7Var, v3.n0 n0Var, r1.d dVar, r1.d dVar2, k2.r rVar2, int i10) {
        int i11;
        r1.d dVar3;
        boolean z3;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean i16;
        int i17;
        int i18;
        rVar2.d0(1374241901);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i11 = i18 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i10 & 64) == 0) {
                i16 = rVar2.g(a8Var);
            } else {
                i16 = rVar2.i(a8Var);
            }
            if (i16) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i11 |= i17;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(g7Var)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(n0Var)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i10 & 24576) == 0) {
            dVar3 = dVar;
            if (rVar2.g(dVar3)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i11 |= i13;
        } else {
            dVar3 = dVar;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.g(dVar2)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i11 |= i12;
        }
        int i19 = i11;
        boolean z11 = false;
        if ((74899 & i19) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i19 & 1, z3)) {
            float f10 = j2.a0.f5110o;
            f3.q0 q0Var = new f3.q0(g7Var.f4153d);
            f3.o0 a10 = m5.a(j2.a0.f5106k, rVar2);
            s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape", a10);
            r1.d dVar4 = (r1.d) a10;
            String l10 = i2.h.l(2131624038, rVar2);
            boolean g5 = rVar2.g(l10);
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (g5 || Q == obj) {
                Q = new com.oxprobabillity.hardtack.x2(l10, 17);
                rVar2.m0(Q);
            }
            y2.r e10 = f4.p.b(f4.p.b(rVar, false, (r8.c) Q), false, new j1.g2(12)).e(new d1.t(f10, q0Var, dVar4));
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, e10);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(aVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(n0Var, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar);
            }
            k2.s.D(c10, rVar2, x3.g.f9319d);
            boolean z12 = !r(a8Var);
            int i20 = i19 & 112;
            if (i20 != 32 && ((i19 & 64) == 0 || !rVar2.i(a8Var))) {
                z10 = false;
            } else {
                z10 = true;
            }
            Object Q2 = rVar2.Q();
            if (z10 || Q2 == obj) {
                final int i21 = 0;
                Q2 = new r8.a() { // from class: h2.j7
                    @Override // r8.a
                    public final Object a() {
                        switch (i21) {
                            case 0:
                                a8 a8Var2 = a8Var;
                                if (y7.r(a8Var2)) {
                                    a8Var2.a(a8Var2.e() - 12);
                                }
                                return c8.a0.f1343a;
                            default:
                                a8 a8Var3 = a8Var;
                                if (!y7.r(a8Var3)) {
                                    a8Var3.a(a8Var3.e() + 12);
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                rVar2.m0(Q2);
            }
            int i22 = (i19 << 3) & 7168;
            l(z12, dVar3, (r8.a) Q2, g7Var, q0.f4322a, rVar2, ((i19 >> 9) & 112) | 24576 | i22);
            j1.d.g(rVar2, d1.n.f(v3.x.l(y2.o.f9663a, "Spacer").e(new y2.u(2.0f)).e(j1.u1.f5064c), g7Var.f4153d, f3.y.f3602b));
            boolean r4 = r(a8Var);
            if (i20 == 32 || ((i19 & 64) != 0 && rVar2.i(a8Var))) {
                z11 = true;
            }
            Object Q3 = rVar2.Q();
            if (z11 || Q3 == obj) {
                final int i23 = 1;
                Q3 = new r8.a() { // from class: h2.j7
                    @Override // r8.a
                    public final Object a() {
                        switch (i23) {
                            case 0:
                                a8 a8Var2 = a8Var;
                                if (y7.r(a8Var2)) {
                                    a8Var2.a(a8Var2.e() - 12);
                                }
                                return c8.a0.f1343a;
                            default:
                                a8 a8Var3 = a8Var;
                                if (!y7.r(a8Var3)) {
                                    a8Var3.a(a8Var3.e() + 12);
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                rVar2.m0(Q3);
            }
            l(r4, dVar2, (r8.a) Q3, g7Var, q0.f4323b, rVar2, ((i19 >> 12) & 112) | 24576 | i22);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new k7(rVar, a8Var, g7Var, n0Var, dVar, dVar2, i10);
        }
    }

    public static final void j(a8 a8Var, y2.r rVar, g7 g7Var, int i10, k2.r rVar2, int i11) {
        int i12;
        boolean z3;
        y2.r rVar3;
        g7 g7Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        g7 g7Var3;
        y2.r rVar4;
        boolean z10;
        boolean z11;
        l lVar;
        y2.r rVar5;
        g7 g7Var4;
        rVar2.d0(-619286452);
        if (rVar2.g(a8Var)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i17 = i11 | i12 | 1200;
        if ((i17 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i17 & 1, z3)) {
            rVar2.Y();
            if ((i11 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i15 = i17 & (-8065);
                rVar4 = rVar;
                g7Var3 = g7Var;
                i16 = i10;
            } else {
                k0 k0Var = (k0) rVar2.k(l0.f4279a);
                g7 g7Var5 = k0Var.f4208d0;
                if (g7Var5 == null) {
                    g7 g7Var6 = new g7(l0.b(k0Var, j2.a0.f5097a), l0.b(k0Var, j2.a0.f5101f), l0.b(k0Var, j2.a0.f5105j), l0.b(k0Var, j2.a0.f5109n), l0.b(k0Var, j2.a0.f5100d), l0.b(k0Var, j2.a0.f5104i), l0.b(k0Var, j2.a0.f5111p), f3.s.f3585f, l0.b(k0Var, j2.a0.f5112q), l0.b(k0Var, j2.a0.f5113r), l0.b(k0Var, j2.a0.f5120y), l0.b(k0Var, j2.a0.A), l0.b(k0Var, j2.a0.f5121z), l0.b(k0Var, j2.a0.B));
                    k0Var.f4208d0 = g7Var6;
                    g7Var5 = g7Var6;
                }
                Configuration configuration = (Configuration) rVar2.k(y3.k0.f9745a);
                if (configuration.screenHeightDp < configuration.screenWidthDp) {
                    i14 = 0;
                } else {
                    i14 = 1;
                }
                i15 = i17 & (-8065);
                i16 = i14;
                g7Var3 = g7Var5;
                rVar4 = y2.o.f9663a;
            }
            rVar2.r();
            i2.o0 m10 = i2.h.m(0, 7, rVar2);
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new Object();
                rVar2.m0(Q);
            }
            x3.s1 s1Var = (x3.s1) Q;
            int i18 = i15 & 14;
            if (i18 != 4) {
                z10 = false;
            } else {
                z10 = true;
            }
            Object Q2 = rVar2.Q();
            if (z10 || Q2 == obj) {
                Q2 = new l(a8Var, s1Var);
                rVar2.m0(Q2);
            }
            l lVar2 = (l) Q2;
            Integer valueOf = Integer.valueOf(a8Var.e());
            Integer valueOf2 = Integer.valueOf(a8Var.f());
            boolean i19 = rVar2.i(s1Var) | rVar2.i(lVar2);
            if (i18 != 4) {
                z11 = false;
            } else {
                z11 = true;
            }
            boolean z12 = z11 | i19;
            Object Q3 = rVar2.Q();
            if (!z12 && Q3 != obj) {
                lVar = lVar2;
            } else {
                Object e0Var = new com.oxprobabillity.hardtack.e0(s1Var, lVar2, a8Var, null, 4);
                lVar = lVar2;
                rVar2.m0(e0Var);
                Q3 = e0Var;
            }
            k2.s.g(valueOf, valueOf2, (r8.e) Q3, rVar2);
            if (i16 == 1) {
                rVar2.c0(2017551219);
                rVar5 = rVar4;
                g7Var4 = g7Var3;
                o(48, lVar, g7Var4, rVar2, rVar5, !((Boolean) m10.getValue()).booleanValue());
                rVar2.q(false);
            } else {
                rVar5 = rVar4;
                g7Var4 = g7Var3;
                rVar2.c0(2017750673);
                h(48, lVar, g7Var4, rVar2, rVar5, !((Boolean) m10.getValue()).booleanValue());
                rVar2.q(false);
            }
            g7Var2 = g7Var4;
            rVar3 = rVar5;
            i13 = i16;
        } else {
            rVar2.W();
            rVar3 = rVar;
            g7Var2 = g7Var;
            i13 = i10;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new i7(a8Var, rVar3, g7Var2, i13, i11);
        }
    }

    public static final void k(y2.r rVar, int i10, a8 a8Var, int i11, g7 g7Var, k2.r rVar2, int i12) {
        int i13;
        int i14;
        int i15;
        boolean z3;
        boolean z10;
        int i16;
        long j7;
        long j9;
        rVar2.d0(-1148055889);
        if (rVar2.e(i10)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i17 = i12 | i13;
        if (rVar2.g(a8Var)) {
            i14 = 256;
        } else {
            i14 = 128;
        }
        int i18 = i17 | i14;
        if (rVar2.g(g7Var)) {
            i15 = 16384;
        } else {
            i15 = 8192;
        }
        int i19 = i18 | i15;
        boolean z11 = true;
        if ((i19 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i19 & 1, z3)) {
            if (a8Var.b() == i11) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i11 == 0) {
                i16 = 2131624031;
            } else {
                i16 = 2131624035;
            }
            String l10 = i2.h.l(i16, rVar2);
            if (z10) {
                j7 = g7Var.f4159k;
            } else {
                j7 = g7Var.f4160l;
            }
            long j10 = j7;
            if (z10) {
                j9 = g7Var.f4161m;
            } else {
                j9 = g7Var.f4162n;
            }
            boolean g5 = rVar2.g(l10);
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (g5 || Q == obj) {
                Q = new com.oxprobabillity.hardtack.x2(l10, 16);
                rVar2.m0(Q);
            }
            y2.r b10 = f4.p.b(rVar, true, (r8.c) Q);
            f3.o0 a10 = m5.a(j2.a0.f5117v, rVar2);
            if ((i19 & 896) != 256) {
                z11 = false;
            }
            Object Q2 = rVar2.Q();
            if (z11 || Q2 == obj) {
                Q2 = new com.oxprobabillity.hardtack.o6(i11, a8Var, 4);
                rVar2.m0(Q2);
            }
            r6.b(z10, (r8.a) Q2, b10, false, a10, j10, null, s2.i.c(-1477282471, new w7(i11, a8Var, i10, j9), rVar2), rVar2, 0, 1992);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.j5(rVar, i10, a8Var, i11, g7Var, i12);
        }
    }

    public static final void l(boolean z3, r1.d dVar, r8.a aVar, g7 g7Var, s2.d dVar2, k2.r rVar, int i10) {
        int i11;
        boolean z10;
        long j7;
        long j9;
        float f10;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        rVar.d0(1523811083);
        if ((i10 & 6) == 0) {
            if (rVar.h(z3)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i11 = i16 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(dVar)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i11 |= i15;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(aVar)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i11 |= i14;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.g(g7Var)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i11 |= i13;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.i(dVar2)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i11 |= i12;
        }
        if ((i11 & 9363) != 9362) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            if (z3) {
                j7 = g7Var.f4157i;
            } else {
                j7 = g7Var.f4158j;
            }
            if (z3) {
                j9 = g7Var.f4155g;
            } else {
                j9 = g7Var.f4156h;
            }
            if (z3) {
                f10 = 0.0f;
            } else {
                f10 = 1.0f;
            }
            y2.r e10 = new y2.u(f10).e(j1.u1.f5064c);
            if ((i11 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q = rVar.Q();
            if (z11 || Q == k2.m.f5607a) {
                Q = new com.oxprobabillity.hardtack.h(9, z3);
                rVar.m0(Q);
            }
            float f11 = 0;
            g5.g(aVar, f4.p.b(e10, false, (r8.c) Q), false, dVar, v.b(j9, j7, rVar, 12), new j1.j1(f11, f11, f11, f11), dVar2, rVar, ((i11 << 15) & 1879048192) | ((i11 >> 6) & 14) | 12582912 | ((i11 << 6) & 7168), 356);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new yl(z3, dVar, aVar, g7Var, dVar2, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (s8.j.b(r21.Q(), java.lang.Integer.valueOf(r6)) != false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(h2.a8 r19, h2.g7 r20, k2.r r21, int r22) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.y7.m(h2.a8, h2.g7, k2.r, int):void");
    }

    public static final void n(y2.r rVar, a8 a8Var, g7 g7Var, k2.r rVar2, int i10) {
        int i11;
        g7 g7Var2;
        boolean z3;
        int i12;
        boolean i13;
        int i14;
        int i15;
        rVar2.d0(-1898918107);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i10 & 64) == 0) {
                i13 = rVar2.g(a8Var);
            } else {
                i13 = rVar2.i(a8Var);
            }
            if (i13) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            g7Var2 = g7Var;
            if (rVar2.g(g7Var2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        } else {
            g7Var2 = g7Var;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = v7.f4413c;
                rVar2.m0(Q);
            }
            f3.o0 a10 = m5.a(j2.a0.f5106k, rVar2);
            s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape", a10);
            r1.d dVar = (r1.d) a10;
            r1.d b10 = m5.b(dVar);
            r1.b bVar = k5.f4242i;
            i(rVar, a8Var, g7Var2, (v3.n0) Q, b10, r1.d.b(dVar, bVar, bVar, null, null, 12), rVar2, (i11 & 14) | 3072 | (i11 & 112) | (i11 & 896));
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new i7(rVar, a8Var, g7Var, i10, 1);
        }
    }

    public static final void o(int i10, l lVar, g7 g7Var, k2.r rVar, y2.r rVar2, boolean z3) {
        int i11;
        boolean z10;
        y2.r rVar3;
        int i12;
        int i13;
        int i14;
        int i15;
        rVar.d0(1249591487);
        if ((i10 & 6) == 0) {
            if (rVar.i(lVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(rVar2)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar.g(g7Var)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.h(z3)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            rVar.Y();
            if ((i10 & 1) != 0 && !rVar.C()) {
                rVar.W();
            }
            rVar.r();
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new z(13);
                rVar.m0(Q);
            }
            rVar3 = rVar2;
            y2.r b10 = f4.p.b(rVar3, false, (r8.c) Q);
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9651c0, rVar, 48);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, b10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            m(lVar, g7Var, rVar, (i11 & 14) | ((i11 >> 3) & 112));
            float f10 = f4468c;
            y2.o oVar = y2.o.f9663a;
            j1.d.g(rVar, j1.u1.f(oVar, f10));
            c((i11 & 7168) | ((i11 << 3) & 112) | 6 | (i11 & 896), lVar, g7Var, rVar, j1.u1.m(oVar, j2.a0.f5098b), z3);
            j1.d.g(rVar, j1.u1.f(oVar, f4469d));
            rVar.q(true);
        } else {
            rVar3 = rVar2;
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new n7(lVar, rVar3, g7Var, z3, i10, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object p(h2.l r15, float r16, float r17, float r18, boolean r19, long r20, b1.b0 r22, j8.c r23) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.y7.p(h2.l, float, float, float, boolean, long, b1.b0, j8.c):java.lang.Object");
    }

    public static final long q(l lVar) {
        float i10;
        float f10;
        float i11 = (j2.a0.f5102g / 2.0f) * (lVar.i() / j2.a0.f5098b);
        a8 a8Var = lVar.f4273a;
        if (a8Var.c() && r(lVar) && a8Var.b() == 0) {
            i10 = lVar.i();
            f10 = f4467b;
        } else {
            i10 = lVar.i();
            f10 = f4466a;
        }
        u4.f fVar = new u4.f((i10 * f10) - i11);
        u4.f fVar2 = new u4.f(0);
        if (fVar.compareTo(fVar2) < 0) {
            fVar = fVar2;
        }
        float f11 = fVar.P + i11;
        float f12 = 2;
        float i12 = (lVar.i() / f12) + (((float) Math.cos(((Number) lVar.f4277f.d()).floatValue())) * f11);
        float i13 = (lVar.i() / f12) + (f11 * ((float) Math.sin(((Number) lVar.f4277f.d()).floatValue())));
        return (Float.floatToRawIntBits(i12) << 32) | (Float.floatToRawIntBits(i13) & 4294967295L);
    }

    public static final boolean r(a8 a8Var) {
        if (a8Var.e() >= 12) {
            return true;
        }
        return false;
    }

    public static final void s(a8 a8Var, float f10, float f11, float f12, long j7) {
        if (a8Var.b() == 0 && a8Var.c()) {
            float hypot = (float) Math.hypot(((int) (j7 >> 32)) - f10, ((int) (j7 & 4294967295L)) - f11);
            int i10 = 0;
            if (r(a8Var)) {
                int e10 = a8Var.e();
                if (hypot >= f12) {
                    i10 = 12;
                }
                a8Var.a(e10 - i10);
                return;
            }
            int e11 = a8Var.e();
            if (hypot < f12) {
                i10 = 12;
            }
            a8Var.a(e11 + i10);
        }
    }

    public static final String t(int i10, int i11, k2.r rVar, boolean z3) {
        int i12;
        if (i10 == 1) {
            i12 = 2131624036;
        } else if (z3) {
            i12 = 2131624030;
        } else {
            i12 = 2131624032;
        }
        Object[] objArr = {Integer.valueOf(i11)};
        String l10 = i2.h.l(i12, rVar);
        Locale locale = ((Configuration) rVar.k(y3.k0.f9745a)).getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        Object[] copyOf = Arrays.copyOf(objArr, 1);
        return String.format(locale, l10, Arrays.copyOf(copyOf, copyOf.length));
    }
}
