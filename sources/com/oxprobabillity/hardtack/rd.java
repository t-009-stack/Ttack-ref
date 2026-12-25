package com.oxprobabillity.hardtack;

import android.graphics.PointF;
import android.graphics.RectF;
import android.location.Location;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.maplibre.android.geometry.LatLng;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class rd {
    public static d9.p1 A;
    public static final k2.j1 B;
    public static RectF C;
    public static final k2.j1 D;
    public static final k2.j1 E;
    public static final k2.j1 F;
    public static final k2.j1 G;
    public static final k2.j1 H;
    public static d9.p1 I;

    /* renamed from: b, reason: collision with root package name */
    public static id f2112b;

    /* renamed from: f, reason: collision with root package name */
    public static final k2.j1 f2115f;

    /* renamed from: g, reason: collision with root package name */
    public static final k2.j1 f2116g;

    /* renamed from: h, reason: collision with root package name */
    public static final k2.j1 f2117h;

    /* renamed from: i, reason: collision with root package name */
    public static final k2.j1 f2118i;

    /* renamed from: j, reason: collision with root package name */
    public static final k2.j1 f2119j;

    /* renamed from: k, reason: collision with root package name */
    public static final k2.j1 f2120k;

    /* renamed from: l, reason: collision with root package name */
    public static final k2.j1 f2121l;

    /* renamed from: m, reason: collision with root package name */
    public static final k2.j1 f2122m;

    /* renamed from: n, reason: collision with root package name */
    public static final k2.j1 f2123n;

    /* renamed from: o, reason: collision with root package name */
    public static final k2.j1 f2124o;

    /* renamed from: p, reason: collision with root package name */
    public static final k2.j1 f2125p;

    /* renamed from: q, reason: collision with root package name */
    public static final k2.j1 f2126q;

    /* renamed from: r, reason: collision with root package name */
    public static final k2.g1 f2127r;

    /* renamed from: s, reason: collision with root package name */
    public static final k2.e1 f2128s;

    /* renamed from: t, reason: collision with root package name */
    public static final k2.e1 f2129t;

    /* renamed from: u, reason: collision with root package name */
    public static final k2.j1 f2130u;

    /* renamed from: v, reason: collision with root package name */
    public static final k2.j1 f2131v;

    /* renamed from: w, reason: collision with root package name */
    public static final HashSet f2132w;

    /* renamed from: x, reason: collision with root package name */
    public static int f2133x;

    /* renamed from: y, reason: collision with root package name */
    public static double[] f2134y;

    /* renamed from: z, reason: collision with root package name */
    public static d9.p1 f2135z;

    /* renamed from: a, reason: collision with root package name */
    public static final rd f2111a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f2113c = k2.s.x(nd.P);

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f2114d = k2.s.x(Boolean.FALSE);
    public static final k2.j1 e = k2.s.x(BuildConfig.FLAVOR);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.oxprobabillity.hardtack.rd] */
    static {
        Object obj;
        d8.v vVar = d8.v.P;
        f2115f = k2.s.x(vVar);
        f2116g = k2.s.x(BuildConfig.FLAVOR);
        f2117h = k2.s.x(null);
        f2118i = k2.s.x(vVar);
        f2119j = k2.s.x(null);
        f2120k = k2.s.x(null);
        f2121l = k2.s.x(null);
        f2122m = k2.s.x(null);
        k8.b bVar = y7.c3.T;
        bVar.getClass();
        c8.r rVar = new c8.r(4, bVar);
        while (true) {
            if (rVar.hasNext()) {
                obj = rVar.next();
                String name = ((y7.c3) obj).name();
                uk.f2252a.getClass();
                if (s8.j.b(name, (String) uk.f2269s.u(uk.f2253b[16]))) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        y7.c3 c3Var = (y7.c3) obj;
        if (c3Var == null) {
            c3Var = y7.c3.Q;
        }
        f2123n = k2.s.x(c3Var);
        Boolean bool = Boolean.FALSE;
        f2124o = k2.s.x(bool);
        f2125p = k2.s.x(null);
        f2126q = k2.s.x(bool);
        f2127r = new k2.g1(0);
        f2128s = new k2.e1(0.0d);
        f2129t = new k2.e1(0.0d);
        f2130u = k2.s.x(bool);
        f2131v = k2.s.x(bool);
        f2132w = new HashSet();
        f2134y = new double[1];
        B = k2.s.x(bool);
        C = new RectF();
        D = k2.s.x(null);
        E = k2.s.x(null);
        F = k2.s.x(null);
        G = k2.s.x(null);
        H = k2.s.x(BuildConfig.FLAVOR);
    }

    public static final void a(y7.c2 c2Var) {
        double d10;
        f2134y = new double[Math.max(1, c2Var.f9976a.size())];
        ArrayList arrayList = c2Var.f9976a;
        int size = arrayList.size();
        for (int i10 = 1; i10 < size; i10++) {
            double[] dArr = f2134y;
            int i11 = i10 - 1;
            dArr[i10] = x5.x((y7.u) arrayList.get(i11), (y7.u) arrayList.get(i10)) + dArr[i11];
        }
        double[] dArr2 = f2134y;
        s8.j.f("<this>", dArr2);
        if (dArr2.length != 0) {
            f2129t.i(dArr2[dArr2.length - 1]);
            f2127r.i(0);
            y7.e2 e2Var = (y7.e2) d8.o.j0(c2Var.f9979d);
            if (e2Var != null) {
                d10 = e2Var.e;
            } else {
                d10 = 0.0d;
            }
            f2128s.i(d10);
            f2132w.clear();
            f2133x = 0;
            Boolean bool = Boolean.FALSE;
            f2130u.setValue(bool);
            f2131v.setValue(bool);
            return;
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static void b(y7.u uVar) {
        x(null);
        c();
        f();
        f2113c.setValue(nd.P);
        o(BuildConfig.FLAVOR);
        B.setValue(Boolean.TRUE);
        E.setValue(null);
        F.setValue(null);
        G.setValue(null);
        H.setValue(BuildConfig.FLAVOR);
        d9.z.r(h7.f1718b, null, null, new xa(uVar, null, 2), 3);
    }

    public static void c() {
        d9.p1 p1Var = f2135z;
        if (p1Var != null) {
            p1Var.e(null);
        }
        w(null);
        f2122m.setValue(null);
    }

    public static void d(od odVar) {
        wc wcVar = wc.f2330a;
        wc.a();
        y7.u i10 = wc.i();
        y7.v1 v1Var = fe.f1634f;
        k2.j1 j1Var = f2125p;
        if (i10 != null && v1Var != null) {
            f2124o.setValue(Boolean.TRUE);
            j1Var.setValue(null);
            f2122m.setValue(odVar);
            uk ukVar = uk.f2252a;
            String name = l().name();
            ukVar.getClass();
            s8.j.f("<set-?>", name);
            uk.f2269s.E(uk.f2253b[16], name);
            d9.p1 p1Var = f2135z;
            if (p1Var != null) {
                p1Var.e(null);
            }
            f2135z = d9.z.r(h7.f1718b, null, null, new b1.f(v1Var, i10, odVar, l(), null, 5), 3);
            return;
        }
        j1Var.setValue(e9.F1("Hardtack doesn't know where you are yet. Allow location and stand near a window.", new Object[0], null, null, 28));
    }

    public static void e() {
        org.maplibre.android.maps.v vVar;
        B.setValue(Boolean.FALSE);
        d9.p1 p1Var = I;
        if (p1Var != null) {
            p1Var.e(null);
        }
        E.setValue(null);
        id idVar = f2112b;
        if (idVar != null && (vVar = idVar.f1776c) != null) {
            vVar.f7457b.f7433k = true;
        }
    }

    public static void f() {
        f2117h.setValue(null);
        f2118i.setValue(d8.v.P);
        f2119j.setValue(null);
    }

    public static void g() {
        if (k()) {
            f2126q.setValue(Boolean.FALSE);
            wc.f2330a.c(true);
            GuidanceService guidanceService = GuidanceService.P;
            if (guidanceService != null) {
                guidanceService.stopSelf();
            }
        }
        f2113c.setValue(nd.P);
        wc.f2335g = null;
        nm nmVar = nm.f1961a;
        nm.f();
        c();
    }

    public static void h() {
        id idVar;
        y7.r rVar;
        if (j() && C.width() > 0.0f && (idVar = f2112b) != null) {
            RectF rectF = C;
            s8.j.f("r", rectF);
            org.maplibre.android.maps.v vVar = idVar.f1776c;
            if (vVar == null) {
                rVar = null;
            } else {
                org.maplibre.android.maps.h0 h0Var = vVar.f7458c;
                LatLng a10 = h0Var.a(new PointF(rectF.left, rectF.top));
                s8.j.e("fromScreenLocation(...)", a10);
                LatLng a11 = h0Var.a(new PointF(rectF.right, rectF.bottom));
                s8.j.e("fromScreenLocation(...)", a11);
                double d10 = 540;
                double d11 = 360;
                double d12 = 180;
                rVar = new y7.r(((((a10.c() + d10) % d11) + d11) % d11) - d12, Math.max(-85.0d, Math.min(a10.b(), a11.b())), ((((a11.c() + d10) % d11) + d11) % d11) - d12, Math.min(85.0d, Math.max(a10.b(), a11.b())));
            }
            if (rVar != null) {
                k2.j1 j1Var = D;
                boolean equals = rVar.equals((y7.r) j1Var.getValue());
                k2.j1 j1Var2 = E;
                if (equals) {
                    if (((y7.o1) j1Var2.getValue()) == null) {
                        d9.p1 p1Var = I;
                        if (p1Var != null && p1Var.c()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                j1Var.setValue(rVar);
                h8.c cVar = null;
                j1Var2.setValue(null);
                F.setValue(null);
                d9.p1 p1Var2 = I;
                if (p1Var2 != null) {
                    p1Var2.e(null);
                }
                I = d9.z.r(h7.f1718b, null, null, new b2.c(rVar, cVar, 10), 3);
            }
        }
    }

    public static bg i() {
        return (bg) f2117h.getValue();
    }

    public static boolean j() {
        return ((Boolean) B.getValue()).booleanValue();
    }

    public static boolean k() {
        return ((Boolean) f2126q.getValue()).booleanValue();
    }

    public static y7.c3 l() {
        return (y7.c3) f2123n.getValue();
    }

    public static String m() {
        return (String) e.getValue();
    }

    public static y7.c2 n() {
        return (y7.c2) f2121l.getValue();
    }

    public static void o(String str) {
        y7.u i10;
        s8.j.f("q", str);
        if (str.equals(m())) {
            return;
        }
        e.setValue(str);
        d9.p1 p1Var = A;
        if (p1Var != null) {
            p1Var.e(null);
        }
        String obj = a9.n.y0(str).toString();
        fe feVar = fe.f1630a;
        y7.i o10 = fe.o();
        if (obj.length() >= 2 && o10 != null) {
            id idVar = f2112b;
            if (idVar == null || (i10 = idVar.d()) == null) {
                wc wcVar = wc.f2330a;
                i10 = wc.i();
            }
            A = d9.z.r(h7.f1718b, null, null, new b1.f(str, o10, obj, i10, null, 6), 3);
            return;
        }
        f2115f.setValue(d8.v.P);
        f2116g.setValue(BuildConfig.FLAVOR);
    }

    public static void p(Location location) {
        Object obj;
        double d10;
        double d11;
        double d12;
        double d13;
        y7.c2 n9 = n();
        if (n9 != null) {
            ArrayList arrayList = n9.f9976a;
            ArrayList arrayList2 = n9.f9979d;
            if (k()) {
                k2.j1 j1Var = f2131v;
                if (!((Boolean) j1Var.getValue()).booleanValue() && arrayList.size() >= 2) {
                    double latitude = location.getLatitude();
                    double longitude = location.getLongitude();
                    double cos = Math.cos((3.141592653589793d * latitude) / 180) * 111320.0d;
                    int size = arrayList.size();
                    double d14 = Double.POSITIVE_INFINITY;
                    int i10 = 1;
                    double d15 = 0.0d;
                    while (i10 < size) {
                        int i11 = i10 - 1;
                        y7.u uVar = (y7.u) arrayList.get(i11);
                        y7.u uVar2 = (y7.u) arrayList.get(i10);
                        double d16 = uVar.f10211b;
                        double d17 = (d16 - longitude) * cos;
                        int i12 = size;
                        double d18 = uVar.f10210a;
                        double d19 = (d18 - latitude) * 111320.0d;
                        double d20 = (uVar2.f10211b - d16) * cos;
                        double d21 = (uVar2.f10210a - d18) * 111320.0d;
                        double d22 = (d21 * d21) + (d20 * d20);
                        if (d22 > 0.0d) {
                            d11 = d20;
                            d12 = latitude;
                            d13 = Math.max(0.0d, Math.min(1.0d, (-((d19 * d21) + (d17 * d20))) / d22));
                        } else {
                            d11 = d20;
                            d12 = latitude;
                            d13 = 0.0d;
                        }
                        double d23 = (d11 * d13) + d17;
                        double d24 = (d21 * d13) + d19;
                        double sqrt = Math.sqrt((d24 * d24) + (d23 * d23));
                        if (sqrt < d14) {
                            double[] dArr = f2134y;
                            double d25 = dArr[i11];
                            d15 = ((dArr[i10] - d25) * d13) + d25;
                            d14 = sqrt;
                        }
                        i10++;
                        size = i12;
                        latitude = d12;
                    }
                    double[] dArr2 = f2134y;
                    s8.j.f("<this>", dArr2);
                    if (dArr2.length != 0) {
                        double max = Math.max(0.0d, dArr2[dArr2.length - 1] - d15);
                        k2.e1 e1Var = f2129t;
                        e1Var.i(max);
                        double max2 = Math.max(45.0d, location.getAccuracy() * 1.5d);
                        k2.j1 j1Var2 = f2130u;
                        if (d14 > max2) {
                            f2133x++;
                            j1Var2.setValue(Boolean.TRUE);
                            od odVar = (od) f2122m.getValue();
                            if (f2133x >= 4 && !((Boolean) f2124o.getValue()).booleanValue() && odVar != null) {
                                f2133x = 0;
                                r(e9.F1("New route", new Object[0], null, null, 28), "re" + System.currentTimeMillis());
                                d(odVar);
                            }
                            GuidanceService guidanceService = GuidanceService.P;
                            e9.x1();
                            return;
                        }
                        f2133x = 0;
                        j1Var2.setValue(Boolean.FALSE);
                        double h6 = e1Var.h();
                        k2.e1 e1Var2 = f2128s;
                        k2.g1 g1Var = f2127r;
                        if (h6 < 25.0d) {
                            r(e9.F1("You have arrived", new Object[0], null, null, 28), "end");
                            ka.a(1);
                            g1Var.i(arrayList2.size() - 1);
                            e1Var2.i(0.0d);
                            j1Var.setValue(Boolean.TRUE);
                            GuidanceService guidanceService2 = GuidanceService.P;
                            e9.x1();
                            return;
                        }
                        Iterator it = z.c.u(arrayList2).iterator();
                        while (true) {
                            x8.c cVar = (x8.c) it;
                            if (cVar.R) {
                                obj = cVar.next();
                                int intValue = ((Number) obj).intValue();
                                if (intValue > 0) {
                                    int i13 = ((y7.e2) arrayList2.get(intValue)).f10000g;
                                    double[] dArr3 = f2134y;
                                    if (i13 < dArr3.length && dArr3[((y7.e2) arrayList2.get(intValue)).f10000g] > d15 + 8) {
                                        break;
                                    }
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        Integer num = (Integer) obj;
                        if (num != null) {
                            g1Var.i(num.intValue());
                            e1Var2.i(f2134y[((y7.e2) arrayList2.get(num.intValue())).f10000g] - d15);
                            int ordinal = l().ordinal();
                            if (ordinal != 1) {
                                if (ordinal != 2) {
                                    d10 = 35.0d;
                                } else {
                                    d10 = Math.max(150.0d, location.getSpeed() * 14.0d);
                                }
                            } else {
                                d10 = 80.0d;
                            }
                            if (e1Var2.h() < d10) {
                                r(e9.F1("In {0}, {1}", new Object[]{x5.T(e1Var2.h()), ((y7.e2) arrayList2.get(num.intValue())).f9996b}, null, null, 28), "s" + num);
                            }
                        }
                        GuidanceService guidanceService3 = GuidanceService.P;
                        e9.x1();
                        return;
                    }
                    throw new NoSuchElementException("Array is empty.");
                }
            }
        }
    }

    public static void q(bg bgVar) {
        y7.u uVar;
        y7.u i10;
        y7.u uVar2;
        s8.j.f("c", bgVar);
        if (i() == bgVar) {
            f();
            return;
        }
        f2117h.setValue(bgVar);
        h8.c cVar = null;
        x(null);
        w(null);
        f2119j.setValue(null);
        f2118i.setValue(d8.v.P);
        wc wcVar = wc.f2330a;
        wc.a();
        fe feVar = fe.f1630a;
        y7.i o10 = fe.o();
        id idVar = f2112b;
        if (idVar != null) {
            uVar = idVar.d();
        } else {
            uVar = null;
        }
        if ((!wc.k() && uVar != null) || (i10 = wc.i()) == null) {
            uVar2 = uVar;
        } else {
            uVar2 = i10;
        }
        if (o10 != null && uVar2 != null) {
            d9.z.r(h7.f1718b, null, null, new a1.e0(bgVar, uVar2, o10, cVar, 6), 3);
        }
    }

    public static void r(String str, String str2) {
        uk.f2252a.getClass();
        if (uk.l() && f2132w.add(str2)) {
            nm nmVar = nm.f1961a;
            nm.e(str, nm.b());
        }
    }

    public static void s(ni niVar) {
        s8.j.f("pin", niVar);
        String str = null;
        w(null);
        f2125p.setValue(null);
        y7.u uVar = niVar.f1958d;
        String str2 = niVar.f1956b;
        String str3 = niVar.e;
        if (str3.length() != 0) {
            str = str3;
        }
        x(new od(uVar, str2, str, niVar));
    }

    public static void t(y7.f fVar) {
        y7.u uVar = fVar.e;
        String str = fVar.f10002b;
        if (str == null) {
            str = fVar.b();
        }
        u(uVar, str, e9.i1(fVar));
        id idVar = f2112b;
        if (idVar != null) {
            id.e(idVar, uVar);
        }
    }

    public static void u(y7.u uVar, String str, String str2) {
        s8.j.f("title", str);
        w(null);
        f2125p.setValue(null);
        x(new od(uVar, str, str2, null));
    }

    public static void v(boolean z3) {
        f2114d.setValue(Boolean.valueOf(z3));
    }

    public static void w(y7.c2 c2Var) {
        f2121l.setValue(c2Var);
    }

    public static void x(od odVar) {
        f2120k.setValue(odVar);
    }

    public static double y(y7.r rVar) {
        double d10 = rVar.f10163c;
        double d11 = rVar.f10161a;
        if (d10 < d11) {
            d10 += 360;
        }
        double d12 = d10 - d11;
        double d13 = 111195;
        double d14 = rVar.f10162b;
        double d15 = rVar.f10164d;
        return Math.max(Math.cos((((d14 + d15) / 2) * 3.141592653589793d) / 180) * (d12 * d13), (d15 - d14) * d13) / 1000;
    }
}
