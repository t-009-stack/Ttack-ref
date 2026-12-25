package com.oxprobabillity.hardtack;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.view.ContextThemeWrapper;
import android.view.View;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class w5 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.v2 f2323a = new k2.r1(new i3(4));

    public static final void A(String str, y2.r rVar, r8.a aVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        k2.r rVar3 = rVar2;
        s8.j.f("text", str);
        s8.j.f("f", aVar);
        rVar3.d0(1356876331);
        if (rVar3.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i10 | i11;
        if (rVar3.g(rVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if (rVar3.i(aVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i16 = i15 | i13;
        if ((i16 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar3.T(i16 & 1, z3)) {
            y2.r B = j1.d.B(S(j1.u1.f(X(rVar.e(j1.u1.f5062a), false, null, null, null, aVar, rVar3, 15), 52), pn.b().f1924b, 26), 16, 0.0f, 2);
            j1.p1 a10 = j1.n1.a(j1.j.g(10), y2.c.Z, rVar3, 54);
            int hashCode = Long.hashCode(rVar3.T);
            k2.o1 m10 = rVar3.m();
            y2.r c10 = y2.a.c(rVar3, B);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar);
            } else {
                rVar3.p0();
            }
            k2.s.D(a10, rVar3, x3.g.f9320f);
            k2.s.D(m10, rVar3, x3.g.e);
            k2.s.u(rVar3, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar3, x3.g.f9322h);
            k2.s.D(c10, rVar3, x3.g.f9319d);
            J("magnifyingglass", pn.b().f1927f, 21, null, null, rVar3, 390, 24);
            m4.z zVar = q8.f2058a;
            i(str, null, q8.c(), 1, null, rVar2, (i16 & 14) | 3072, 18);
            rVar3 = rVar2;
            rVar3.q(true);
        } else {
            rVar3.W();
        }
        k2.t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new k(str, rVar, aVar, i10, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(java.lang.String r31, java.lang.String r32, y2.r r33, r8.a r34, k2.r r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.B(java.lang.String, java.lang.String, y2.r, r8.a, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void C(java.util.List r29, int r30, y2.r r31, java.util.List r32, r8.c r33, k2.r r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.C(java.util.List, int, y2.r, java.util.List, r8.c, k2.r, int, int):void");
    }

    public static final void D(r8.a aVar, boolean z3, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        s2.d dVar2 = dVar;
        s8.j.f("close", aVar);
        rVar.d0(1992245602);
        if ((i10 & 6) == 0) {
            if (rVar.i(aVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        int i14 = i11 | 48;
        if ((i10 & 384) == 0) {
            if (rVar.i(dVar2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i14 |= i12;
        }
        if ((i14 & 147) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i14 & 1, z10)) {
            h2.i4.a(aVar, null, h2.i4.f((i14 >> 3) & 14, 2, rVar), 0.0f, false, null, pn.b().f1923a, pn.b().e, 0.0f, f3.s.b(0.6f, f3.s.f3582b), null, null, null, dVar, rVar, (i14 & 14) | 805306368, (i14 << 3) & 7168);
            dVar2 = dVar;
            z11 = true;
        } else {
            rVar.W();
            z11 = z3;
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a4(aVar, z11, dVar2, i10);
        }
    }

    public static final void E(final String str, final String str2, final String str3, final long j7, y2.r rVar, final r8.a aVar, k2.r rVar2, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        y2.r rVar3;
        int i16;
        int i17;
        int i18;
        boolean z3;
        final y2.r rVar4;
        y2.r rVar5;
        boolean z10;
        k2.r rVar6 = rVar2;
        s8.j.f("icon", str);
        s8.j.f("title", str2);
        s8.j.f("f", aVar);
        rVar6.d0(266165998);
        if (rVar6.g(str)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i19 = i10 | i12;
        if (rVar6.g(str2)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i20 = i19 | i13;
        if (rVar6.g(str3)) {
            i14 = 256;
        } else {
            i14 = 128;
        }
        int i21 = i20 | i14;
        if (rVar6.f(j7)) {
            i15 = 2048;
        } else {
            i15 = 1024;
        }
        int i22 = i21 | i15;
        int i23 = i11 & 16;
        if (i23 != 0) {
            i17 = i22 | 24576;
            rVar3 = rVar;
        } else {
            rVar3 = rVar;
            if (rVar6.g(rVar3)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i17 = i22 | i16;
        }
        if (rVar6.i(aVar)) {
            i18 = 131072;
        } else {
            i18 = 65536;
        }
        int i24 = i17 | i18;
        if ((74899 & i24) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar6.T(i24 & 1, z3)) {
            y2.r rVar7 = y2.o.f9663a;
            if (i23 != 0) {
                rVar5 = rVar7;
            } else {
                rVar5 = rVar7;
                rVar7 = rVar3;
            }
            y2.r rVar8 = rVar5;
            y2.r rVar9 = rVar7;
            y2.r e = j1.d.z(S(X(rVar7, false, null, null, null, aVar, rVar6, 15), pn.b().f1924b, jf.f1826b), 16).e(j1.u1.f5062a);
            j1.h g5 = j1.j.g(10);
            y2.h hVar = y2.c.f9650b0;
            j1.x a10 = j1.w.a(g5, hVar, rVar6, 6);
            int hashCode = Long.hashCode(rVar6.T);
            k2.o1 m10 = rVar6.m();
            y2.r c10 = y2.a.c(rVar6, e);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar6.f0();
            if (rVar6.S) {
                rVar6.l(fVar);
            } else {
                rVar6.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar6, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar6, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar6, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar6, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar6, eVar4);
            int i25 = i24 >> 6;
            J(str, j7, 28, null, null, rVar6, (i24 & 14) | 384 | (i25 & 112), 24);
            j1.x a11 = j1.w.a(j1.j.f5013c, hVar, rVar6, 0);
            int hashCode2 = Long.hashCode(rVar6.T);
            k2.o1 m11 = rVar6.m();
            y2.r c11 = y2.a.c(rVar6, rVar8);
            rVar6.f0();
            if (rVar6.S) {
                rVar6.l(fVar);
            } else {
                rVar6.p0();
            }
            k2.s.D(a11, rVar6, eVar);
            k2.s.D(m11, rVar6, eVar2);
            a1.a.q(hashCode2, rVar6, eVar3, rVar6, dVar);
            k2.s.D(c11, rVar6, eVar4);
            m4.z zVar = q8.f2058a;
            Q(str2, q8.j(21, q8.f2059b), 0L, null, 0, null, true, 0.0f, rVar2, ((i24 >> 3) & 14) | 1572864, 188);
            rVar6 = rVar2;
            if (str3 != null) {
                rVar6.c0(2003561598);
                i(str3, null, q8.e(), 2, null, rVar2, (i25 & 14) | 3072, 18);
                rVar6 = rVar2;
                z10 = false;
            } else {
                z10 = false;
                rVar6.c0(1980901992);
            }
            rVar6.q(z10);
            rVar6.q(true);
            rVar6.q(true);
            rVar4 = rVar9;
        } else {
            rVar6.W();
            rVar4 = rVar3;
        }
        k2.t1 u10 = rVar6.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(str, str2, str3, j7, rVar4, aVar, i10, i11) { // from class: com.oxprobabillity.hardtack.k4
                public final /* synthetic */ String P;
                public final /* synthetic */ String Q;
                public final /* synthetic */ String R;
                public final /* synthetic */ long S;
                public final /* synthetic */ y2.r T;
                public final /* synthetic */ r8.a U;
                public final /* synthetic */ int V;

                {
                    this.V = i11;
                }

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    w5.E(this.P, this.Q, this.R, this.S, this.T, this.U, (k2.r) obj, G, this.V);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void F(float f10, long j7, y2.r rVar, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        long j9;
        rVar2.d0(557909325);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            if (rVar2.d(f10)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i13 | i10;
        } else {
            i12 = i10;
        }
        int i17 = i12 | 16;
        int i18 = i11 & 4;
        if (i18 != 0) {
            i15 = i12 | 400;
        } else {
            if (rVar2.g(rVar)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i15 = i14 | i17;
        }
        if ((i15 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
            } else {
                if (i16 != 0) {
                    f10 = 24;
                }
                j7 = pn.b().f1930i;
                if (i18 != 0) {
                    rVar = y2.o.f9663a;
                }
            }
            long j10 = j7;
            rVar2.r();
            h2.e5.a(j1.u1.m(rVar, f10), j10, (float) 2.5d, 0L, 0, 0.0f, rVar2, 384);
            j9 = j10;
        } else {
            rVar2.W();
            j9 = j7;
        }
        float f11 = f10;
        y2.r rVar3 = rVar;
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new l5(f11, j9, rVar3, i10, i11);
        }
    }

    public static final void G(s2.d dVar, k2.r rVar, int i10) {
        boolean z3;
        u4.m mVar;
        rVar.d0(1113232984);
        int i11 = 1;
        if ((i10 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            k2.r1 r1Var = y3.k0.f9746b;
            Context context = (Context) rVar.k(r1Var);
            k2.r1 r1Var2 = y3.k0.f9745a;
            Configuration configuration = (Configuration) rVar.k(r1Var2);
            List list = jb.f1817a;
            Locale locale = jb.f().f1658b;
            boolean g5 = rVar.g(configuration) | rVar.g(locale);
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            Object obj2 = Q;
            if (g5 || Q == obj) {
                Configuration configuration2 = new Configuration(configuration);
                configuration2.setLocales(new LocaleList(locale));
                configuration2.setLayoutDirection(locale);
                rVar.m0(configuration2);
                obj2 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj2;
            boolean g10 = rVar.g(context) | rVar.g(configuration3);
            Object Q2 = rVar.Q();
            Object obj3 = Q2;
            if (g10 || Q2 == obj) {
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
                contextThemeWrapper.applyOverrideConfiguration(configuration3);
                rVar.m0(contextThemeWrapper);
                obj3 = contextThemeWrapper;
            }
            k2.s1 a10 = r1Var.a((ContextThemeWrapper) obj3);
            k2.s1 a11 = r1Var2.a(configuration3);
            k2.v2 v2Var = y3.e1.f9705n;
            if (jb.f().f1660d) {
                mVar = u4.m.Q;
            } else {
                mVar = u4.m.P;
            }
            k2.s.b(new k2.s1[]{a10, a11, v2Var.a(mVar)}, dVar, rVar, 56);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new u4(dVar, i10, i11);
        }
    }

    public static final void H(float f10, k2.r rVar, int i10, int i11) {
        int i12;
        int i13;
        boolean z3;
        rVar.d0(1040865014);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 48;
        } else if ((i10 & 48) == 0) {
            if (rVar.d(f10)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i12 = i13 | i10;
        } else {
            i12 = i10;
        }
        int i15 = 1;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            if (i14 != 0) {
                f10 = 1.0f;
            }
            WeakHashMap weakHashMap = j1.f2.f4969w;
            j1.q.a(d1.n.e(j1.u1.f(j1.u.f5059b.e(y2.o.f9663a, y2.c.Q).e(j1.u1.f5062a), ((u4.c) rVar.k(y3.e1.f9699h)).t0(j1.u.f(rVar).f4974f.e().f3068b) + 12), f3.i0.c(new c8.j[]{new c8.j(Float.valueOf(0.0f), new f3.s(f3.s.b(f10, pn.b().f1923a))), new c8.j(Float.valueOf(0.6f), new f3.s(f3.s.b(0.85f * f10, pn.b().f1923a))), new c8.j(Float.valueOf(1.0f), new f3.s(f3.s.b(0.0f, pn.b().f1923a)))})), rVar, 0);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new d5(f10, i10, i11, i15);
        }
    }

    public static final void I(String str, y2.r rVar, r8.a aVar, r8.a aVar2, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        y2.r rVar3;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        s8.j.f("text", str);
        s8.j.f("less", aVar);
        s8.j.f("more", aVar2);
        rVar2.d0(1886640682);
        if (rVar2.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10 | 48;
        if ((i10 & 384) == 0) {
            if (rVar2.i(aVar)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i14 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.i(aVar2)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i14 |= i12;
        }
        if ((i14 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i14 & 1, z3)) {
            j1.d0 d0Var = j1.u1.f5062a;
            j1.p1 a10 = j1.n1.a(j1.j.g(8), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, d0Var);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            int i15 = i14;
            Q(str, null, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar2, i14 & 14, 246);
            String F1 = e9.F1("Less", new Object[0], null, null, 28);
            long j7 = pn.b().f1925c;
            float f10 = 44;
            if ((i15 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object Q = rVar2.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (z10 || Q == fVar2) {
                Q = new r4(0, aVar);
                rVar2.m0(Q);
            }
            n("minus", F1, 0L, f10, j7, false, 0.0f, null, (r8.a) Q, rVar2, 3078, 228);
            String F12 = e9.F1("More", new Object[]{"the plus button next to a number"}, null, null, 28);
            long j9 = pn.b().f1925c;
            if ((i15 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q2 = rVar2.Q();
            if (z11 || Q2 == fVar2) {
                Q2 = new r4(1, aVar2);
                rVar2.m0(Q2);
            }
            n("plus", F12, 0L, f10, j9, false, 0.0f, null, (r8.a) Q2, rVar2, 3078, 228);
            rVar2.q(true);
            rVar3 = y2.o.f9663a;
        } else {
            rVar2.W();
            rVar3 = rVar;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new z3(str, rVar3, aVar, aVar2, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void J(final java.lang.String r13, final long r14, float r16, y2.r r17, java.lang.String r18, k2.r r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.J(java.lang.String, long, float, y2.r, java.lang.String, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void K(java.lang.String r13, long r14, float r16, k2.r r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.K(java.lang.String, long, float, k2.r, int, int):void");
    }

    public static final void L(String str, String str2, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        k2.r rVar2;
        boolean z10;
        int i13;
        s8.j.f("title", str);
        s8.j.f("close", aVar);
        rVar.d0(-2031437804);
        if ((i10 & 6) == 0) {
            if (rVar.g(str)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i10 | i13;
        } else {
            i11 = i10;
        }
        if (rVar.g(str2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i11 | i12;
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            if (str2 != null) {
                rVar.c0(1998392721);
                z10 = false;
                h2.g5.a(aVar, s2.i.c(-1093557215, new a1(1, aVar), rVar), null, null, s2.i.c(-242595291, new m2(str, 4), rVar), s2.i.c(1043887014, new m2(str2, 5), rVar), null, pn.b().f1924b, 0L, 0L, 0L, 0.0f, null, rVar, 1769526, 16028);
                rVar2 = rVar;
            } else {
                rVar2 = rVar;
                z10 = false;
                rVar2.c0(1820813838);
            }
            rVar2.q(z10);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new p4(str, str2, aVar, i10, 1);
        }
    }

    public static final void M(final int i10, final float f10, final s2.d dVar, k2.r rVar, final int i11) {
        boolean z3;
        boolean z10;
        int i12;
        rVar.d0(-440918637);
        int i13 = i11 | 54;
        boolean z11 = false;
        if ((i13 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            f10 = 12;
            if (((u4.c) rVar.k(y3.e1.f9699h)).j() > 1.6f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (((Configuration) rVar.k(y3.k0.f9745a)).screenWidthDp >= 700) {
                z11 = true;
            }
            if (z10) {
                i12 = 1;
            } else if (z11) {
                i12 = 3;
            } else {
                i12 = 2;
            }
            boolean e = rVar.e(i12);
            Object Q = rVar.Q();
            if (e || Q == k2.m.f5607a) {
                Q = new u5(f10, i12);
                rVar.m0(Q);
            }
            v3.n0 n0Var = (v3.n0) Q;
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, y2.o.f9663a);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(n0Var, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            dVar.e(rVar, 6);
            rVar.q(true);
            i10 = 2;
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(i10, f10, dVar, i11) { // from class: com.oxprobabillity.hardtack.g5
                public final /* synthetic */ int P;
                public final /* synthetic */ float Q;
                public final /* synthetic */ s2.d R;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(385);
                    w5.M(this.P, this.Q, this.R, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void N(String str, boolean z3, y2.r rVar, r8.c cVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        boolean z10;
        y2.r rVar3;
        boolean z11;
        int i13;
        k2.r rVar4 = rVar2;
        s8.j.f("text", str);
        s8.j.f("change", cVar);
        rVar4.d0(815647330);
        if (rVar4.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar4.h(z3)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12 | 384;
        if ((i10 & 3072) == 0) {
            if (rVar4.i(cVar)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i15 |= i13;
        }
        int i16 = i15;
        boolean z12 = false;
        if ((i16 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar4.T(i16 & 1, z10)) {
            y2.r h6 = j1.u1.h(j1.u1.f5062a, 48, 0.0f, 2);
            Object Q = rVar4.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new h1.k();
                rVar4.m0(Q);
            }
            h1.k kVar = (h1.k) Q;
            f4.j jVar = new f4.j(2);
            if ((i16 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i16 & 112) == 32) {
                z12 = true;
            }
            boolean z13 = z11 | z12;
            Object Q2 = rVar4.Q();
            if (z13 || Q2 == fVar) {
                Q2 = new w4(0, cVar, z3);
                rVar4.m0(Q2);
            }
            y2.r k10 = d1.n.k(h6, kVar, null, false, jVar, (r8.a) Q2, 12);
            j1.p1 a10 = j1.n1.a(j1.j.f5016g, y2.c.Z, rVar4, 54);
            int hashCode = Long.hashCode(rVar4.T);
            k2.o1 m10 = rVar4.m();
            y2.r c10 = y2.a.c(rVar4, k10);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar2);
            } else {
                rVar4.p0();
            }
            k2.s.D(a10, rVar4, x3.g.f9320f);
            k2.s.D(m10, rVar4, x3.g.e);
            k2.s.u(rVar4, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar4, x3.g.f9322h);
            k2.s.D(c10, rVar4, x3.g.f9319d);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            Q(str, null, 0L, j1.d.D(new j1.b1(1.0f, true), 0.0f, 0.0f, 12, 0.0f, 11), 0, null, false, 0.0f, rVar2, i16 & 14, 246);
            rVar4 = rVar2;
            h2.v6.a(z3, cVar, null, false, null, rVar4, ((i16 >> 3) & 14) | ((i16 >> 6) & 112), 124);
            rVar4.q(true);
            rVar3 = y2.o.f9663a;
        } else {
            rVar4.W();
            rVar3 = rVar;
        }
        k2.t1 u10 = rVar4.u();
        if (u10 != null) {
            u10.f5679d = new x4(str, z3, rVar3, cVar, i10, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void O(final com.oxprobabillity.hardtack.sn r16, float r17, r8.f r18, final r8.f r19, k2.r r20, final int r21, final int r22) {
        /*
            r1 = r16
            r4 = r19
            r13 = r20
            r0 = r21
            java.lang.String r2 = "tool"
            s8.j.f(r2, r1)
            java.lang.String r2 = "content"
            s8.j.f(r2, r4)
            r2 = -102976009(0xfffffffff9dcb5f7, float:-1.432495E35)
            r13.d0(r2)
            r2 = r22 & 2
            if (r2 == 0) goto L22
            r3 = r0 | 48
            r5 = r3
            r3 = r17
            goto L38
        L22:
            r3 = r0 & 48
            if (r3 != 0) goto L35
            r3 = r17
            boolean r5 = r13.d(r3)
            if (r5 == 0) goto L31
            r5 = 32
            goto L33
        L31:
            r5 = 16
        L33:
            r5 = r5 | r0
            goto L38
        L35:
            r3 = r17
            r5 = r0
        L38:
            r6 = r22 & 4
            if (r6 == 0) goto L41
            r5 = r5 | 384(0x180, float:5.38E-43)
        L3e:
            r7 = r18
            goto L53
        L41:
            r7 = r0 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L3e
            r7 = r18
            boolean r8 = r13.i(r7)
            if (r8 == 0) goto L50
            r8 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r8 = 128(0x80, float:1.8E-43)
        L52:
            r5 = r5 | r8
        L53:
            r8 = r5 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r8 == r9) goto L5b
            r8 = 1
            goto L5c
        L5b:
            r8 = 0
        L5c:
            r9 = r5 & 1
            boolean r8 = r13.T(r9, r8)
            if (r8 == 0) goto L9e
            if (r2 == 0) goto L6b
            r2 = 20
            float r2 = (float) r2
            r7 = r2
            goto L6c
        L6b:
            r7 = r3
        L6c:
            if (r6 == 0) goto L73
            s2.d r2 = com.oxprobabillity.hardtack.x5.f2358g
            r8 = r2
        L71:
            r2 = r5
            goto L76
        L73:
            r8 = r18
            goto L71
        L76:
            java.lang.String r5 = r1.b()
            com.oxprobabillity.hardtack.e r3 = new com.oxprobabillity.hardtack.e
            r6 = 3
            r3.<init>(r6, r4, r1)
            r6 = 1267199739(0x4b87eefb, float:1.7817078E7)
            s2.d r12 = s2.i.c(r6, r3, r13)
            int r2 = r2 << 3
            r3 = r2 & 896(0x380, float:1.256E-42)
            r6 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r6
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r14 = r3 | r2
            r15 = 114(0x72, float:1.6E-43)
            r6 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            w(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r7
            r3 = r8
            goto La4
        L9e:
            r20.W()
            r2 = r3
            r3 = r18
        La4:
            k2.t1 r7 = r20.u()
            if (r7 == 0) goto Lb5
            com.oxprobabillity.hardtack.o4 r0 = new com.oxprobabillity.hardtack.o4
            r5 = r21
            r6 = r22
            r0.<init>()
            r7.f5679d = r0
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.O(com.oxprobabillity.hardtack.sn, float, r8.f, r8.f, k2.r, int, int):void");
    }

    public static final void P(s2.d dVar, k2.r rVar, int i10) {
        boolean z3;
        rVar.d0(1159088827);
        if ((i10 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            k2.s.a(y3.e1.f9705n.a(u4.m.P), dVar, rVar, 56);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new u4(dVar, i10, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Q(final java.lang.String r37, i4.p0 r38, long r39, y2.r r41, int r42, t4.k r43, boolean r44, float r45, k2.r r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.Q(java.lang.String, i4.p0, long, y2.r, int, t4.k, boolean, float, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void R(java.lang.String r15, java.lang.String r16, long r17, i4.p0 r19, k2.r r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.R(java.lang.String, java.lang.String, long, i4.p0, k2.r, int, int):void");
    }

    public static final y2.r S(y2.r rVar, long j7, float f10) {
        s8.j.f("$this$card", rVar);
        return d1.n.f(c3.h.a(rVar, r1.e.a(f10)), j7, f3.y.f3602b);
    }

    public static final y2.r T(y2.r rVar, float f10) {
        s8.j.f("<this>", rVar);
        return f3.y.n(rVar, new c5(f10, 0));
    }

    public static final i4.p0 U(i4.p0 p0Var) {
        return i4.p0.a(p0Var, 0L, 0L, null, null, 0L, null, 0, 1, 0L, null, 16711679);
    }

    public static final y2.r V(y2.r rVar, String str) {
        s8.j.f("<this>", rVar);
        s8.j.f("tag", str);
        return y3.f0.q(rVar, str);
    }

    public static final long W(long j7, k2.r rVar) {
        Object Q = rVar.Q();
        k2.f fVar = k2.m.f5607a;
        if (Q == fVar) {
            Q = new k2.h1(System.currentTimeMillis());
            rVar.m0(Q);
        }
        k2.h1 h1Var = (k2.h1) Q;
        Long valueOf = Long.valueOf(j7);
        Object Q2 = rVar.Q();
        if (Q2 == fVar) {
            Q2 = new v5(j7, h1Var, (h8.c) null, 0);
            rVar.m0(Q2);
        }
        k2.s.h(valueOf, rVar, (r8.e) Q2);
        return h1Var.h();
    }

    public static final y2.r X(y2.r rVar, boolean z3, String str, f4.j jVar, r8.a aVar, r8.a aVar2, k2.r rVar2, int i10) {
        String str2;
        f4.j jVar2;
        r8.a aVar3;
        float f10;
        s8.j.f("$this$tap", rVar);
        s8.j.f("f", aVar2);
        if ((i10 & 1) != 0) {
            z3 = true;
        }
        boolean z10 = z3;
        if ((i10 & 2) != 0) {
            str2 = null;
        } else {
            str2 = str;
        }
        if ((i10 & 4) != 0) {
            jVar2 = null;
        } else {
            jVar2 = jVar;
        }
        if ((i10 & 8) != 0) {
            aVar3 = null;
        } else {
            aVar3 = aVar;
        }
        Object Q = rVar2.Q();
        if (Q == k2.m.f5607a) {
            Q = new h1.k();
            rVar2.m0(Q);
        }
        h1.k kVar = (h1.k) Q;
        if (((Boolean) f2.a.f(kVar, rVar2).getValue()).booleanValue()) {
            f10 = 0.6f;
        } else {
            f10 = 1.0f;
        }
        y2.r T = T(rVar, f10);
        if (aVar3 == null) {
            return d1.n.j(T, kVar, null, z10, str2, jVar2, aVar2);
        }
        return d1.n.m(T, kVar, z10, str2, jVar2, aVar3, aVar2, 416);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r28, java.lang.String r29, java.lang.String r30, boolean r31, java.lang.String r32, r8.a r33, r8.a r34, k2.r r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.a(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, r8.a, r8.a, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.String r23, boolean r24, r8.f r25, k2.r r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.b(java.lang.String, boolean, r8.f, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(java.lang.String r39, java.lang.String r40, java.lang.String r41, long r42, y2.r r44, k2.r r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.c(java.lang.String, java.lang.String, java.lang.String, long, y2.r, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final java.lang.String r26, java.lang.String r27, long r28, long r30, boolean r32, boolean r33, boolean r34, m4.z r35, y2.r r36, final r8.a r37, k2.r r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.d(java.lang.String, java.lang.String, long, long, boolean, boolean, boolean, m4.z, y2.r, r8.a, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(y2.r r10, long r11, float r13, final s2.d r14, k2.r r15, final int r16, final int r17) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.e(y2.r, long, float, s2.d, k2.r, int, int):void");
    }

    public static final void f(h1 h1Var, y2.r rVar, boolean z3, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        boolean z10;
        String a10;
        int i14;
        rVar2.d0(2033968328);
        if ((i10 & 6) == 0) {
            if (rVar2.e(h1Var.ordinal())) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i12 = i14 | i10;
        } else {
            i12 = i10;
        }
        int i15 = i12 | 48;
        int i16 = i11 & 4;
        if (i16 != 0) {
            i15 = i12 | 432;
        } else if ((i10 & 384) == 0) {
            if (rVar2.h(z3)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i15 |= i13;
        }
        if ((i15 & 147) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i15 & 1, z10)) {
            if (i16 != 0) {
                z3 = false;
            }
            ag agVar = (ag) rVar2.k(f2323a);
            j1.d0 d0Var = j1.u1.f5062a;
            boolean g5 = rVar2.g(agVar);
            Object Q = rVar2.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new s(agVar, 9);
                rVar2.m0(Q);
            }
            y2.r V = V(j1.u1.h(X(d0Var, false, null, null, null, (r8.a) Q, rVar2, 15), 32, 0.0f, 2), "caution");
            j1.p1 a11 = j1.n1.a(j1.j.g(8), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, V);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(aVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            J("info.circle", pn.b().f1927f, 17, null, null, rVar2, 390, 24);
            if (z3) {
                if (h1Var == h1.T) {
                    a10 = e9.F1("This book is for information only, not medical advice. It can be out of date or wrong, and it does not replace a doctor. You alone are responsible for what you do with it.", new Object[0], null, null, 28);
                } else {
                    a10 = e9.F1("This book is for information only. It can be out of date or wrong, so check important things in another place too. You alone are responsible for what you do with it.", new Object[0], null, null, 28);
                }
            } else {
                a10 = h1Var.a();
            }
            String str = a10;
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            m4.z zVar = q8.f2058a;
            i(str, b1Var, q8.e(), 0, null, rVar2, 0, 24);
            rVar2.q(true);
            rVar = y2.o.f9663a;
        } else {
            rVar2.W();
        }
        y2.r rVar3 = rVar;
        boolean z11 = z3;
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new c4(h1Var, rVar3, z11, i10, i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final java.lang.String r18, java.lang.String r19, boolean r20, y2.r r21, final r8.a r22, k2.r r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.g(java.lang.String, java.lang.String, boolean, y2.r, r8.a, k2.r, int, int):void");
    }

    public static final void h(String str, List list, String str2, r8.a aVar, r8.c cVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        int i13;
        int i14;
        s8.j.f("title", str);
        s8.j.f("close", aVar);
        s8.j.f("pick", cVar);
        rVar.d0(-1232486469);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i15 = i11 | i10;
        if (rVar.i(list)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i16 = i15 | i12;
        if ((i10 & 384) == 0) {
            if (rVar.g(str2)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i16 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.i(cVar)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i16 |= i13;
        }
        if ((i16 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i16 & 1, z3)) {
            D(aVar, false, s2.i.c(-1240938083, new m3(list, str, cVar, aVar, str2), rVar), rVar, 390);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b1.u1(str, list, str2, aVar, cVar, i10, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(java.lang.String r13, y2.r r14, i4.p0 r15, int r16, t4.k r17, k2.r r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.i(java.lang.String, y2.r, i4.p0, int, t4.k, k2.r, int, int):void");
    }

    public static final void j(String str, String str2, String str3, y2.r rVar, r8.a aVar, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        y2.r rVar3;
        int i14;
        int i15;
        boolean z3;
        r8.a aVar2;
        y2.r rVar4;
        y2.r rVar5;
        k2.r rVar6 = rVar2;
        s8.j.f("title", str2);
        s8.j.f("text", str3);
        rVar6.d0(1336289182);
        if (rVar6.g(str2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i16 = i10 | i12;
        if (rVar6.g(str3)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i17 = i16 | i13;
        int i18 = i11 & 8;
        if (i18 != 0) {
            i15 = i17 | 3072;
            rVar3 = rVar;
        } else {
            rVar3 = rVar;
            if (rVar6.g(rVar3)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i15 = i17 | i14;
        }
        int i19 = i15 | 221184;
        if ((74899 & i19) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar6.T(i19 & 1, z3)) {
            if (i18 != 0) {
                rVar5 = y2.o.f9663a;
            } else {
                rVar5 = rVar3;
            }
            Object Q = rVar6.Q();
            if (Q == k2.m.f5607a) {
                Q = new i3(3);
                rVar6.m0(Q);
            }
            r8.a aVar3 = (r8.a) Q;
            y2.r z10 = j1.d.z(rVar5.e(j1.u1.f5062a), 28);
            j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9651c0, rVar6, 54);
            int hashCode = Long.hashCode(rVar6.T);
            k2.o1 m10 = rVar6.m();
            y2.r c10 = y2.a.c(rVar6, z10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar6.f0();
            if (rVar6.S) {
                rVar6.l(fVar);
            } else {
                rVar6.p0();
            }
            k2.s.D(a10, rVar6, x3.g.f9320f);
            k2.s.D(m10, rVar6, x3.g.e);
            k2.s.u(rVar6, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar6, x3.g.f9322h);
            k2.s.D(c10, rVar6, x3.g.f9319d);
            J(str, pn.b().f1927f, 38, null, null, rVar2, 390, 24);
            Q(str2, q8.j(24, q8.f2059b), 0L, null, 0, new t4.k(3), false, 0.0f, rVar2, (i19 >> 3) & 14, 220);
            i(str3, null, null, 0, new t4.k(3), rVar2, (i19 >> 6) & 14, 14);
            rVar6 = rVar2;
            rVar6.c0(960703386);
            rVar6.q(false);
            rVar6.q(true);
            aVar2 = aVar3;
            rVar4 = rVar5;
        } else {
            rVar6.W();
            aVar2 = aVar;
            rVar4 = rVar3;
        }
        k2.t1 u10 = rVar6.u();
        if (u10 != null) {
            u10.f5679d = new b1.u1(str, str2, str3, rVar4, aVar2, i10, i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(final java.lang.String r40, final java.lang.String r41, final y2.r r42, i4.p0 r43, boolean r44, int r45, int r46, int r47, int r48, r8.a r49, final r8.c r50, k2.r r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.k(java.lang.String, java.lang.String, y2.r, i4.p0, boolean, int, int, int, int, r8.a, r8.c, k2.r, int, int, int):void");
    }

    public static final void l(String str, r8.f fVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        r8.f fVar2 = fVar;
        s8.j.f("title", str);
        rVar.d0(65250396);
        if ((i10 & 6) == 0) {
            if (rVar.g(str)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i10 | i13;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(fVar2)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        int i14 = i11;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            y2.r D = j1.d.D(j1.u1.f5062a, 0.0f, 14, 0.0f, 4, 5);
            j1.p1 a10 = j1.n1.a(j1.j.f5016g, y2.c.Z, rVar, 54);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, D);
            x3.h.O.getClass();
            x3.f fVar3 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar3);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            m4.z zVar = q8.f2058a;
            i4.p0 j7 = q8.j(42, q8.f2060c);
            y2.r a11 = j1.q1.a();
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new b9.f(27);
                rVar.m0(Q);
            }
            Q(str, j7, 0L, f4.p.b(a11, false, (r8.c) Q), 0, null, false, 0.0f, rVar, i14 & 14, 244);
            int i15 = (i14 << 6) & 7168;
            j1.p1 a12 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar, 0);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, y2.o.f9663a);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar3);
            } else {
                rVar.p0();
            }
            k2.s.D(a12, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            fVar2 = fVar;
            fVar2.c(j1.r1.f5049a, rVar, Integer.valueOf(((i15 >> 6) & 112) | 6));
            rVar.q(true);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b1.j1(str, fVar2, i10, 2);
        }
    }

    public static final void m(List list, r8.a aVar, y2.r rVar, s2.d dVar, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        y2.r rVar3;
        int i14;
        int i15;
        boolean z3;
        s2.d dVar2;
        y2.r rVar4;
        y2.r rVar5;
        List list2 = list;
        s8.j.f("acts", list2);
        s8.j.f("tap", aVar);
        rVar2.d0(460115352);
        if (rVar2.i(list2)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i16 = i10 | i12;
        if (rVar2.i(aVar)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i17 = i16 | i13;
        int i18 = i11 & 4;
        if (i18 != 0) {
            i15 = i17 | 384;
            rVar3 = rVar;
        } else {
            rVar3 = rVar;
            if (rVar2.g(rVar3)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i15 = i17 | i14;
        }
        if ((i15 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            y2.o oVar = y2.o.f9663a;
            if (i18 != 0) {
                rVar5 = oVar;
            } else {
                rVar5 = rVar3;
            }
            y2.j jVar = y2.c.P;
            v3.n0 d10 = j1.q.d(jVar, false);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, oVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(d10, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar2, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar3);
            x3.d dVar3 = x3.g.f9322h;
            k2.s.z(rVar2, dVar3);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            Object Q = rVar2.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (Q == fVar2) {
                Q = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar2) {
                Q2 = new u(16, z0Var, false);
                rVar2.m0(Q2);
            }
            int i19 = i15;
            y2.r X = X(rVar5, false, null, null, (r8.a) Q2, aVar, rVar2, 7);
            v3.n0 d11 = j1.q.d(jVar, false);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, X);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(d11, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar3);
            k2.s.D(c11, rVar2, eVar4);
            dVar2 = dVar;
            dVar2.e(rVar2, 6);
            rVar2.q(true);
            boolean booleanValue = ((Boolean) z0Var.getValue()).booleanValue();
            Object Q3 = rVar2.Q();
            if (Q3 == fVar2) {
                Q3 = new u(17, z0Var, false);
                rVar2.m0(Q3);
            }
            list2 = list;
            t(booleanValue, (r8.a) Q3, list2, rVar2, ((i19 << 6) & 896) | 48);
            rVar2.q(true);
            rVar4 = rVar5;
        } else {
            dVar2 = dVar;
            rVar2.W();
            rVar4 = rVar3;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new z3(list2, aVar, rVar4, dVar2, i10, i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(final java.lang.String r24, final java.lang.String r25, long r26, float r28, long r29, boolean r31, float r32, y2.r r33, final r8.a r34, k2.r r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.n(java.lang.String, java.lang.String, long, float, long, boolean, float, y2.r, r8.a, k2.r, int, int):void");
    }

    public static final void o(int i10, int i11, k2.r rVar, boolean z3) {
        int i12;
        int i13;
        boolean z10;
        rVar.d0(-1263860425);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i13 = i10 | 6;
        } else {
            if (rVar.h(z3)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i13 = i12 | i10;
        }
        boolean z11 = false;
        if ((i13 & 3) != 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i13 & 1, z10)) {
            if (i14 != 0) {
                z3 = true;
            }
            View view = (View) rVar.k(y3.k0.f9749f);
            Boolean valueOf = Boolean.valueOf(z3);
            boolean i15 = rVar.i(view);
            if ((i13 & 14) == 4) {
                z11 = true;
            }
            boolean z12 = i15 | z11;
            Object Q = rVar.Q();
            if (z12 || Q == k2.m.f5607a) {
                Q = new c.d(view, z3, 1);
                rVar.m0(Q);
            }
            k2.s.d(valueOf, (r8.c) Q, rVar);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new q5(i10, i11, 0, z3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final float r17, final x8.a r18, final java.lang.String r19, y2.r r20, int r21, boolean r22, final r8.c r23, k2.r r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.p(float, x8.a, java.lang.String, y2.r, int, boolean, r8.c, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, r8.c r21, k2.r r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.q(java.lang.String, java.lang.String, java.lang.String, int, r8.c, k2.r, int, int):void");
    }

    public static final void r(float f10, k2.r rVar, int i10, int i11) {
        int i12;
        int i13;
        boolean z3;
        rVar.d0(1052311095);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            if (rVar.d(f10)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i13 | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            if (i14 != 0) {
                f10 = 0;
            }
            float f11 = f10;
            j1.q.a(d1.n.f(j1.u1.f(j1.d.D(y2.o.f9663a, f11, 0.0f, 0.0f, 0.0f, 14).e(j1.u1.f5062a), 1), pn.b().f1926d, f3.y.f3602b), rVar, 0);
            f10 = f11;
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new d5(f10, i10, i11, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(java.lang.String r25, boolean r26, r8.f r27, l1.w r28, r8.e r29, r8.e r30, r8.c r31, k2.r r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.s(java.lang.String, boolean, r8.f, l1.w, r8.e, r8.e, r8.c, k2.r, int, int):void");
    }

    public static final void t(boolean z3, r8.a aVar, List list, k2.r rVar, int i10) {
        int i11;
        boolean z10;
        int i12;
        int i13;
        int i14;
        s8.j.f("close", aVar);
        s8.j.f("acts", list);
        rVar.d0(1090459798);
        if ((i10 & 6) == 0) {
            if (rVar.h(z3)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(aVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(list)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        if ((i11 & 147) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            h2.p.a(z3, aVar, null, 0L, null, null, r1.e.a(16), pn.b().f1925c, 0.0f, 0.0f, s2.i.c(747007227, new e(2, list, aVar), rVar), rVar, i11 & 126);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a4(z3, aVar, list, i10, 0);
        }
    }

    public static final void u(String str, String str2, List list, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        String str3;
        List list2 = list;
        s8.j.f("label", str);
        s8.j.f("acts", list2);
        rVar.d0(-1367014564);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i10 | i11 | 48;
        if (rVar.i(list2)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i14 = i13 | i12;
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, y2.o.f9663a);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            Object Q = rVar.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (Q == fVar2) {
                Q = k2.s.x(Boolean.FALSE);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar2) {
                Q2 = new u(14, z0Var, false);
                rVar.m0(Q2);
            }
            n("ellipsis", str, 0L, 0.0f, 0L, false, 0.0f, null, (r8.a) Q2, rVar, 100663302 | ((i14 << 3) & 112), 252);
            boolean booleanValue = ((Boolean) z0Var.getValue()).booleanValue();
            Object Q3 = rVar.Q();
            if (Q3 == fVar2) {
                Q3 = new u(15, z0Var, false);
                rVar.m0(Q3);
            }
            list2 = list;
            t(booleanValue, (r8.a) Q3, list2, rVar, (i14 & 896) | 48);
            rVar.q(true);
            str3 = "ellipsis";
        } else {
            rVar.W();
            str3 = str2;
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new k(str, str3, list2, i10, 3);
        }
    }

    public static final void v(Object obj, r8.a aVar, r8.a aVar2, k2.r rVar, int i10, int i11) {
        int i12;
        boolean z3;
        boolean z10;
        int i13;
        rVar.d0(-1191804198);
        int i14 = i10 | 6;
        if ((i10 & 48) == 0) {
            if (rVar.i(aVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i14 |= i13;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i14 |= 384;
        } else if ((i10 & 384) == 0) {
            if (rVar.i(aVar2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i14 |= i12;
        }
        boolean z11 = false;
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            k2.f fVar = k2.m.f5607a;
            if (i15 != 0) {
                Object Q = rVar.Q();
                if (Q == fVar) {
                    Q = new i3(3);
                    rVar.m0(Q);
                }
                aVar2 = (r8.a) Q;
            }
            if ((i14 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i14 & 112) == 32) {
                z11 = true;
            }
            boolean z12 = z10 | z11;
            Object Q2 = rVar.Q();
            if (z12 || Q2 == fVar) {
                Q2 = new i5(aVar2, aVar, 0);
                rVar.m0(Q2);
            }
            obj = c8.a0.f1343a;
            k2.s.d(obj, (r8.c) Q2, rVar);
        } else {
            rVar.W();
        }
        Object obj2 = obj;
        r8.a aVar3 = aVar2;
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j5(obj2, aVar, aVar3, i10, i11, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03d8  */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void w(final java.lang.String r23, boolean r24, float r25, r8.f r26, d1.t1 r27, r8.e r28, r8.e r29, final r8.f r30, k2.r r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.w(java.lang.String, boolean, float, r8.f, d1.t1, r8.e, r8.e, r8.f, k2.r, int, int):void");
    }

    public static final void x(String str, String str2, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        k2.r rVar2 = rVar;
        s8.j.f("label", str);
        s8.j.f("value", str2);
        s8.j.f("f", aVar);
        rVar2.d0(-113346496);
        if (rVar2.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if ((i10 & 48) == 0) {
            if (rVar2.g(str2)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i14 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.i(aVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i14 |= i12;
        }
        int i15 = i14;
        if ((i15 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            y2.r h6 = j1.u1.h(X(j1.u1.f5062a, false, null, null, null, aVar, rVar2, 15), 48, 0.0f, 2);
            j1.f fVar = j1.j.f5016g;
            y2.i iVar = y2.c.Z;
            j1.p1 a10 = j1.n1.a(fVar, iVar, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, h6);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar2, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar2, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            Q(str, null, 0L, null, 0, null, false, 0.0f, rVar2, i15 & 14, 254);
            j1.p1 a11 = j1.n1.a(j1.j.f5011a, iVar, rVar2, 48);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, y2.o.f9663a);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar4);
            Q(str2, null, pn.b().f1930i, null, 1, null, false, 0.0f, rVar2, ((i15 >> 3) & 14) | 24576, 234);
            J("chevron.right", pn.b().f1927f, 20, null, null, rVar, 390, 24);
            rVar2 = rVar;
            rVar2.q(true);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new p4(str, str2, aVar, i10, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void y(final java.lang.String r19, java.lang.String r20, boolean r21, boolean r22, y2.r r23, final r8.a r24, k2.r r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.y(java.lang.String, java.lang.String, boolean, boolean, y2.r, r8.a, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void z(final java.lang.String r27, final java.lang.String r28, y2.r r29, java.lang.String r30, r8.a r31, r8.c r32, k2.r r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.w5.z(java.lang.String, java.lang.String, y2.r, java.lang.String, r8.a, r8.c, k2.r, int, int):void");
    }
}
