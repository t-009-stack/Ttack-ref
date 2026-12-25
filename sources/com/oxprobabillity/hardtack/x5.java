package com.oxprobabillity.hardtack;

import android.app.NotificationManager;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkRequest;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class x5 {
    public static final s2.d A;
    public static final s2.d B;
    public static final s2.d C;
    public static final s2.d D;
    public static final s2.d E;
    public static final s2.d F;
    public static final s2.d G;
    public static final s2.d H;
    public static final s2.d I;
    public static final s2.d J;
    public static final s2.d K;
    public static final s2.d L;
    public static final s2.d M;
    public static final s2.d N;
    public static final s2.d O;
    public static final s2.d P;
    public static final s2.d Q;
    public static final s2.d R;
    public static final s2.d S;
    public static final s2.d T;
    public static final s2.d U;
    public static final s2.d V;
    public static final s2.d W;
    public static final s2.d X;
    public static final s2.d Y;
    public static final s2.d Z;

    /* renamed from: a0, reason: collision with root package name */
    public static boolean f2352a0;

    /* renamed from: b0, reason: collision with root package name */
    public static long f2354b0;
    public static final s2.d e;

    /* renamed from: f, reason: collision with root package name */
    public static final s2.d f2357f;

    /* renamed from: g, reason: collision with root package name */
    public static final s2.d f2358g;

    /* renamed from: h, reason: collision with root package name */
    public static final s2.d f2359h;

    /* renamed from: i, reason: collision with root package name */
    public static final s2.d f2360i;

    /* renamed from: j, reason: collision with root package name */
    public static final s2.d f2361j;

    /* renamed from: k, reason: collision with root package name */
    public static final s2.d f2362k;

    /* renamed from: l, reason: collision with root package name */
    public static final s2.d f2363l;

    /* renamed from: m, reason: collision with root package name */
    public static final s2.d f2364m;

    /* renamed from: n, reason: collision with root package name */
    public static final s2.d f2365n;

    /* renamed from: o, reason: collision with root package name */
    public static final s2.d f2366o;

    /* renamed from: p, reason: collision with root package name */
    public static final s2.d f2367p;

    /* renamed from: q, reason: collision with root package name */
    public static final s2.d f2368q;

    /* renamed from: r, reason: collision with root package name */
    public static final s2.d f2369r;

    /* renamed from: s, reason: collision with root package name */
    public static final s2.d f2370s;

    /* renamed from: t, reason: collision with root package name */
    public static final s2.d f2371t;

    /* renamed from: u, reason: collision with root package name */
    public static final s2.d f2372u;

    /* renamed from: v, reason: collision with root package name */
    public static final s2.d f2373v;

    /* renamed from: w, reason: collision with root package name */
    public static final s2.d f2374w;

    /* renamed from: x, reason: collision with root package name */
    public static final s2.d f2375x;

    /* renamed from: y, reason: collision with root package name */
    public static final s2.d f2376y;

    /* renamed from: z, reason: collision with root package name */
    public static final s2.d f2377z;

    /* renamed from: a, reason: collision with root package name */
    public static final s2.d f2351a = new s2.d(new t4(1), false, 303762255);

    /* renamed from: b, reason: collision with root package name */
    public static final s2.d f2353b = new s2.d(new t4(3), false, -1384942080);

    /* renamed from: c, reason: collision with root package name */
    public static final s2.d f2355c = new s2.d(new t4(4), false, -1067910370);

    /* renamed from: d, reason: collision with root package name */
    public static final s2.d f2356d = new s2.d(new t4(5), false, -1645594244);

    static {
        new s2.d(new t4(6), false, 2126313461);
        e = new s2.d(new t4(7), false, 1717056647);
        f2357f = new s2.d(new t4(8), false, -623509603);
        f2358g = new s2.d(new t4(9), false, 2032428606);
        f2359h = new s2.d(new t4(10), false, -1992229183);
        f2360i = new s2.d(new t4(11), false, -132282897);
        f2361j = new s2.d(new t4(12), false, -435982077);
        f2362k = new s2.d(new t4(13), false, 17284765);
        f2363l = new s2.d(new t4(14), false, -1813644056);
        f2364m = new s2.d(new t4(15), false, 1997518015);
        f2365n = new s2.d(new t4(16), false, -1040131185);
        f2366o = new s2.d(new t4(17), false, 1681785898);
        f2367p = new s2.d(new t4(18), false, 322802635);
        f2368q = new s2.d(new t4(19), false, -182060628);
        f2369r = new s2.d(new t4(20), false, 158490930);
        f2370s = new s2.d(new t4(21), false, -993258735);
        f2371t = new s2.d(new t4(22), false, -2064796358);
        f2372u = new s2.d(new t4(23), false, 594380084);
        f2373v = new s2.d(new i6(0), false, 1388892612);
        f2374w = new s2.d(new t4(24), false, 121547591);
        f2375x = new s2.d(new t4(25), false, -1633890384);
        f2376y = new s2.d(new i6(1), false, -1088466257);
        f2377z = new s2.d(new t4(26), false, -1951257327);
        A = new s2.d(new t4(27), false, 1804510356);
        B = new s2.d(new t4(28), false, -1628772321);
        C = new s2.d(new t4(29), false, 326698671);
        D = new s2.d(new s6(0), false, -1695786790);
        E = new s2.d(new s6(1), false, -943868088);
        F = new s2.d(new s6(2), false, 1996633729);
        G = new s2.d(new s6(3), false, -1020703572);
        H = new s2.d(new s6(4), false, -1247042446);
        I = new s2.d(new s6(5), false, -263072874);
        J = new s2.d(new s6(6), false, -648632838);
        K = new s2.d(new s6(7), false, -1855297648);
        L = new s2.d(new s6(8), false, 1585797088);
        M = new s2.d(new s6(9), false, 1948155976);
        N = new s2.d(new s6(10), false, -188724239);
        O = new s2.d(new s6(11), false, 235977313);
        P = new s2.d(new s6(12), false, -157010987);
        Q = new s2.d(new s6(13), false, -40712635);
        R = new s2.d(new s6(14), false, 64082185);
        S = new s2.d(new s6(15), false, -25890439);
        T = new s2.d(new s6(16), false, -551529223);
        U = new s2.d(new s6(17), false, -1377407809);
        V = new s2.d(new s6(18), false, -2084004415);
        W = new s2.d(new s6(19), false, -1767325858);
        X = new s2.d(new s6(20), false, -40180896);
        Y = new s2.d(new i6(2), false, -1734041796);
        Z = new s2.d(new i6(3), false, -908690310);
    }

    public static String A(double d10) {
        int H2 = u8.b.H(d10 / 60);
        if (H2 < 60) {
            return e9.F1("{0} min", new Object[]{Integer.valueOf(Math.max(1, H2))}, null, null, 28);
        }
        return e9.F1("{0} h {1} min", new Object[]{Integer.valueOf(H2 / 60), Integer.valueOf(H2 % 60)}, null, null, 28);
    }

    public static void B(File file, File file2, r8.c cVar) {
        s8.j.f("step", cVar);
        long length = file.length();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1048576];
                    long j7 = 0;
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read < 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                        j7 += read;
                        if (j7 >= 64000000) {
                            fileOutputStream.getFD().sync();
                            j7 = 0;
                        }
                        cVar.g(Integer.valueOf(read));
                    }
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    fileInputStream.close();
                    if (file2.length() == length && file.length() == length) {
                        return;
                    }
                    throw new IOException("copy has " + file2.length() + " of " + length + " bytes");
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    f2.d.j(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            file2.delete();
            throw th3;
        }
    }

    public static LinkedHashMap C(String str) {
        Object d10;
        Object d11;
        List q02 = a9.n.q0(str, new char[]{'&'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : q02) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        List<String> C0 = d8.o.C0(arrayList, 20);
        int G2 = d8.c0.G(d8.p.T(C0, 10));
        if (G2 < 16) {
            G2 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G2);
        for (String str2 : C0) {
            Object obj2 = v0.f2286n;
            try {
                d10 = URLDecoder.decode(a9.n.v0(str2, '='), "UTF-8");
            } catch (Throwable th) {
                d10 = za.b.d(th);
            }
            boolean z3 = d10 instanceof c8.l;
            Object obj3 = BuildConfig.FLAVOR;
            if (z3) {
                d10 = BuildConfig.FLAVOR;
            }
            String str3 = (String) d10;
            try {
                d11 = URLDecoder.decode(a9.n.s0(str2, '=', BuildConfig.FLAVOR), "UTF-8");
            } catch (Throwable th2) {
                d11 = za.b.d(th2);
            }
            if (!(d11 instanceof c8.l)) {
                obj3 = d11;
            }
            linkedHashMap.put(str3, (String) obj3);
        }
        return linkedHashMap;
    }

    public static List D() {
        return z.c.K(e9.F1("N", new Object[0], "compass", null, 24), e9.F1("NE", new Object[0], "compass", null, 24), e9.F1("E", new Object[0], "compass", null, 24), e9.F1("SE", new Object[0], "compass", null, 24), e9.F1("S", new Object[0], "compass", null, 24), e9.F1("SW", new Object[0], "compass", null, 24), e9.F1("W", new Object[0], "compass", null, 24), e9.F1("NW", new Object[0], "compass", null, 24));
    }

    public static int E() {
        return ((Number) a.f1424o.getValue()).intValue();
    }

    public static a F() {
        List list;
        int i10;
        if (E() >= 6) {
            list = a.f1423n;
            i10 = 1;
        } else {
            list = a.f1423n;
            i10 = 0;
        }
        return (a) list.get(i10);
    }

    public static String G(double d10) {
        uk.f2252a.getClass();
        if (s8.j.b(uk.k(), "metric")) {
            return e9.F1("{0} m", new Object[]{Integer.valueOf(u8.b.H(d10))}, null, null, 28);
        }
        return e9.F1("{0} ft", new Object[]{Integer.valueOf(u8.b.H(d10 * 3.28084d))}, null, null, 28);
    }

    public static final String H(long j7, long j9) {
        int H2 = u8.b.H(((j9 - j7) / 1000.0d) / 60);
        if (H2 < 60) {
            return e9.F1("{0} min", new Object[]{Integer.valueOf(Math.max(1, H2))}, null, null, 28);
        }
        return e9.F1("{0} h {1} min", new Object[]{Integer.valueOf(H2 / 60), Integer.valueOf(H2 % 60)}, null, null, 28);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    public static final void I(String str, String str2, s2.d dVar, k2.r rVar, int i10, int i11) {
        String str3;
        x3.e eVar;
        x3.e eVar2;
        x3.e eVar3;
        x3.e eVar4;
        String str4;
        y2.o oVar;
        ?? r82;
        x3.d dVar2;
        int i12;
        x3.f fVar;
        if ((i11 & 2) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        j1.h g5 = j1.j.g(8);
        y2.h hVar = y2.c.f9650b0;
        j1.x a10 = j1.w.a(g5, hVar, rVar, 6);
        int hashCode = Long.hashCode(rVar.T);
        k2.o1 m10 = rVar.m();
        y2.o oVar2 = y2.o.f9663a;
        y2.r c10 = y2.a.c(rVar, oVar2);
        x3.h.O.getClass();
        x3.f fVar2 = x3.g.f9317b;
        x3.b2 b2Var = rVar.f5632a;
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar2);
        } else {
            rVar.p0();
        }
        x3.e eVar5 = x3.g.f9320f;
        k2.s.D(a10, rVar, eVar5);
        x3.e eVar6 = x3.g.e;
        k2.s.D(m10, rVar, eVar6);
        Integer valueOf = Integer.valueOf(hashCode);
        x3.e eVar7 = x3.g.f9321g;
        k2.s.u(rVar, valueOf, eVar7);
        x3.d dVar3 = x3.g.f9322h;
        k2.s.z(rVar, dVar3);
        x3.e eVar8 = x3.g.f9319d;
        k2.s.D(c10, rVar, eVar8);
        if (str != null) {
            rVar.c0(-997939688);
            r82 = 0;
            eVar2 = eVar7;
            eVar3 = eVar5;
            oVar = oVar2;
            i12 = 4;
            str4 = str3;
            dVar2 = dVar3;
            fVar = fVar2;
            eVar4 = eVar8;
            eVar = eVar6;
            w5.i(str, j1.d.D(oVar2, 4, 0.0f, 0.0f, 0.0f, 14), null, 0, null, rVar, (i10 & 14) | 48, 28);
        } else {
            eVar = eVar6;
            eVar2 = eVar7;
            eVar3 = eVar5;
            eVar4 = eVar8;
            str4 = str3;
            oVar = oVar2;
            r82 = 0;
            dVar2 = dVar3;
            i12 = 4;
            fVar = fVar2;
            rVar.c0(-871318892);
        }
        rVar.q(r82);
        j1.d0 d0Var = j1.u1.f5062a;
        long j7 = pn.b().f1924b;
        k2.v2 v2Var = w5.f2323a;
        float f10 = i12;
        y2.r A2 = j1.d.A(w5.S(d0Var, j7, jf.f1826b), 16, f10);
        j1.x a11 = j1.w.a(j1.j.f5013c, hVar, rVar, r82);
        int hashCode2 = Long.hashCode(rVar.T);
        k2.o1 m11 = rVar.m();
        y2.r c11 = y2.a.c(rVar, A2);
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
        } else {
            rVar.p0();
        }
        k2.s.D(a11, rVar, eVar3);
        k2.s.D(m11, rVar, eVar);
        a1.a.q(hashCode2, rVar, eVar2, rVar, dVar2);
        k2.s.D(c11, rVar, eVar4);
        dVar.c(j1.y.f5088a, rVar, 54);
        rVar.q(true);
        if (str4 != null) {
            rVar.c0(-997934044);
            y2.r B2 = j1.d.B(oVar, f10, 0.0f, 2);
            m4.z zVar = q8.f2058a;
            w5.i(str4, B2, q8.e(), 0, null, rVar, 48, 24);
        } else {
            rVar.c0(-871132396);
        }
        rVar.q(r82);
        rVar.q(true);
    }

    public static final void J(String str, String str2, String str3, String str4, r8.a aVar, k2.r rVar, int i10) {
        y2.r B2 = j1.d.B(w5.V(w5.X(j1.u1.f5062a, false, null, null, null, aVar, rVar, 15), str4), 0.0f, 10, 1);
        j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar, 54);
        int hashCode = Long.hashCode(rVar.T);
        k2.o1 m10 = rVar.m();
        y2.r c10 = y2.a.c(rVar, B2);
        x3.h.O.getClass();
        x3.f fVar = x3.g.f9317b;
        x3.b2 b2Var = rVar.f5632a;
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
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
        w5.J(str, pn.b().f1930i, 0.0f, null, null, rVar, 6, 28);
        if (1.0f <= 0.0d) {
            k1.a.a("invalid weight; must be greater than zero");
        }
        j1.b1 b1Var = new j1.b1(1.0f, true);
        j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
        int hashCode2 = Long.hashCode(rVar.T);
        k2.o1 m11 = rVar.m();
        y2.r c11 = y2.a.c(rVar, b1Var);
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
        } else {
            rVar.p0();
        }
        k2.s.D(a11, rVar, eVar);
        k2.s.D(m11, rVar, eVar2);
        a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
        k2.s.D(c11, rVar, eVar4);
        w5.Q(str2, null, 0L, null, 0, null, false, 0.0f, rVar, 0, 254);
        m4.z zVar = q8.f2058a;
        w5.i(str3, null, q8.e(), 0, null, rVar, 0, 26);
        rVar.q(true);
        w5.J("chevron.right", pn.b().f1927f, 20, null, null, rVar, 390, 24);
        rVar.q(true);
    }

    public static final void K(k2.h1 h1Var, c8.j[] jVarArr, k2.r rVar) {
        String F1;
        long j7;
        k2.r rVar2 = rVar;
        long h6 = h1Var.h();
        k2.f fVar = k2.m.f5607a;
        if (h6 > 0) {
            rVar2.c0(1988152522);
            long max = Math.max(0L, h1Var.h() - w5.W(500L, rVar2)) / 1000;
            y2.r z3 = j1.d.z(w5.S(j1.u1.f5062a, pn.b().f1924b, jf.f1826b), 16);
            j1.p1 a10 = j1.n1.a(j1.j.f5011a, y2.c.Z, rVar2, 48);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, z3);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(a10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            if (max > 0) {
                int i10 = (int) max;
                F1 = h7.e("%d:%02d", Integer.valueOf(i10 / 60), Integer.valueOf(i10 % 60));
            } else {
                F1 = e9.F1("Ready", new Object[0], null, null, 28);
            }
            i4.p0 b10 = q8.b(28, false);
            if (max > 0) {
                j7 = pn.b().e;
            } else {
                j7 = pn.b().f1933l;
            }
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            w5.Q(F1, b10, j7, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar, 0, 240);
            String F12 = e9.F1("Clear", new Object[0], null, null, 28);
            boolean g5 = rVar.g(h1Var);
            Object Q2 = rVar.Q();
            if (g5 || Q2 == fVar) {
                Q2 = new d6(h1Var, 3);
                rVar.m0(Q2);
            }
            w5.y(F12, null, true, false, null, (r8.a) Q2, rVar, 384, 26);
            rVar.q(true);
            rVar.q(false);
            return;
        }
        rVar2.c0(1986741496);
        for (c8.j jVar : jVarArr) {
            int intValue = ((Number) jVar.P).intValue();
            String str = (String) jVar.Q;
            boolean g10 = rVar2.g(h1Var) | rVar2.e(intValue);
            Object Q3 = rVar2.Q();
            if (g10 || Q3 == fVar) {
                Q3 = new o6(intValue, h1Var, 1);
                rVar2.m0(Q3);
            }
            w5.y(str, null, false, false, null, (r8.a) Q3, rVar, 0, 30);
            rVar2 = rVar;
        }
        rVar2.q(false);
    }

    public static final void L(k2.z0 z0Var, v8 v8Var, v8 v8Var2) {
        z8 z8Var = (z8) z0Var.getValue();
        List<v8> list = ((z8) z0Var.getValue()).f2434g;
        ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
        for (v8 v8Var3 : list) {
            if (s8.j.b(v8Var3.f2299a, v8Var.f2299a)) {
                v8Var3 = v8Var2;
            }
            arrayList.add(v8Var3);
        }
        M(z0Var, z8.a(z8Var, null, null, null, null, null, null, arrayList, null, 191));
    }

    public static final void M(k2.z0 z0Var, z8 z8Var) {
        z0Var.setValue(z8Var);
        c8.o oVar = ym.f2412a;
        ym.c("plan.json", h7.f1719c.b(z8.Companion.serializer(), z8Var));
    }

    public static final boolean N(k2.z0 z0Var) {
        return ((Boolean) z0Var.getValue()).booleanValue();
    }

    public static a O(String str) {
        Object obj;
        s8.j.f("fileName", str);
        Iterator it = a.f1423n.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((a) obj).e.equalsIgnoreCase(str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (a) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0192, code lost:
    
        if (r9 > 0.0d) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.app.Notification P() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.x5.P():android.app.Notification");
    }

    public static final String Q(String str) {
        z1 z1Var;
        String str2;
        String O2;
        h2 h2Var = h2.f1698a;
        List list = (List) h2.i().get(str);
        if (list == null || (z1Var = (z1) d8.o.q0(list)) == null) {
            return null;
        }
        String str3 = z1Var.f2420d;
        if (z1Var.b()) {
            str2 = e9.F1("You: ", new Object[0], null, null, 28);
        } else {
            String str4 = z1Var.f2419c;
            if (str4 == null || (str2 = str4.concat(": ")) == null) {
                str2 = BuildConfig.FLAVOR;
            }
        }
        if (str3.length() == 0) {
            O2 = e9.F1("Position", new Object[0], null, null, 28);
        } else {
            O2 = a9.u.O(str3, '\n', ' ');
        }
        return e2.a.i(str2, O2);
    }

    public static final String R(String str) {
        s8.j.f("id", str);
        h2 h2Var = h2.f1698a;
        Set set = (Set) h2.g().get(str);
        if (set != null) {
            if (set.contains(a8.p.P)) {
                return e9.F1("In reach by Wi-Fi", new Object[0], null, null, 28);
            }
            return e9.F1("In reach by Bluetooth", new Object[0], null, null, 28);
        }
        c2 c2Var = (c2) h2.h().get(str);
        if (c2Var == null) {
            return BuildConfig.FLAVOR;
        }
        long j7 = c2Var.f1507d;
        if (c2Var.f1509g && j7 < System.currentTimeMillis() - 259200000) {
            return e9.F1("Out of reach", new Object[0], null, null, 28);
        }
        return e9.F1("Out of reach, last seen {0}", new Object[]{e9.X0(j7)}, null, null, 28);
    }

    public static void S() {
        JobInfo.Builder userInitiated;
        NetworkRequest.Builder addCapability = new NetworkRequest.Builder().addCapability(12);
        uk.f2252a.getClass();
        if (uk.m()) {
            addCapability.addTransportType(1);
        }
        NetworkRequest build = addCapability.build();
        userInitiated = new JobInfo.Builder(71, new ComponentName(h7.g(), (Class<?>) PackingJob.class)).setUserInitiated(true);
        JobInfo.Builder requiredNetwork = userInitiated.setRequiredNetwork(build);
        b8 b8Var = b8.f1465a;
        long l10 = b8.l();
        if (l10 < 1000000) {
            l10 = 1000000;
        }
        ((JobScheduler) h7.g().getSystemService(JobScheduler.class)).schedule(requiredNetwork.setEstimatedNetworkBytes(l10, 100000L).build());
    }

    public static String T(double d10) {
        uk.f2252a.getClass();
        int i10 = 0;
        if (s8.j.b(uk.k(), "metric")) {
            if (d10 < 1000.0d) {
                return e9.F1("{0} m", new Object[]{Integer.valueOf(u8.b.H(d10 / 10) * 10)}, null, null, 28);
            }
            double d11 = d10 / 1000;
            if (d10 < 10000.0d) {
                i10 = 1;
            }
            return e9.F1("{0} km", new Object[]{e9.q1(d11, i10)}, null, null, 28);
        }
        double d12 = 3.28084d * d10;
        if (d12 < 1000.0d) {
            return e9.F1("{0} ft", new Object[]{Integer.valueOf(u8.b.H(d12 / 10) * 10)}, null, null, 28);
        }
        double d13 = d10 / 1609.344d;
        if (d13 < 10.0d) {
            i10 = 1;
        }
        return e9.F1("{0} mi", new Object[]{e9.q1(d13, i10)}, null, null, 28);
    }

    public static void U() {
        boolean z3;
        Object d10;
        sd k10;
        sd k11;
        if (!b8.n() && ((k11 = fe.k()) == null || k11.e != null)) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean z10 = f2352a0;
        if (z3 == z10) {
            if (z10) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - f2354b0 >= 1000) {
                    f2354b0 = currentTimeMillis;
                    if (Build.VERSION.SDK_INT >= 34) {
                        c8.j jVar = PackingJob.P;
                        if (jVar != null) {
                            ((PackingJob) jVar.P).setNotification((JobParameters) jVar.Q, 72, P(), 1);
                            return;
                        }
                        return;
                    }
                    if (PackingService.P != null) {
                        ((NotificationManager) h7.g().getSystemService(NotificationManager.class)).notify(72, P());
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!b8.n() && ((k10 = fe.k()) == null || k10.e != null)) {
            f2352a0 = false;
            PackingService packingService = PackingService.P;
            if (packingService != null) {
                packingService.stopSelf();
            }
            if (Build.VERSION.SDK_INT >= 34) {
                c8.j jVar2 = PackingJob.P;
                if (jVar2 != null) {
                    ((PackingJob) jVar2.P).jobFinished((JobParameters) jVar2.Q, false);
                }
                PackingJob.P = null;
                ((JobScheduler) h7.g().getSystemService(JobScheduler.class)).cancel(71);
                return;
            }
            return;
        }
        f2352a0 = true;
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                S();
                d10 = c8.a0.f1343a;
            } else {
                d10 = h7.g().startForegroundService(new Intent(h7.g(), (Class<?>) PackingService.class));
            }
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (c8.m.a(d10) != null) {
            f2352a0 = false;
        }
    }

    public static d9 V(y7.u uVar) {
        int i10;
        double d10 = uVar.f10211b;
        double d11 = uVar.f10210a;
        if (d11 >= -80.0d && d11 <= 84.0d) {
            int min = Math.min(60, ((int) ((180 + d10) / 6)) + 1);
            if (d11 >= 56.0d && d11 < 64.0d && d10 >= 3.0d && d10 < 12.0d) {
                min = 32;
            }
            if (d11 >= 72.0d) {
                if (d10 >= 0.0d && d10 < 9.0d) {
                    min = 31;
                } else if (d10 >= 9.0d && d10 < 21.0d) {
                    min = 33;
                } else if (d10 >= 21.0d && d10 < 33.0d) {
                    min = 35;
                } else if (d10 >= 33.0d && d10 < 42.0d) {
                    min = 37;
                }
            }
            int i11 = min;
            double d12 = 2;
            double d13 = 0.0033528106647474805d / (d12 - 0.0033528106647474805d);
            double d14 = 1;
            double d15 = d14 + d13;
            double d16 = 4;
            double pow = ((Math.pow(d13, d16) / 64) + ((d13 * d13) / d16) + d14) * (6378.137d / d15);
            double d17 = 3;
            double d18 = 5;
            double[] dArr = {((Math.pow(d13, d17) * d18) / 16) + ((d13 / d12) - (((d12 * d13) * d13) / d17)), (((13 * d13) * d13) / 48) - ((Math.pow(d13, d17) * d17) / d18), (Math.pow(d13, d17) * 61) / 240};
            double d19 = d11 * 0.017453292519943295d;
            double d20 = (d10 - (((i11 - 1) * 6) - 177)) * 0.017453292519943295d;
            double sqrt = (Math.sqrt(d13) * d12) / d15;
            double sinh = Math.sinh(u8.b.c(Math.sin(d19)) - (u8.b.c(Math.sin(d19) * sqrt) * sqrt));
            double atan2 = Math.atan2(sinh, Math.cos(d20));
            double c10 = u8.b.c(Math.sin(d20) / Math.sqrt((sinh * sinh) + d14));
            double d21 = c10;
            double d22 = atan2;
            int i12 = 1;
            while (i12 < 4) {
                double d23 = atan2;
                double d24 = i12 * 2.0d;
                int i13 = i12 - 1;
                double d25 = d24 * d23;
                double d26 = d24 * c10;
                d21 += Math.sinh(d26) * Math.cos(d25) * dArr[i13];
                d22 += Math.cosh(d26) * Math.sin(d25) * dArr[i13];
                i12++;
                atan2 = d23;
            }
            char charAt = "CDEFGHJKLMNPQRSTUVWXX".charAt(Math.min(20, (int) ((80 + d11) / 8)));
            double d27 = 0.9996d * pow;
            double d28 = 1000;
            double d29 = ((d21 * d27) + 500) * d28;
            if (d11 < 0.0d) {
                i10 = 10000;
            } else {
                i10 = 0;
            }
            return new d9(i11, charAt, d29, ((d27 * d22) + i10) * d28);
        }
        return null;
    }

    public static a W(String str) {
        Object obj;
        s8.j.f("moduleID", str);
        Iterator it = a.f1423n.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (s8.j.b("gguf:".concat(((a) obj).f1425a), str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (a) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r42, java.lang.String r43, java.lang.String r44, r8.a r45, k2.r r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.x5.a(java.lang.String, java.lang.String, java.lang.String, r8.a, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final java.lang.String r20, final java.lang.String r21, boolean r22, float r23, k2.r r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.x5.b(java.lang.String, java.lang.String, boolean, float, k2.r, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final int r33, boolean r34, k2.r r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.x5.c(int, boolean, k2.r, int, int):void");
    }

    public static final void d(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(1770478760);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2193m0, 0.0f, null, f2351a, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x04e0, code lost:
    
        if (r17 == false) goto L173;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0612  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(com.oxprobabillity.hardtack.z1 r55, java.lang.String r56, final boolean r57, boolean r58, k2.r r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.x5.e(com.oxprobabillity.hardtack.z1, java.lang.String, boolean, boolean, k2.r, int):void");
    }

    public static final void f(int i10, k2.r rVar) {
        boolean z3;
        String F1;
        k2.r rVar2 = rVar;
        rVar2.d0(-675146992);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i10 & 1, z3)) {
            ag agVar = (ag) rVar2.k(w5.f2323a);
            h2 h2Var = h2.f1698a;
            int size = h2.g().size();
            Set keySet = h2.i().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : keySet) {
                if (!s8.j.b((String) obj, "room")) {
                    arrayList.add(obj);
                }
            }
            int size2 = arrayList.size();
            int i11 = 0;
            int i12 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList.get(i11);
                i11++;
                h2 h2Var2 = h2.f1698a;
                i12 += h2.w((String) obj2);
            }
            j1.d0 d0Var = j1.u1.f5062a;
            boolean g5 = rVar2.g(agVar);
            Object Q2 = rVar2.Q();
            if (g5 || Q2 == k2.m.f5607a) {
                Q2 = new s(agVar, 5);
                rVar2.m0(Q2);
            }
            y2.r V2 = w5.V(w5.S(w5.X(d0Var, false, null, null, null, (r8.a) Q2, rVar2, 15), pn.b().f1924b, jf.f1826b), "home-chat");
            float f10 = 14;
            y2.r z10 = j1.d.z(V2, f10);
            j1.p1 a10 = j1.n1.a(j1.j.g(f10), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, z10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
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
            lp lpVar = sn.T;
            w5.K("bubble.left.and.bubble.right.fill", pn.b().f1930i, 0.0f, rVar, 6, 4);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, b1Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            int i13 = i12;
            w5.Q(e9.F1("Nearby chat", new Object[0], null, null, 28), q8.j(22, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            h2 h2Var3 = h2.f1698a;
            uk.f2252a.getClass();
            if (!uk.c()) {
                F1 = e9.F1("Text phones around you, no internet", new Object[0], null, null, 28);
            } else if (i13 > 0) {
                if (i13 == 1) {
                    F1 = e9.F1("1 new message", new Object[0], null, null, 28);
                } else {
                    F1 = e9.F1("{0} new messages", new Object[]{Integer.valueOf(i13)}, null, null, 28);
                }
            } else if (size == 0) {
                F1 = e9.F1("Nobody in reach yet", new Object[0], null, null, 28);
            } else if (size == 1) {
                F1 = e9.F1("1 phone in reach", new Object[0], null, null, 28);
            } else {
                F1 = e9.F1("{0} phones in reach", new Object[]{Integer.valueOf(size)}, null, null, 28);
            }
            w5.i(F1, null, null, 3, null, rVar, 3072, 22);
            rVar2 = rVar;
            rVar2.q(true);
            c(i13, false, rVar2, 0, 2);
            w5.J("chevron.right", pn.b().f1927f, 18, null, null, rVar2, 390, 24);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 9);
        }
    }

    public static final void g(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-210102908);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(e9.F1("My code", new Object[0], null, null, 28), false, 22, null, null, null, null, f2353b, rVar, 12583296, 122);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0401, code lost:
    
        if (r9 == r5) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0876  */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(java.lang.String r98, k2.r r99, int r100) {
        /*
            Method dump skipped, instructions count: 2636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.x5.h(java.lang.String, k2.r, int):void");
    }

    public static final void i(String str, k2.z0 z0Var, a8.s0 s0Var) {
        h2 h2Var = h2.f1698a;
        String obj = a9.n.y0((String) z0Var.getValue()).toString();
        s8.j.f("text", obj);
        s8.j.f("to", str);
        UUID randomUUID = UUID.randomUUID();
        s8.j.e("randomUUID(...)", randomUUID);
        long currentTimeMillis = System.currentTimeMillis();
        a8.o0 o0Var = new a8.o0(randomUUID, currentTimeMillis, obj, s0Var);
        Object obj2 = o0Var.f244d;
        if (((String) obj2).length() != 0 || s0Var != null) {
            Collection collection = (List) h2.i().get(str);
            if (collection == null) {
                collection = d8.v.P;
            }
            h2.o(str, d8.o.D0(d8.o.w0(collection, new z1(randomUUID, null, null, (String) obj2, s0Var, currentTimeMillis, y1.P, System.currentTimeMillis())), 1000));
            h2.n(o0Var, str);
            h2.s();
        }
        z0Var.setValue(BuildConfig.FLAVOR);
        ka.a(2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f9, code lost:
    
        if (com.oxprobabillity.hardtack.uk.c() != false) goto L61;
     */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(int r18, k2.r r19) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.x5.j(int, k2.r):void");
    }

    public static final void k(r8.c cVar, r8.c cVar2, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-963921291);
        if (rVar.i(cVar2)) {
            i11 = 32;
        } else {
            i11 = 16;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            Context context = (Context) rVar.k(y3.k0.f9746b);
            Object obj = (androidx.lifecycle.t) rVar.k(x5.e.f9490a);
            Object B2 = k2.s.B(cVar2, rVar);
            Object Q2 = rVar.Q();
            Object obj2 = k2.m.f5607a;
            Object obj3 = Q2;
            if (Q2 == obj2) {
                u0.j jVar = new u0.j(context);
                jVar.setImplementationMode(u0.g.COMPATIBLE);
                rVar.m0(jVar);
                obj3 = jVar;
            }
            Object obj4 = (u0.j) obj3;
            boolean i13 = rVar.i(context) | rVar.i(obj4) | rVar.g(B2) | rVar.i(obj);
            Object Q3 = rVar.Q();
            if (i13 || Q3 == obj2) {
                Object aVar = new b2.a(context, obj, obj4, B2, cVar, 2);
                rVar.m0(aVar);
                Q3 = aVar;
            }
            k2.s.d(obj, (r8.c) Q3, rVar);
            boolean i14 = rVar.i(obj4);
            Object Q4 = rVar.Q();
            if (i14 || Q4 == obj2) {
                Q4 = new a8.m(6, obj4);
                rVar.m0(Q4);
            }
            x4.j.b((r8.c) Q4, j1.u1.f5064c, null, rVar, 48, 4);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(cVar, cVar2, i10, 5);
        }
    }

    public static final void l(String str, b8.y0 y0Var, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        String str2;
        Object obj;
        char c10;
        String F1;
        Object obj2;
        Object obj3;
        boolean z10;
        of ofVar;
        s8.j.f("module", str);
        rVar.d0(-286278875);
        int i13 = 2;
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar.i(y0Var)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if ((i15 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i15 & 1, z3)) {
            Object Q2 = rVar.Q();
            Object obj4 = k2.m.f5607a;
            h8.c cVar = null;
            if (Q2 == obj4) {
                Q2 = k2.s.x(null);
                rVar.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == obj4) {
                Q3 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q3);
            }
            k2.z0 z0Var2 = (k2.z0) Q3;
            Object[] objArr = new Object[0];
            Object Q4 = rVar.Q();
            if (Q4 == obj4) {
                Q4 = new i3(i13);
                rVar.m0(Q4);
            }
            k2.z0 z0Var3 = (k2.z0) v2.m.c(objArr, (r8.a) Q4, rVar, 48);
            Object Q5 = rVar.Q();
            if (Q5 == obj4) {
                Q5 = k2.s.x(null);
                rVar.m0(Q5);
            }
            k2.z0 z0Var4 = (k2.z0) Q5;
            Object obj5 = (ag) rVar.k(w5.f2323a);
            nb nbVar = nb.f1948a;
            ab j7 = nb.j(str);
            if (j7 != null && (ofVar = j7.f1444a) != null && (F1 = ofVar.b()) != null) {
                c10 = ' ';
            } else {
                c10 = ' ';
                F1 = e9.F1("Book", new Object[0], null, null, 28);
            }
            String str3 = F1;
            boolean i16 = rVar.i(y0Var);
            Object Q6 = rVar.Q();
            if (!i16 && Q6 != obj4) {
                obj2 = obj5;
                obj3 = y0Var;
            } else {
                obj2 = obj5;
                obj3 = y0Var;
                Object e0Var = new a1.e0(obj3, z0Var, z0Var2, cVar, 2);
                rVar.m0(e0Var);
                Q6 = e0Var;
            }
            k2.s.h(obj3, rVar, (r8.e) Q6);
            List q02 = a9.n.q0(h7.f((String) z0Var3.getValue()), new char[]{c10}, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj6 : q02) {
                if (((String) obj6).length() > 0) {
                    arrayList.add(obj6);
                }
            }
            Iterable iterable = (List) z0Var.getValue();
            if (iterable == null) {
                iterable = d8.v.P;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                yc ycVar = (yc) next;
                int i17 = i15;
                Iterator it2 = it;
                String f10 = h7.f(ycVar.f2401a + " " + ycVar.f2402b + " " + ycVar.f2403c);
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i18 = 0;
                    while (i18 < size) {
                        Object obj7 = arrayList.get(i18);
                        i18++;
                        int i19 = size;
                        if (!a9.n.V(f10, (String) obj7, false)) {
                            break;
                        } else {
                            size = i19;
                        }
                    }
                }
                arrayList2.add(next);
                i15 = i17;
                it = it2;
            }
            int i20 = i15;
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i21 = 0;
            while (i21 < size2) {
                Object obj8 = arrayList2.get(i21);
                int i22 = i21 + 1;
                yc ycVar2 = (yc) obj8;
                ArrayList arrayList4 = ycVar2.f2404d;
                int i23 = size2;
                ArrayList arrayList5 = new ArrayList(d8.p.T(arrayList4, 10));
                int i24 = 0;
                for (int size3 = arrayList4.size(); i24 < size3; size3 = size3) {
                    arrayList5.add(new c8.j(ycVar2, (String) arrayList4.get(i24)));
                    i24++;
                }
                d8.t.W(arrayList5, arrayList3);
                size2 = i23;
                i21 = i22;
            }
            s2.d c11 = s2.i.c(-52245403, new u3(z0Var3, 0), rVar);
            s2.d c12 = s2.i.c(-1090829977, new k(arrayList3, z0Var2, z0Var, 1), rVar);
            boolean i25 = rVar.i(arrayList3) | rVar.g(obj2);
            if ((i20 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean i26 = i25 | z10 | rVar.i(obj3);
            Object Q7 = rVar.Q();
            if (!i26 && Q7 != obj4) {
                str2 = str;
                obj = obj3;
            } else {
                Object obj9 = obj3;
                Object aVar = new b2.a(arrayList3, obj2, str, obj9, z0Var4, 3);
                str2 = str;
                obj = obj9;
                rVar.m0(aVar);
                Q7 = aVar;
            }
            w5.s(str3, false, null, null, c11, c12, (r8.c) Q7, rVar, 1597440, 46);
        } else {
            str2 = str;
            obj = y0Var;
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(str2, obj, i10, 8);
        }
    }

    public static final void m(ab abVar, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        of ofVar = abVar.f1444a;
        s8.j.f("close", aVar);
        rVar.d0(-672746379);
        int i12 = 4;
        if (rVar.g(abVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        int i14 = 0;
        boolean z10 = true;
        if ((i13 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            String b10 = ofVar.b();
            y0 y0Var = y0.f2389a;
            String F1 = e9.F1("Delete {0}?", new Object[]{d8.o.n0(d8.l.f0(new String[]{b10, y0.d(ofVar)}), ", ", null, null, null, 62)}, null, null, 28);
            String F12 = e9.F1("You need internet to get it back.", new Object[0], null, null, 28);
            String F13 = e9.F1("Delete, free {0}", new Object[]{h7.h(abVar.f1445b)}, null, null, 28);
            if ((i13 & 14) != 4) {
                z10 = false;
            }
            Object Q2 = rVar.Q();
            if (z10 || Q2 == k2.m.f5607a) {
                Q2 = new c1(abVar, i14);
                rVar.m0(Q2);
            }
            w5.a(F1, F12, F13, true, null, aVar, (r8.a) Q2, rVar, 199680, 16);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(abVar, aVar, i10, i12);
        }
    }

    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void n(String str, r8.c cVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        ?? r92;
        String F1;
        y2.h hVar = y2.c.f9650b0;
        rVar.d0(-1248005690);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i10 | i11;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            String F12 = e9.F1("Text people when the network is down", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.Q(F12, q8.j(38, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            k2.r rVar2 = rVar;
            w5.i(e9.F1("Messages go from phone to phone over Wi-Fi, a hotspot or Bluetooth. Phones in between pass them on, so they travel further than one phone can reach.", new Object[0], null, null, 28), null, q8.h(), 0, null, rVar2, 0, 26);
            float f10 = 16;
            int i15 = 6;
            j1.x a10 = j1.w.a(j1.j.g(f10), hVar, rVar2, 6);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c10 = y2.a.c(rVar2, oVar);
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
            rVar2.c0(-584963473);
            for (c8.j jVar : z.c.K(new c8.j("lock.fill", e9.F1("Only the two phones can open a private chat.", new Object[0], null, null, 28)), new c8.j("person.crop.circle.badge.xmark", e9.F1("No account, no phone number, no server.", new Object[0], null, null, 28)), new c8.j("iphone.gen3.radiowaves.left.and.right", e9.F1("Both people need Hardtack. Indoors, expect 10 to 30 m between phones by Bluetooth.", new Object[0], null, null, 28)))) {
                String str2 = (String) jVar.P;
                String str3 = (String) jVar.Q;
                j1.p1 a11 = j1.n1.a(j1.j.g(14), y2.c.Y, rVar2, i15);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, oVar);
                x3.h.O.getClass();
                x3.f fVar2 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a11, rVar2, x3.g.f9320f);
                k2.s.D(m11, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode2), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c11, rVar2, x3.g.f9319d);
                w5.J(str2, pn.b().f1930i, 24, null, null, rVar, 384, 24);
                w5.Q(str3, null, 0L, null, 0, null, false, 0.0f, rVar, 0, 254);
                rVar2 = rVar;
                rVar2.q(true);
                oVar = oVar;
                f10 = f10;
                i15 = 6;
            }
            float f11 = f10;
            y2.o oVar2 = oVar;
            rVar2.q(false);
            rVar2.q(true);
            j1.x a12 = j1.w.a(j1.j.g(8), hVar, rVar2, 6);
            int hashCode3 = Long.hashCode(rVar2.T);
            k2.o1 m12 = rVar2.m();
            y2.r c12 = y2.a.c(rVar2, oVar2);
            x3.h.O.getClass();
            x3.f fVar3 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar3);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a12, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m12, rVar2, eVar2);
            Integer valueOf = Integer.valueOf(hashCode3);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar2, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c12, rVar2, eVar4);
            String F13 = e9.F1("Name others will see", new Object[0], null, null, 28);
            m4.z zVar2 = q8.f2058a;
            w5.i(F13, null, q8.e(), 0, null, rVar2, 0, 26);
            j1.d0 d0Var = j1.u1.f5062a;
            y2.r z12 = j1.d.z(w5.S(d0Var, pn.b().f1924b, f11), f11);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode4 = Long.hashCode(rVar2.T);
            k2.o1 m13 = rVar2.m();
            y2.r c13 = y2.a.c(rVar2, z12);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar3);
            } else {
                rVar2.p0();
            }
            k2.s.D(d10, rVar2, eVar);
            k2.s.D(m13, rVar2, eVar2);
            a1.a.q(hashCode4, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c13, rVar2, eVar4);
            int i16 = i14 & 14;
            w5.k(str, e9.F1("Your first name", new Object[0], null, null, 28), w5.V(d0Var, "chat-name"), null, true, 0, 0, 0, 2, null, cVar, rVar, i16 | 100687872, 6, 744);
            rVar.q(true);
            rVar.q(true);
            boolean z13 = false;
            String F14 = e9.F1("Turn on Nearby chat", new Object[0], null, null, 28);
            if (a8.e.c(str).length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            y2.r V2 = w5.V(oVar2, "chat-on");
            if (i16 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q2 = rVar.Q();
            k2.f fVar4 = k2.m.f5607a;
            if (!z11 && Q2 != fVar4) {
                i12 = 7;
            } else {
                i12 = 7;
                Q2 = new v(i12, str, z13);
                rVar.m0(Q2);
            }
            w5.d(F14, null, 0L, 0L, false, z10, false, null, V2, (r8.a) Q2, rVar, 0, 222);
            if (Build.VERSION.SDK_INT >= 31) {
                i13 = 28;
                r92 = 0;
                F1 = e9.F1("Android asks for nearby devices and notifications. While chat is on, phones nearby can see this name.", new Object[0], null, null, 28);
            } else {
                i13 = 28;
                r92 = 0;
                F1 = e9.F1("Android asks for location, because on this version it is needed to find phones by Bluetooth. The chat doesn't use where you are unless you send your position. While chat is on, phones nearby can see this name.", new Object[0], null, null, 28);
            }
            w5.i(F1, null, q8.e(), 0, null, rVar, 0, 26);
            String F15 = e9.F1("Be decent: no threats, hate, sexual content or scams. Hold a message to report it or to block the person. Tap here to read the chat rules.", new Object[0], r92, r92, i13);
            Object Q3 = rVar.Q();
            if (Q3 == fVar4) {
                Q3 = new b1.v1(i13);
                rVar.m0(Q3);
            }
            w5.i(F15, j1.d.B(w5.X(oVar2, false, null, null, null, (r8.a) Q3, rVar, 15), 0.0f, 4, 1), q8.e(), 0, null, rVar, 0, 24);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(str, cVar, i10, 7);
        }
    }

    public static final void o(r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        boolean z10;
        k2.r rVar2 = rVar;
        s8.j.f("open", aVar);
        rVar2.d0(301954553);
        if (rVar2.i(aVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            y0 y0Var = y0.f2389a;
            String c10 = y0.c();
            nb nbVar = nb.f1948a;
            Object f10 = nb.f();
            b8 b8Var = b8.f1465a;
            int size = b8.k().size();
            p1 p1Var = p1.f2026a;
            Object obj = p1.d().f1806c;
            uk.f2252a.getClass();
            cc.a aVar2 = uk.f2259i;
            y8.d[] dVarArr = uk.f2253b;
            boolean g5 = rVar2.g(f10) | rVar2.g(c10) | rVar2.e(size) | rVar2.g(obj) | rVar2.g((String) aVar2.u(dVarArr[6]));
            Object Q2 = rVar2.Q();
            Object obj2 = k2.m.f5607a;
            if (g5 || Q2 == obj2) {
                if (!s8.j.b((String) aVar2.u(dVarArr[6]), y0.c())) {
                    ArrayList i14 = y0.i(y0.c());
                    if (!i14.isEmpty()) {
                        int size2 = i14.size();
                        int i15 = 0;
                        loop0: while (i15 < size2) {
                            Object obj3 = i14.get(i15);
                            i15++;
                            s1 s1Var = (s1) ((c8.j) obj3).Q;
                            p1 p1Var2 = p1.f2026a;
                            List<s1> a10 = p1.a(s1Var.f2160b);
                            if (!a10.isEmpty()) {
                                for (s1 s1Var2 : a10) {
                                    nb nbVar2 = nb.f1948a;
                                    if (!nb.g(s1Var2.c())) {
                                        b8 b8Var2 = b8.f1465a;
                                        if (b8.o(s1Var2.c()) != null) {
                                            break;
                                        }
                                    }
                                }
                            }
                            z10 = true;
                            break loop0;
                        }
                    }
                }
                z10 = false;
                Q2 = Boolean.valueOf(z10);
                rVar2.m0(Q2);
            }
            if (((Boolean) Q2).booleanValue()) {
                rVar2.c0(-1879442839);
                float f11 = 14;
                y2.r V2 = w5.V(j1.d.C(w5.S(w5.X(j1.u1.f5062a, false, null, null, null, aVar, rVar2, 15), pn.b().f1924b, jf.f1826b), 16, f11, 6, f11), "language-note");
                j1.p1 a11 = j1.n1.a(j1.j.g(f11), y2.c.Z, rVar2, 54);
                int hashCode = Long.hashCode(rVar2.T);
                k2.o1 m10 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, V2);
                x3.h.O.getClass();
                r8.a aVar3 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(aVar3);
                } else {
                    rVar2.p0();
                }
                x3.e eVar = x3.g.f9320f;
                k2.s.D(a11, rVar2, eVar);
                x3.e eVar2 = x3.g.e;
                k2.s.D(m10, rVar2, eVar2);
                Integer valueOf = Integer.valueOf(hashCode);
                x3.e eVar3 = x3.g.f9321g;
                k2.s.u(rVar2, valueOf, eVar3);
                x3.d dVar = x3.g.f9322h;
                k2.s.z(rVar2, dVar);
                x3.e eVar4 = x3.g.f9319d;
                k2.s.D(c11, rVar2, eVar4);
                w5.J("globe", pn.b().f1930i, 26, null, null, rVar2, 390, 24);
                if (1.0f <= 0.0d) {
                    k1.a.a("invalid weight; must be greater than zero");
                }
                j1.b1 b1Var = new j1.b1(1.0f, true);
                j1.x a12 = j1.w.a(j1.j.g(2), y2.c.f9650b0, rVar2, 6);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c12 = y2.a.c(rVar2, b1Var);
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(aVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a12, rVar2, eVar);
                k2.s.D(m11, rVar2, eVar2);
                a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
                k2.s.D(c12, rVar2, eVar4);
                w5.Q(e9.F1("Your books in your language", new Object[0], null, null, 28), q8.j(20, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
                p1 p1Var3 = p1.f2026a;
                w5.i(e9.F1("Some books you saved also exist in this language: {0}. See which ones.", new Object[]{p1.f(c10)}, null, null, 28), null, null, 0, null, rVar, 0, 30);
                rVar.q(true);
                boolean z11 = false;
                String F1 = e9.F1("Close", new Object[0], null, null, 28);
                boolean g10 = rVar.g(c10);
                Object Q3 = rVar.Q();
                if (g10 || Q3 == obj2) {
                    Q3 = new v(2, c10, z11);
                    rVar.m0(Q3);
                }
                w5.n("xmark", F1, 0L, 0.0f, 0L, false, 0.0f, null, (r8.a) Q3, rVar, 6, 252);
                rVar2 = rVar;
                rVar2.q(true);
                i12 = 0;
                rVar2.q(false);
            } else {
                i12 = 0;
                rVar2.c0(1867352297);
                rVar2.q(false);
            }
        } else {
            i12 = 0;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a1(i10, i12, aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void p(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        i4.p0 p0Var;
        String str;
        long j7;
        String F1;
        String F12;
        boolean z10;
        h2 h2Var;
        k2.f fVar;
        int i11;
        boolean z11;
        k2.r rVar3;
        k2.r rVar4 = rVar;
        rVar4.d0(567244713);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar4.T(i10 & 1, z3)) {
            h2 h2Var2 = h2.f1698a;
            ag agVar = (ag) rVar4.k(w5.f2323a);
            int size = h2.g().size();
            j1.h g5 = j1.j.g(10);
            y2.h hVar = y2.c.f9650b0;
            j1.x a10 = j1.w.a(g5, hVar, rVar4, 6);
            int hashCode = Long.hashCode(rVar4.T);
            k2.o1 m10 = rVar4.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c10 = y2.a.c(rVar4, oVar);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar2);
            } else {
                rVar4.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar4, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar4, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar4, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar4, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar4, eVar4);
            Object Q2 = rVar4.Q();
            k2.f fVar3 = k2.m.f5607a;
            Object obj = Q2;
            if (Q2 == fVar3) {
                b9.f fVar4 = new b9.f(26);
                rVar4.m0(fVar4);
                obj = fVar4;
            }
            y2.r b10 = f4.p.b(oVar, true, (r8.c) obj);
            float f10 = 14;
            j1.h g10 = j1.j.g(f10);
            y2.i iVar = y2.c.Z;
            j1.p1 a11 = j1.n1.a(g10, iVar, rVar4, 54);
            int hashCode2 = Long.hashCode(rVar4.T);
            k2.o1 m11 = rVar4.m();
            y2.r c11 = y2.a.c(rVar4, b10);
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar2);
            } else {
                rVar4.p0();
            }
            k2.s.D(a11, rVar4, eVar);
            k2.s.D(m11, rVar4, eVar2);
            a1.a.q(hashCode2, rVar4, eVar3, rVar4, dVar);
            k2.s.D(c11, rVar4, eVar4);
            String valueOf2 = String.valueOf(size);
            m4.z zVar = q8.f2058a;
            i4.p0 j9 = q8.j(54, q8.f2060c);
            if (size > 0) {
                p0Var = j9;
                str = valueOf2;
                j7 = pn.b().f1930i;
            } else {
                p0Var = j9;
                str = valueOf2;
                j7 = pn.b().f1927f;
            }
            w5.Q(str, p0Var, j7, null, 0, null, false, 0.0f, rVar, 0, 248);
            j1.e eVar5 = j1.j.f5013c;
            j1.x a12 = j1.w.a(eVar5, hVar, rVar, 0);
            int hashCode3 = Long.hashCode(rVar.T);
            k2.o1 m12 = rVar.m();
            y2.r c12 = y2.a.c(rVar, oVar);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(a12, rVar, eVar);
            k2.s.D(m12, rVar, eVar2);
            a1.a.q(hashCode3, rVar, eVar3, rVar, dVar);
            k2.s.D(c12, rVar, eVar4);
            if (size == 1) {
                F1 = e9.F1("phone in reach", new Object[0], null, null, 28);
            } else {
                F1 = e9.F1("phones in reach", new Object[0], null, Integer.valueOf(size), 20);
            }
            m4.z zVar2 = q8.f2059b;
            w5.Q(F1, q8.j(24, zVar2), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            if (size > 0) {
                F12 = e9.F1("You are {0}", new Object[]{h2.f()}, null, null, 28);
            } else {
                F12 = e9.F1("Messages wait and go out when a phone comes close", new Object[0], null, null, 28);
            }
            w5.i(F12, null, null, 0, null, rVar, 0, 30);
            rVar.q(true);
            rVar.q(true);
            String str2 = (String) h2.f1704h.getValue();
            if (str2 == null) {
                rVar.c0(1261912922);
                z10 = false;
            } else {
                z10 = false;
                rVar.c0(1261912923);
                a("key.slash", e9.F1(str2, new Object[0], null, null, 28), null, null, rVar, 6, 12);
            }
            rVar.q(z10);
            int ordinal = ((v1) h2.f1702f.getValue()).ordinal();
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 5) {
                        rVar.c0(1262701377);
                        rVar.q(false);
                        i11 = 0;
                        h2Var = h2Var2;
                        fVar = fVar3;
                    } else {
                        rVar.c0(-1483296124);
                        String F13 = e9.F1("Location is off. This version of Android can't look for phones by Bluetooth without it.", new Object[0], null, null, 28);
                        String F14 = e9.F1("Open Settings", new Object[0], null, null, 28);
                        Object Q3 = rVar.Q();
                        fVar = fVar3;
                        Object obj2 = Q3;
                        if (Q3 == fVar) {
                            i3 i3Var = new i3(1);
                            rVar.m0(i3Var);
                            obj2 = i3Var;
                        }
                        a("location.slash", F13, F14, (r8.a) obj2, rVar, 3078, 0);
                        i11 = 0;
                        rVar.q(false);
                        h2Var = h2Var2;
                    }
                } else {
                    fVar = fVar3;
                    i11 = 0;
                    boolean z12 = false;
                    rVar.c0(-1483301383);
                    String F15 = e9.F1("Hardtack may not use Bluetooth.", new Object[0], null, null, 28);
                    String F16 = e9.F1("Allow", new Object[0], null, null, 28);
                    h2Var = h2Var2;
                    boolean i12 = rVar.i(h2Var);
                    Object Q4 = rVar.Q();
                    Object obj3 = Q4;
                    if (i12 || Q4 == fVar) {
                        i3 i3Var2 = new i3(z12 ? 1 : 0);
                        rVar.m0(i3Var2);
                        obj3 = i3Var2;
                    }
                    a("antenna.radiowaves.left.and.right.slash", F15, F16, (r8.a) obj3, rVar, 6, 0);
                    rVar.q(false);
                }
            } else {
                h2Var = h2Var2;
                fVar = fVar3;
                rVar.c0(-1483310251);
                String F17 = e9.F1("Bluetooth is off. Turn it on to reach phones without Wi-Fi and with the screen locked.", new Object[0], null, null, 28);
                String F18 = e9.F1("Turn on", new Object[0], null, null, 28);
                Object Q5 = rVar.Q();
                Object obj4 = Q5;
                if (Q5 == fVar) {
                    b1.v1 v1Var = new b1.v1(29);
                    rVar.m0(v1Var);
                    obj4 = v1Var;
                }
                a("antenna.radiowaves.left.and.right.slash", F17, F18, (r8.a) obj4, rVar, 3078, 0);
                i11 = 0;
                rVar.q(false);
            }
            if (((v1) h2.f1703g.getValue()) == v1.S) {
                rVar.c0(-1483286291);
                a("wifi.slash", e9.F1("Hardtack can't look for phones on this Wi-Fi. Turning Wi-Fi off and on often helps.", new Object[i11], null, null, 28), null, null, rVar, 6, 12);
            } else {
                rVar.c0(1262870947);
            }
            rVar.q(i11);
            rVar.q(true);
            j1.d0 d0Var = j1.u1.f5062a;
            boolean g11 = rVar.g(agVar);
            Object Q6 = rVar.Q();
            Object obj5 = Q6;
            if (g11 || Q6 == fVar) {
                s sVar = new s(agVar, 7);
                rVar.m0(sVar);
                obj5 = sVar;
            }
            y2.r z13 = j1.d.z(w5.V(w5.S(w5.X(d0Var, false, null, null, null, (r8.a) obj5, rVar, 15), pn.b().f1928g, jf.f1826b), "chat-room"), f10);
            j1.p1 a13 = j1.n1.a(j1.j.g(f10), iVar, rVar, 54);
            int hashCode4 = Long.hashCode(rVar.T);
            k2.o1 m13 = rVar.m();
            y2.r c13 = y2.a.c(rVar, z13);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(a13, rVar, eVar);
            k2.s.D(m13, rVar, eVar2);
            a1.a.q(hashCode4, rVar, eVar3, rVar, dVar);
            k2.s.D(c13, rVar, eVar4);
            k2.f fVar5 = fVar;
            y2.r f11 = d1.n.f(j1.u1.m(oVar, 52), f3.s.b(0.12f, pn.b().f1929h), r1.e.f7867a);
            v3.n0 d10 = j1.q.d(y2.c.T, false);
            int hashCode5 = Long.hashCode(rVar.T);
            k2.o1 m14 = rVar.m();
            y2.r c14 = y2.a.c(rVar, f11);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, eVar);
            k2.s.D(m14, rVar, eVar2);
            a1.a.q(hashCode5, rVar, eVar3, rVar, dVar);
            k2.s.D(c14, rVar, eVar4);
            h2 h2Var3 = h2Var;
            ag agVar2 = agVar;
            w5.J("person.3.fill", pn.b().f1929h, 28, null, null, rVar, 390, 24);
            rVar.q(true);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a14 = j1.w.a(eVar5, hVar, rVar, 0);
            int hashCode6 = Long.hashCode(rVar.T);
            k2.o1 m15 = rVar.m();
            y2.r c15 = y2.a.c(rVar, b1Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(a14, rVar, eVar);
            k2.s.D(m15, rVar, eVar2);
            a1.a.q(hashCode6, rVar, eVar3, rVar, dVar);
            k2.s.D(c15, rVar, eVar4);
            k2.f fVar6 = fVar5;
            int i13 = 5;
            h2 h2Var4 = h2Var3;
            w5.Q(e9.F1("Everyone nearby", new Object[0], null, null, 28), q8.j(24, zVar2), pn.b().f1929h, null, 0, null, false, 0.0f, rVar, 0, 248);
            String Q7 = Q("room");
            if (Q7 == null) {
                Q7 = e9.F1("Open to every phone with Hardtack", new Object[0], null, null, 28);
            }
            w5.Q(Q7, q8.g(), f3.s.b(0.8f, pn.b().f1929h), null, 1, null, false, 0.0f, rVar, 24576, 232);
            k2.r rVar5 = rVar;
            rVar5.q(true);
            c(h2.w("room"), true, rVar5, 48, 0);
            rVar5.q(true);
            long currentTimeMillis = System.currentTimeMillis();
            Collection values = h2.h().values();
            ArrayList arrayList = new ArrayList();
            for (Object obj6 : values) {
                c2 c2Var = (c2) obj6;
                if (!c2Var.f1508f && (h2.a(c2Var) != null || c2Var.f1509g || c2Var.e || h2.g().containsKey(c2Var.f1504a) || c2Var.f1507d > currentTimeMillis - 259200000)) {
                    arrayList.add(obj6);
                }
            }
            List<c2> A0 = d8.o.A0(arrayList, new b8.a(i13, new b8.a(6, new w0(4))));
            j1.x a15 = j1.w.a(eVar5, hVar, rVar5, 0);
            int hashCode7 = Long.hashCode(rVar5.T);
            k2.o1 m16 = rVar5.m();
            y2.r c16 = y2.a.c(rVar5, oVar);
            x3.f fVar7 = x3.g.f9317b;
            rVar5.f0();
            if (rVar5.S) {
                rVar5.l(fVar7);
            } else {
                rVar5.p0();
            }
            k2.s.D(a15, rVar5, x3.g.f9320f);
            k2.s.D(m16, rVar5, x3.g.e);
            k2.s.u(rVar5, Integer.valueOf(hashCode7), x3.g.f9321g);
            k2.s.z(rVar5, x3.g.f9322h);
            k2.s.D(c16, rVar5, x3.g.f9319d);
            w5.B(e9.F1("People", new Object[0], null, null, 28), null, j1.d.D(oVar, 0.0f, 0.0f, 0.0f, 4, 7), null, rVar5, 384, 10);
            if (A0.isEmpty()) {
                rVar5.c0(681481112);
                z11 = false;
                w5.i(e9.F1("People show up here when their phone comes near. A friend who is far away can be added with their code.", new Object[0], null, null, 28), null, q8.c(), 0, null, rVar, 0, 26);
                rVar3 = rVar;
            } else {
                z11 = false;
                rVar5.c0(-348797076);
                rVar3 = rVar5;
            }
            rVar3.q(z11);
            rVar3.c0(681485630);
            for (c2 c2Var2 : A0) {
                rVar3.a0(681486033, c2Var2.f1504a);
                String F19 = e9.F1("Block", new Object[0], null, null, 28);
                h2 h2Var5 = h2Var4;
                boolean i14 = rVar3.i(h2Var5) | rVar3.g(c2Var2);
                Object Q8 = rVar3.Q();
                k2.f fVar8 = fVar6;
                Object obj7 = Q8;
                if (i14 || Q8 == fVar8) {
                    s2 s2Var = new s2(c2Var2, 1);
                    rVar3.m0(s2Var);
                    obj7 = s2Var;
                }
                List J2 = z.c.J(new b(F19, "hand.raised", true, (r8.a) obj7, 8));
                ag agVar3 = agVar2;
                boolean g12 = rVar3.g(agVar3) | rVar3.g(c2Var2);
                Object Q9 = rVar3.Q();
                if (g12 || Q9 == fVar8) {
                    Q9 = new a8.u(13, agVar3, c2Var2);
                    rVar3.m0(Q9);
                }
                w5.m(J2, (r8.a) Q9, w5.V(oVar, "chat-person-" + c2Var2.f1505b), s2.i.c(-2078605498, new j3(c2Var2), rVar3), rVar3, 3072, 0);
                rVar3.q(false);
                agVar2 = agVar3;
                fVar6 = fVar8;
                h2Var4 = h2Var5;
            }
            rVar3.q(false);
            rVar3.q(true);
            rVar2 = rVar3;
        } else {
            rVar4.W();
            rVar2 = rVar4;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 10);
        }
    }

    public static final void q(c2 c2Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        String str;
        String E2;
        k2.r rVar2 = rVar;
        rVar2.d0(460754628);
        if (rVar2.g(c2Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i10 | i11;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            y2.r B2 = j1.d.B(j1.u1.f5062a, 0.0f, 9, 1);
            j1.h g5 = j1.j.g(14);
            y2.i iVar = y2.c.Z;
            j1.p1 a10 = j1.n1.a(g5, iVar, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, B2);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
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
            String str2 = c2Var.f1504a;
            String str3 = c2Var.f1505b;
            h2 h2Var = h2.f1698a;
            b(str2, str3, h2.g().containsKey(str2), 0.0f, rVar, 0, 8);
            y2.r a11 = j1.q1.a();
            j1.x a12 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, a11);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a12, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            j1.p1 a13 = j1.n1.a(j1.j.g(6), iVar, rVar, 54);
            int hashCode3 = Long.hashCode(rVar.T);
            k2.o1 m12 = rVar.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c12 = y2.a.c(rVar, oVar);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a13, rVar, eVar);
            k2.s.D(m12, rVar, eVar2);
            a1.a.q(hashCode3, rVar, eVar3, rVar, dVar);
            k2.s.D(c12, rVar, eVar4);
            String v10 = h2.v(str2);
            m4.z zVar = q8.f2058a;
            i4.p0 j7 = q8.j(22, q8.f2059b);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            w5.Q(v10, j7, 0L, new j1.b1(1.0f, false), 1, null, false, 0.0f, rVar, 24576, 228);
            rVar2 = rVar;
            z1 z1Var = null;
            if (c2Var.e) {
                rVar2.c0(534715238);
                w5.J("checkmark.seal.fill", pn.b().f1933l, 16, null, e9.F1("Verified", new Object[0], null, null, 28), rVar, 390, 8);
                rVar2 = rVar;
            } else {
                rVar2.c0(-603635300);
            }
            rVar2.q(false);
            rVar2.q(true);
            String Q2 = Q(str2);
            if (Q2 == null) {
                Q2 = R(str2);
            }
            if (Q(str2) == null) {
                i12 = 3;
            } else {
                i12 = 1;
            }
            w5.i(Q2, null, null, i12, null, rVar2, 0, 22);
            rVar2.q(true);
            j1.x a14 = j1.w.a(j1.j.g(4), y2.c.f9652d0, rVar2, 54);
            int hashCode4 = Long.hashCode(rVar2.T);
            k2.o1 m13 = rVar2.m();
            y2.r c13 = y2.a.c(rVar2, oVar);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a14, rVar2, eVar);
            k2.s.D(m13, rVar2, eVar2);
            a1.a.q(hashCode4, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c13, rVar2, eVar4);
            List list = (List) h2.i().get(str2);
            if (list != null) {
                z1Var = (z1) d8.o.q0(list);
            }
            if (z1Var == null) {
                rVar2.c0(-2106391741);
            } else {
                rVar2.c0(-2106391740);
                long j9 = z1Var.f2421f;
                long currentTimeMillis = System.currentTimeMillis();
                if (nn.G(j9) == nn.G(currentTimeMillis)) {
                    E2 = nn.D(j9);
                } else {
                    if (currentTimeMillis - j9 < 518400000) {
                        str = "EEE";
                    } else {
                        str = "dMMM";
                    }
                    E2 = nn.E(j9, str);
                }
                w5.i(E2, null, q8.e(), 0, null, rVar2, 0, 26);
            }
            rVar2.q(false);
            c(h2.w(str2), false, rVar2, 0, 2);
            rVar2.q(true);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new j3(c2Var, i10);
        }
    }

    public static final void r(String str, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        s8.j.f("id", str);
        rVar.d0(-1377666392);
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
            w5.w(e9.F1("Check who this is", new Object[0], null, null, 28), false, 0.0f, null, null, null, null, s2.i.c(318717220, new i2(str, 0), rVar), rVar, 12582912, 126);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new m2(str, i10, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static final void s(String str, r8.a aVar, r8.c cVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        k2.z0 z0Var;
        j1.u uVar;
        y2.o oVar;
        long j7;
        int i13;
        int i14;
        boolean z10;
        boolean z11;
        boolean z12;
        int i15;
        int i16;
        int i17;
        k2.r rVar2 = rVar;
        rVar2.d0(231288626);
        int i18 = 2;
        if ((i10 & 6) == 0) {
            if (rVar2.g(str)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i11 = i17 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(aVar)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i11 |= i16;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.i(cVar)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q2 = rVar2.Q();
            h8.c cVar2 = null;
            k2.f fVar = k2.m.f5607a;
            if (Q2 == fVar) {
                Q2 = k2.s.x(null);
                rVar2.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            Object Q3 = rVar2.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.x(null);
                rVar2.m0(Q3);
            }
            k2.z0 z0Var3 = (k2.z0) Q3;
            Object Q4 = rVar2.Q();
            if (Q4 == fVar) {
                Q4 = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q4);
            }
            k2.z0 z0Var4 = (k2.z0) Q4;
            Object Q5 = rVar2.Q();
            if (Q5 == fVar) {
                Q5 = new n1(z0Var2, cVar2, i18);
                rVar2.m0(Q5);
            }
            k2.s.h(c8.a0.f1343a, rVar2, (r8.e) Q5);
            j1.d0 d0Var = j1.u1.f5064c;
            long j9 = f3.s.f3582b;
            y2.r f10 = d1.n.f(d0Var, j9, f3.y.f3602b);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, f10);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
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
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar2, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            Boolean bool = (Boolean) z0Var2.getValue();
            Boolean bool2 = Boolean.TRUE;
            boolean b10 = s8.j.b(bool, bool2);
            y2.o oVar2 = y2.o.f9663a;
            j1.u uVar2 = j1.u.f5059b;
            if (b10) {
                rVar2.c0(1301346417);
                Object Q6 = rVar2.Q();
                if (Q6 == fVar) {
                    Q6 = new x(z0Var3, 2);
                    rVar2.m0(Q6);
                }
                r8.c cVar3 = (r8.c) Q6;
                if ((i11 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i11 & 896) == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z13 = z11 | z12;
                Object Q7 = rVar2.Q();
                if (z13 || Q7 == fVar) {
                    Q7 = new rf(str, z0Var4, z0Var3, cVar);
                    rVar2.m0(Q7);
                }
                k(cVar3, (r8.c) ((s8.h) Q7), rVar2, 6);
                rVar2.q(false);
                i12 = i11;
                z0Var = z0Var3;
                uVar = uVar2;
                oVar = oVar2;
                i14 = 28;
                z10 = true;
                i13 = 0;
                j7 = j9;
            } else if (s8.j.b((Boolean) z0Var2.getValue(), Boolean.FALSE)) {
                rVar2.c0(1301349148);
                y2.r z14 = j1.d.z(uVar2.e(oVar2, y2.c.T), 32);
                i12 = i11;
                j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9651c0, rVar2, 54);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, z14);
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a10, rVar2, eVar);
                k2.s.D(m11, rVar2, eVar2);
                a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
                k2.s.D(c11, rVar2, eVar4);
                i14 = 28;
                String F1 = e9.F1("The camera is off for Hardtack", new Object[0], null, null, 28);
                m4.z zVar = q8.f2058a;
                i4.p0 j10 = q8.j(26, q8.f2060c);
                long j11 = f3.s.f3583c;
                z0Var = z0Var3;
                oVar = oVar2;
                uVar = uVar2;
                i13 = 0;
                j7 = j9;
                w5.Q(F1, j10, j11, null, 0, new t4.k(3), false, 0.0f, rVar2, 384, 216);
                w5.Q(e9.F1("Allow it in Settings, or scan the code with the Camera app.", new Object[0], null, null, 28), null, f3.s.b(0.8f, j11), null, 0, new t4.k(3), false, 0.0f, rVar, 384, 218);
                String F12 = e9.F1("Open Settings", new Object[0], null, null, 28);
                Object Q8 = rVar.Q();
                if (Q8 == fVar) {
                    Q8 = new b1.v1(22);
                    rVar.m0(Q8);
                }
                w5.y(F12, null, false, false, null, (r8.a) Q8, rVar, 196608, 30);
                z10 = true;
                rVar.q(true);
                rVar.q(false);
            } else {
                i12 = i11;
                z0Var = z0Var3;
                uVar = uVar2;
                oVar = oVar2;
                j7 = j9;
                i13 = 0;
                i14 = 28;
                z10 = true;
                rVar2.c0(1687533078);
                rVar2.q(false);
            }
            String F13 = e9.F1("Close", new Object[i13], null, null, i14);
            long j12 = f3.s.f3583c;
            w5.n("xmark", F13, j12, 50, f3.s.b(0.5f, j7), false, 26, j1.d.z(j1.d.E(oVar), 12), aVar, rVar, ((i12 << 21) & 234881024) | 1600902, 32);
            rVar2 = rVar;
            if (s8.j.b((Boolean) z0Var2.getValue(), bool2)) {
                rVar2.c0(1301369248);
                String str2 = (String) z0Var.getValue();
                if (str2 == null) {
                    str2 = e9.F1("Point at the code on your friend's phone", new Object[i13], null, null, i14);
                }
                m4.z zVar2 = q8.f2058a;
                float f11 = 16;
                w5.Q(str2, q8.f(), j12, j1.d.z(d1.n.f(j1.d.z(j1.d.w(uVar.e(oVar, y2.c.W)), 24), f3.s.b(0.65f, j7), r1.e.a(f11)), f11), 0, new t4.k(3), false, 0.0f, rVar2, 384, 208);
            } else {
                rVar2.c0(1688006262);
            }
            rVar2.q(i13);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new j2(str, aVar, cVar, i10, 0);
        }
    }

    public static final void t(String str, c2 c2Var, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        x3.e eVar;
        x3.f fVar;
        x3.e eVar2;
        x3.e eVar3;
        String str2;
        int i13;
        boolean z10;
        x3.d dVar;
        x3.e eVar4;
        int i14;
        ag agVar;
        String F1;
        boolean z11;
        boolean z12;
        String str3;
        k2.r rVar2 = rVar;
        rVar2.d0(270939432);
        if (rVar2.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i15 = i10 | i11;
        if (rVar2.g(c2Var)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i16 = i15 | i12;
        if ((i16 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i16 & 1, z3)) {
            y2.r D2 = j1.d.D(j1.u1.f5062a, 0.0f, 8, 0.0f, 14, 5);
            j1.x a10 = j1.w.a(j1.j.g(10), y2.c.f9651c0, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, D2);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            x3.e eVar5 = x3.g.f9320f;
            k2.s.D(a10, rVar2, eVar5);
            x3.e eVar6 = x3.g.e;
            k2.s.D(m10, rVar2, eVar6);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar7 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar7);
            x3.d dVar2 = x3.g.f9322h;
            k2.s.z(rVar2, dVar2);
            x3.e eVar8 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar8);
            ag agVar2 = (ag) rVar2.k(w5.f2323a);
            boolean b10 = s8.j.b(str, "room");
            if (b10) {
                rVar2.c0(-1556325976);
                fVar = fVar2;
                eVar = eVar6;
                eVar2 = eVar5;
                eVar3 = eVar8;
                w5.J("person.3.fill", pn.b().f1930i, 44, null, null, rVar2, 390, 24);
                rVar2.q(false);
                eVar4 = eVar7;
                dVar = dVar2;
                z10 = 4;
                agVar = agVar2;
                i14 = 1;
                i13 = 0;
            } else {
                eVar = eVar6;
                fVar = fVar2;
                eVar2 = eVar5;
                eVar3 = eVar8;
                rVar2.c0(-1556324427);
                if (c2Var == null || (str2 = c2Var.f1505b) == null) {
                    str2 = "?";
                }
                h2 h2Var = h2.f1698a;
                i13 = 0;
                z10 = 4;
                dVar = dVar2;
                eVar4 = eVar7;
                String str4 = str2;
                i14 = 1;
                agVar = agVar2;
                b(str, str4, h2.g().containsKey(str), 72, rVar2, (i16 & 14) | 3072, 0);
                rVar2.q(false);
            }
            if (b10) {
                F1 = e9.F1("Everyone with Hardtack who is close enough can read this and write here. Messages fade from the network after a day. Don't post what strangers shouldn't know.", new Object[i13], null, null, 28);
            } else {
                F1 = e9.F1("Only the two of you can read this. Phones that pass it on see who it is for, but not the text or the sender.", new Object[i13], null, null, 28);
            }
            y2.o oVar = y2.o.f9663a;
            y2.r r4 = j1.u1.r(oVar, 0.0f, 330, i14);
            m4.z zVar = q8.f2058a;
            x3.d dVar3 = dVar;
            ag agVar3 = agVar;
            x3.e eVar9 = eVar4;
            x3.e eVar10 = eVar;
            x3.e eVar11 = eVar2;
            x3.f fVar3 = fVar;
            w5.i(F1, r4, q8.e(), 0, new t4.k(3), rVar, 48, 8);
            rVar2 = rVar;
            if (b10 || (c2Var != null && c2Var.e)) {
                z11 = false;
                rVar2.c0(-1000723292);
            } else {
                rVar2.c0(-1556309242);
                y2.r V2 = w5.V(oVar, "chat-verify");
                boolean g5 = rVar2.g(agVar3);
                if ((i16 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z13 = g5 | z12;
                Object Q2 = rVar2.Q();
                if (z13 || Q2 == k2.m.f5607a) {
                    Q2 = new p2(agVar3, str, 1);
                    rVar2.m0(Q2);
                }
                y2.r h6 = j1.u1.h(w5.X(V2, false, null, null, null, (r8.a) Q2, rVar2, 15), 40, 0.0f, 2);
                v3.n0 d10 = j1.q.d(y2.c.T, false);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, h6);
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(d10, rVar2, eVar11);
                k2.s.D(m11, rVar2, eVar10);
                a1.a.q(hashCode2, rVar2, eVar9, rVar2, dVar3);
                k2.s.D(c11, rVar2, eVar3);
                if (c2Var == null || (str3 = c2Var.f1505b) == null) {
                    str3 = "them";
                }
                z11 = false;
                w5.Q(e9.F1("Make sure it's really {0}", new Object[]{str3}, null, null, 28), i4.p0.a(q8.e(), 0L, 0L, m4.z.V, null, 0L, null, 0, 0, 0L, null, 16777211), pn.b().f1930i, null, 0, null, false, 0.0f, rVar, 0, 248);
                rVar2 = rVar;
                rVar2.q(true);
            }
            rVar2.q(z11);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(str, c2Var, i10, 6);
        }
    }

    public static final void u(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2 = rVar;
        rVar2.d0(-478642469);
        boolean z10 = false;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i10 & 1, z3)) {
            ag agVar = (ag) rVar2.k(w5.f2323a);
            Object Q2 = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q2 == fVar) {
                Q2 = k2.s.x(null);
                rVar2.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            String str = (String) z0Var.getValue();
            if (str == null) {
                y0 y0Var = y0.f2389a;
                str = y0.c();
            }
            Object Q3 = rVar2.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q3);
            }
            k2.z0 z0Var2 = (k2.z0) Q3;
            Object Q4 = rVar2.Q();
            if (Q4 == fVar) {
                Q4 = k2.s.x(null);
                rVar2.m0(Q4);
            }
            k2.z0 z0Var3 = (k2.z0) Q4;
            String str2 = str;
            w5.w(e9.F1("Books in another language", new Object[0], null, null, 28), false, 22, null, null, null, null, s2.i.c(-1653481641, new b1(str, z0Var2, agVar, z0Var3), rVar2), rVar, 12583296, 122);
            rVar2 = rVar;
            if (((Boolean) z0Var2.getValue()).booleanValue()) {
                rVar2.c0(-413801573);
                String F1 = e9.F1("Language", new Object[0], null, null, 28);
                y0 y0Var2 = y0.f2389a;
                p1 p1Var = p1.f2026a;
                List e10 = p1.e();
                ArrayList arrayList = new ArrayList(d8.p.T(e10, 10));
                Iterator it = e10.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((c8.j) it.next()).P);
                }
                List g5 = y0.g(arrayList);
                Object Q5 = rVar2.Q();
                if (Q5 == fVar) {
                    Q5 = new u(2, z0Var2, z10);
                    rVar2.m0(Q5);
                }
                r8.a aVar = (r8.a) Q5;
                Object Q6 = rVar2.Q();
                if (Q6 == fVar) {
                    Q6 = new x(z0Var, 1);
                    rVar2.m0(Q6);
                }
                w5.h(F1, g5, str2, aVar, (r8.c) Q6, rVar2, 27648);
            } else {
                rVar2.c0(57176135);
            }
            rVar2.q(false);
            ab abVar = (ab) z0Var3.getValue();
            if (abVar == null) {
                rVar2.c0(57192316);
            } else {
                rVar2.c0(57192317);
                Object Q7 = rVar2.Q();
                if (Q7 == fVar) {
                    Q7 = new u(3, z0Var3, z10);
                    rVar2.m0(Q7);
                }
                m(abVar, (r8.a) Q7, rVar2, 48);
            }
            rVar2.q(false);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 6);
        }
    }

    public static double v(y7.u uVar, y7.u uVar2) {
        s8.j.f("a", uVar);
        s8.j.f("b", uVar2);
        double d10 = (uVar2.f10211b - uVar.f10211b) * 0.017453292519943295d;
        double sin = Math.sin(d10);
        double d11 = uVar2.f10210a * 0.017453292519943295d;
        double cos = Math.cos(d11) * sin;
        double d12 = uVar.f10210a * 0.017453292519943295d;
        double atan2 = Math.atan2(cos, (Math.sin(d11) * Math.cos(d12)) - (Math.cos(d10) * (Math.cos(d11) * Math.sin(d12)))) / 0.017453292519943295d;
        double d13 = 360;
        return (atan2 + d13) % d13;
    }

    public static String w(double d10) {
        return (String) D().get(((int) ((d10 + 22.5d) / 45)) % 8);
    }

    public static double x(y7.u uVar, y7.u uVar2) {
        s8.j.f("a", uVar);
        s8.j.f("b", uVar2);
        double d10 = uVar2.f10210a;
        double d11 = uVar.f10210a;
        double d12 = 2;
        double sin = Math.sin(((d10 - d11) * 0.017453292519943295d) / d12);
        double sin2 = Math.sin(((uVar2.f10211b - uVar.f10211b) * 0.017453292519943295d) / d12);
        return Math.asin(Math.min(1.0d, Math.sqrt((Math.cos(d10 * 0.017453292519943295d) * Math.cos(d11 * 0.017453292519943295d) * sin2 * sin2) + (sin * sin)))) * 1.27420176E7d;
    }

    public static final String y(z1 z1Var, a8.s0 s0Var) {
        wc wcVar = wc.f2330a;
        y7.u i10 = wc.i();
        if (z1Var.b() || !wc.k() || i10 == null) {
            return null;
        }
        y7.u uVar = new y7.u(s0Var.f249a, s0Var.f250b);
        return e9.F1("{0} {1} of you", new Object[]{T(x(i10, uVar)), w(v(i10, uVar))}, null, null, 28);
    }

    public static final String z(double d10, String str, String str2) {
        int H2 = u8.b.H(Math.abs(d10) * 3600);
        int i10 = H2 / 3600;
        int i11 = H2 - (i10 * 3600);
        Integer valueOf = Integer.valueOf(i10);
        Integer valueOf2 = Integer.valueOf(i11 / 60);
        Integer valueOf3 = Integer.valueOf(i11 % 60);
        if (d10 < 0.0d) {
            str = str2;
        }
        return h7.e("%d°%02d′%02d″ %s", valueOf, valueOf2, valueOf3, str);
    }
}
