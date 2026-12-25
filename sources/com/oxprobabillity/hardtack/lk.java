package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class lk {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f1908a = d8.l.q0(new String[]{"png", "jpg", "jpeg", "gif", "ico", "pdf", "zip", "gz", "ttf", "woff", "woff2", "bin", "o", "a", "so", "wav", "mp3", "mp4", "stl", "step", "fcstd", "webp"});

    public static final void a(String str, String str2, Integer num, k2.r rVar, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        s8.j.f("id", str);
        rVar.d0(974431281);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar.g(str2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if (rVar.g(num)) {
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
        if (rVar.T(i16 & 1, z3)) {
            g(str, a9.n.u0(str2, '/', str2), s2.i.c(-754527863, new e(18, str2, num), rVar), rVar, (i16 & 14) | 384);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new k(str, str2, num, i10, 6);
        }
    }

    public static final void b(t3 t3Var, np npVar, Integer num, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        np npVar2;
        boolean z10;
        Object obj;
        l1.w wVar;
        k2.z0 z0Var;
        int i12;
        k2.z0 z0Var2;
        k2.z0 z0Var3;
        k2.z0 z0Var4;
        boolean z11;
        l1.w wVar2;
        int i13;
        int i14;
        int i15;
        rVar.d0(690226564);
        if ((i10 & 6) == 0) {
            if (rVar.i(t3Var)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(npVar)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar.g(num)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj2 = k2.m.f5607a;
            if (Q == obj2) {
                Q = k2.s.x(d8.v.P);
                rVar.m0(Q);
            }
            k2.z0 z0Var5 = (k2.z0) Q;
            Object Q2 = rVar.Q();
            h8.c cVar = null;
            if (Q2 == obj2) {
                Q2 = k2.s.x(null);
                rVar.m0(Q2);
            }
            k2.z0 z0Var6 = (k2.z0) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == obj2) {
                Q3 = k2.s.x(null);
                rVar.m0(Q3);
            }
            k2.z0 z0Var7 = (k2.z0) Q3;
            Object Q4 = rVar.Q();
            if (Q4 == obj2) {
                Q4 = k2.s.x(Boolean.TRUE);
                rVar.m0(Q4);
            }
            k2.z0 z0Var8 = (k2.z0) Q4;
            Object Q5 = rVar.Q();
            if (Q5 == obj2) {
                Q5 = k2.s.x(BuildConfig.FLAVOR);
                rVar.m0(Q5);
            }
            k2.z0 z0Var9 = (k2.z0) Q5;
            String str = npVar.f1970a;
            String u02 = a9.n.u0(str, '/', str);
            l1.w a10 = l1.z.a(0, 3, rVar);
            long j7 = pn.b().f1937p;
            int i16 = i11;
            long j9 = pn.b().f1935n;
            long j10 = pn.b().f1927f;
            boolean i17 = rVar.i(t3Var);
            if ((i16 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            String str2 = u02;
            boolean g5 = z10 | i17 | rVar.g(str2) | rVar.f(j7) | rVar.f(j9) | rVar.f(j10);
            Object Q6 = rVar.Q();
            if (!g5 && Q6 != obj2) {
                z0Var3 = z0Var6;
                obj = obj2;
                wVar = a10;
                z0Var2 = z0Var7;
                z0Var = z0Var8;
                i12 = i16;
                z0Var4 = z0Var9;
                npVar2 = npVar;
            } else {
                obj = obj2;
                wVar = a10;
                z0Var = z0Var8;
                i12 = i16;
                Object ikVar = new ik(t3Var, npVar, str2, j7, j9, j10, z0Var7, z0Var6, z0Var9, z0Var5, null);
                npVar2 = npVar;
                str2 = str2;
                z0Var2 = z0Var7;
                z0Var3 = z0Var6;
                z0Var4 = z0Var9;
                rVar.m0(ikVar);
                Q6 = ikVar;
            }
            k2.s.h(npVar2, rVar, (r8.e) Q6);
            Integer valueOf = Integer.valueOf(((List) z0Var5.getValue()).size());
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            l1.w wVar3 = wVar;
            boolean g10 = rVar.g(wVar3) | z11;
            Object Q7 = rVar.Q();
            if (!g10 && Q7 != obj) {
                wVar2 = wVar3;
            } else {
                wVar2 = wVar3;
                Object e0Var = new a1.e0(num, wVar2, z0Var5, cVar, 8);
                z0Var5 = z0Var5;
                rVar.m0(e0Var);
                Q7 = e0Var;
            }
            k2.s.h(valueOf, rVar, (r8.e) Q7);
            y2.r f10 = d1.n.f(j1.u1.f5064c, pn.b().f1923a, f3.y.f3602b);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, f10);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            k2.z0 z0Var10 = z0Var;
            String str3 = str2;
            w5.b(str3, false, s2.i.c(-919688968, new o3(z0Var10, z0Var4, 1), rVar), rVar, 384, 2);
            Bitmap bitmap = (Bitmap) z0Var3.getValue();
            if (bitmap == null) {
                rVar.c0(-1957540936);
            } else {
                rVar.c0(-1957540935);
                d1.n.c(new f3.f(bitmap), str3, j1.d.z(j1.u1.f5062a, 16), null, rVar, 384, 248);
            }
            rVar.q(false);
            String str4 = (String) z0Var2.getValue();
            if (str4 == null) {
                rVar.c0(-1957455624);
            } else {
                rVar.c0(-1957455623);
                w5.j("doc.questionmark", str3, str4, null, null, rVar, 6, 56);
            }
            rVar.q(false);
            d1.t1 q8 = d1.n.q(rVar);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            d2.f1.c(new j1.b1(1.0f, true), s2.i.c(-116669539, new gk(q8, wVar2, num, z0Var10, z0Var5), rVar), rVar, 48, 0);
            rVar.q(true);
        } else {
            npVar2 = npVar;
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(t3Var, npVar2, num, i10, 1);
        }
    }

    public static final void c(String str, String str2, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        String u02;
        of ofVar;
        int i12;
        s8.j.f("id", str);
        rVar.d0(1532857139);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if ((i10 & 48) == 0) {
            if (rVar.g(str2)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i13 |= i12;
        }
        int i14 = 0;
        if ((i13 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            if (str2.length() == 0) {
                nb nbVar = nb.f1948a;
                ab j7 = nb.j(str);
                if (j7 == null || (ofVar = j7.f1444a) == null || (u02 = ofVar.b()) == null) {
                    u02 = e9.F1("Code", new Object[0], null, null, 28);
                }
            } else {
                u02 = a9.n.u0(str2, '/', str2);
            }
            g(str, u02, s2.i.c(1802672779, new fk(i14, str, str2, u02), rVar), rVar, (i13 & 14) | 384);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b1.j1(str, str2, i10, 5);
        }
    }

    public static final void d(String str, t3 t3Var, String str2, String str3, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        Object obj;
        b9 b9Var;
        Object obj2;
        boolean z10;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        int i15;
        t3 t3Var2 = t3Var;
        rVar.d0(916905475);
        if ((i10 & 6) == 0) {
            if (rVar.g(str)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(t3Var2)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar.g(str2)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.g(str3)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        int i16 = i11;
        if ((i16 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i16 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj3 = k2.m.f5607a;
            if (Q == obj3) {
                Q = new rj(2);
                rVar.m0(Q);
            }
            b9 b9Var2 = (b9) p.i("folder", (r8.a) Q, rVar, 54);
            Object obj4 = (ag) rVar.k(w5.f2323a);
            Object obj5 = (s3) t3Var2.f2212b.get(str2);
            if (obj5 == null) {
                obj5 = new s3();
            }
            boolean g5 = rVar.g(b9Var2) | rVar.i(obj5) | rVar.i(t3Var2);
            Object Q2 = rVar.Q();
            if (!g5 && Q2 != obj3) {
                obj = obj3;
                obj2 = obj4;
                b9Var = b9Var2;
            } else {
                Object obj6 = obj5;
                obj = obj3;
                b9Var = b9Var2;
                obj2 = obj4;
                Object fVar = new b1.f(b9Var, obj6, t3Var2, (h8.c) null, 8);
                obj5 = obj6;
                t3Var2 = t3Var2;
                rVar.m0(fVar);
                Q2 = fVar;
            }
            k2.s.h(c8.a0.f1343a, rVar, (r8.e) Q2);
            String b10 = b9Var.b();
            Boolean valueOf = Boolean.valueOf(b9Var.a());
            boolean g10 = rVar.g(b9Var) | rVar.i(t3Var2);
            if ((i16 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z13 = g10 | z10;
            Object Q3 = rVar.Q();
            if (z13 || Q3 == obj) {
                Q3 = new de(b9Var, t3Var2, str2, null);
                rVar.m0(Q3);
            }
            k2.s.g(b10, valueOf, (r8.e) Q3, rVar);
            if (str2.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            s2.d c10 = s2.i.c(1171783491, new a9.v(14, b9Var), rVar);
            boolean g11 = rVar.g(b9Var) | rVar.i(obj5) | rVar.g(obj2);
            if ((i16 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z14 = g11 | z12;
            Object Q4 = rVar.Q();
            if (z14 || Q4 == obj) {
                Object aVar = new b1.a(b9Var, obj5, obj2, str, 5);
                rVar.m0(aVar);
                Q4 = aVar;
            }
            w5.s(str3, z11, null, null, c10, null, (r8.c) Q4, rVar, ((i16 >> 9) & 14) | 24576, 108);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new z3(str, t3Var2, str2, str3, i10, 3);
        }
    }

    public static final void e(String str, long j7, String str2, String str3, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        int i14;
        k2.r rVar2 = rVar;
        rVar2.d0(-933438589);
        if (rVar2.f(j7)) {
            i11 = 32;
        } else {
            i11 = 16;
        }
        int i15 = i11 | i10;
        if (rVar2.g(str2)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i16 = i15 | i12;
        if ((i10 & 3072) == 0) {
            if (rVar2.g(str3)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i16 |= i14;
        }
        if (rVar2.i(aVar)) {
            i13 = 16384;
        } else {
            i13 = 8192;
        }
        int i17 = i16 | i13;
        if ((i17 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i17 & 1, z3)) {
            y2.r h6 = j1.u1.h(w5.X(j1.u1.f5062a, false, null, null, null, aVar, rVar2, 15), 48, 0.0f, 2);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, h6);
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
            w5.J(str, j7, 0.0f, null, null, rVar2, i17 & 126, 28);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            w5.Q(str2, null, 0L, new j1.b1(1.0f, true), 1, null, false, 0.0f, rVar, ((i17 >> 6) & 14) | 24576, 230);
            rVar2 = rVar;
            if (str3 != null) {
                rVar2.c0(275369148);
                w5.i(str3, null, q8.b(12, false), 0, null, rVar, (i17 >> 9) & 14, 26);
                rVar2 = rVar;
            } else {
                rVar2.c0(-53463133);
            }
            rVar2.q(false);
            rVar2.q(true);
            w5.r(36, rVar2, 6, 0);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new q4(str, j7, str2, str3, aVar, i10, 1);
        }
    }

    public static final void f(String str, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        s8.j.f("id", str);
        rVar.d0(1996762456);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            c(str, BuildConfig.FLAVOR, rVar, (i12 & 14) | 48);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new m2(str, i10, 11);
        }
    }

    public static final void g(String str, String str2, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        r8.f fVar;
        boolean z10;
        c8.a0 a0Var;
        c8.a0 a0Var2;
        int i13;
        x3.e eVar;
        x3.f fVar2;
        boolean z11;
        k2.r rVar2 = rVar;
        rVar2.d0(659077786);
        if (rVar2.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i10 | i11;
        if (rVar2.g(str2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if ((i15 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            Object Q = rVar2.Q();
            k2.f fVar3 = k2.m.f5607a;
            if (Q == fVar3) {
                Q = k2.s.x(null);
                rVar2.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar3) {
                Q2 = k2.s.x(null);
                rVar2.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            if ((i15 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object Q3 = rVar2.Q();
            if (z10 || Q3 == fVar3) {
                Q3 = new b1.f(str, z0Var, z0Var2, (h8.c) null);
                rVar2.m0(Q3);
            }
            k2.s.h(str, rVar2, (r8.e) Q3);
            t3 t3Var = (t3) z0Var.getValue();
            c8.a0 a0Var3 = c8.a0.f1343a;
            if (t3Var == null) {
                rVar2.c0(-2003844492);
                rVar2.q(false);
                fVar = dVar;
                a0Var = null;
            } else {
                rVar2.c0(-2003844491);
                fVar = dVar;
                fVar.c(t3Var, rVar2, 48);
                rVar2.q(false);
                a0Var = a0Var3;
            }
            if (a0Var == null) {
                rVar2.c0(2013570838);
                j1.d0 d0Var = j1.u1.f5064c;
                y2.r f10 = d1.n.f(d0Var, pn.b().f1923a, f3.y.f3602b);
                j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
                int hashCode = Long.hashCode(rVar2.T);
                k2.o1 m10 = rVar2.m();
                y2.r c10 = y2.a.c(rVar2, f10);
                x3.h.O.getClass();
                x3.f fVar4 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar4);
                } else {
                    rVar2.p0();
                }
                x3.e eVar2 = x3.g.f9320f;
                k2.s.D(a10, rVar2, eVar2);
                x3.e eVar3 = x3.g.e;
                k2.s.D(m10, rVar2, eVar3);
                Integer valueOf = Integer.valueOf(hashCode);
                x3.e eVar4 = x3.g.f9321g;
                k2.s.u(rVar2, valueOf, eVar4);
                x3.d dVar2 = x3.g.f9322h;
                k2.s.z(rVar2, dVar2);
                x3.e eVar5 = x3.g.f9319d;
                k2.s.D(c10, rVar2, eVar5);
                w5.b(str2, false, null, rVar, (i15 >> 3) & 14, 6);
                rVar2 = rVar;
                String str3 = (String) z0Var2.getValue();
                if (str3 == null) {
                    rVar2.c0(-934046857);
                    rVar2.q(false);
                    i13 = 28;
                    eVar = eVar5;
                    a0Var2 = null;
                    fVar2 = fVar4;
                } else {
                    rVar2.c0(-934046856);
                    a0Var2 = a0Var3;
                    i13 = 28;
                    eVar = eVar5;
                    fVar2 = fVar4;
                    w5.j("xmark.bin", e9.F1("Can't open this code", new Object[0], null, null, 28), str3, null, null, rVar2, 6, 56);
                    rVar2.q(false);
                }
                if (a0Var2 == null) {
                    rVar2.c0(1909534302);
                    j1.x a11 = j1.w.a(j1.j.e, y2.c.f9651c0, rVar2, 54);
                    int hashCode2 = Long.hashCode(rVar2.T);
                    k2.o1 m11 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, d0Var);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a11, rVar2, eVar2);
                    k2.s.D(m11, rVar2, eVar3);
                    a1.a.q(hashCode2, rVar2, eVar4, rVar2, dVar2);
                    k2.s.D(c11, rVar2, eVar);
                    w5.F(0.0f, 0L, null, rVar, 0, 7);
                    rVar2 = rVar;
                    w5.i(e9.F1("Opening the files", new Object[0], null, null, i13), j1.d.z(y2.o.f9663a, 12), null, 0, null, rVar2, 48, 28);
                    z11 = true;
                    rVar2.q(true);
                } else {
                    z11 = true;
                    rVar2.c0(1909532039);
                }
                rVar2.q(false);
                rVar2.q(z11);
            } else {
                rVar2.c0(2013569939);
            }
            rVar2.q(false);
        } else {
            fVar = dVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new k(str, str2, fVar, i10, 7);
        }
    }
}
