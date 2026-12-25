package y7;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f10087a = d8.l.q0(new String[]{"suburb", "quarter", "neighbourhood", "hamlet", "locality", "village", "isolated_dwelling", "farm"});

    /* renamed from: b, reason: collision with root package name */
    public static final Object f10088b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f10089c;

    static {
        c8.j jVar = new c8.j("capital", Double.valueOf(3.0d));
        Double valueOf = Double.valueOf(2.5d);
        c8.j jVar2 = new c8.j("state_capital", valueOf);
        c8.j jVar3 = new c8.j("city", valueOf);
        Double valueOf2 = Double.valueOf(1.0d);
        f10088b = d8.c0.I(jVar, jVar2, jVar3, new c8.j("town", valueOf2));
        f10089c = d8.c0.I(new c8.j("capital", valueOf), new c8.j("state_capital", valueOf), new c8.j("city", valueOf), new c8.j("town", Double.valueOf(1.6d)), new c8.j("village", valueOf2), new c8.j("suburb", Double.valueOf(1.5d)));
    }

    public static final f a(i iVar, final u uVar, final Map map, final double d10, final Long l10) {
        Object obj;
        Object next;
        final String t3 = e2.a.t("SELECT kind, poi, name, alias, lat, lon, rank, detail, id FROM features WHERE id < 1099511627776 AND kind IN (", d8.o.n0(d8.o.z0(map.keySet()), ",", null, null, new v2.d(6), 30), ") AND cell BETWEEN ? AND ?");
        final int i10 = 0;
        o oVar = (o) iVar.U.c(new r8.c() { // from class: y7.i2
            @Override // r8.c
            public final Object g(Object obj2) {
                switch (i10) {
                    case 0:
                        g2 g2Var = (g2) obj2;
                        s8.j.f("it", g2Var);
                        return l2.b(t3, uVar, d10, l10, map, g2Var, 0L);
                    default:
                        g2 g2Var2 = (g2) obj2;
                        s8.j.f("it", g2Var2);
                        return l2.b(t3, uVar, d10, l10, map, g2Var2, 1152921504606846976L);
                }
            }
        });
        if (oVar != null && oVar.f10110a < 15000.0d) {
            return oVar.f10111b;
        }
        final int i11 = 1;
        r8.c cVar = new r8.c() { // from class: y7.i2
            @Override // r8.c
            public final Object g(Object obj2) {
                switch (i11) {
                    case 0:
                        g2 g2Var = (g2) obj2;
                        s8.j.f("it", g2Var);
                        return l2.b(t3, uVar, d10, l10, map, g2Var, 0L);
                    default:
                        g2 g2Var2 = (g2) obj2;
                        s8.j.f("it", g2Var2);
                        return l2.b(t3, uVar, d10, l10, map, g2Var2, 1152921504606846976L);
                }
            }
        };
        d1 d1Var = iVar.V;
        if (d1Var != null) {
            obj = d1Var.c(cVar);
        } else {
            obj = null;
        }
        Iterator it = d8.l.f0(new o[]{oVar, (o) obj}).iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                double d11 = ((o) next).f10110a;
                do {
                    Object next2 = it.next();
                    double d12 = ((o) next2).f10110a;
                    if (Double.compare(d11, d12) > 0) {
                        next = next2;
                        d11 = d12;
                    }
                } while (it.hasNext());
            }
        }
        o oVar2 = (o) next;
        if (oVar2 == null) {
            return null;
        }
        return oVar2.f10111b;
    }

    public static final o b(String str, u uVar, double d10, Long l10, Map map, g2 g2Var, long j7) {
        Object obj;
        double d11;
        List c10 = c(g2Var, str, uVar, d10, 4, j7);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : c10) {
            o oVar = (o) obj2;
            if (oVar.f10110a <= d10) {
                long j9 = oVar.f10111b.f10001a;
                if (l10 == null || j9 != l10.longValue()) {
                    arrayList.add(obj2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(d8.p.T(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj3 = arrayList.get(i10);
            i10++;
            o oVar2 = (o) obj3;
            double d12 = oVar2.f10110a;
            f fVar = oVar2.f10111b;
            Double d13 = (Double) map.get(fVar.f10003c);
            if (d13 != null) {
                d11 = d13.doubleValue();
            } else {
                d11 = 1.0d;
            }
            arrayList2.add(new o(d12 / d11, fVar));
        }
        Iterator it = arrayList2.iterator();
        if (!it.hasNext()) {
            obj = null;
        } else {
            Object next = it.next();
            if (it.hasNext()) {
                double d14 = ((o) next).f10110a;
                do {
                    Object next2 = it.next();
                    double d15 = ((o) next2).f10110a;
                    if (Double.compare(d14, d15) > 0) {
                        next = next2;
                        d14 = d15;
                    }
                } while (it.hasNext());
            }
            obj = next;
        }
        return (o) obj;
    }

    public static final List c(g2 g2Var, String str, u uVar, double d10, int i10, long j7) {
        ArrayList arrayList;
        double d11;
        long nativeGetLong;
        int i11 = 4095;
        int min = Math.min(4095, (int) j.l(uVar.f10211b, 12));
        double d12 = uVar.f10210a;
        int m10 = (int) j.m(d12, 12);
        double k10 = j.k(Math.min(80.0d, Math.abs(d12) + 1), 12);
        int i12 = 1;
        while (true) {
            arrayList = new ArrayList();
            int i13 = 0;
            int max = Math.max(0, m10 - i12);
            int min2 = Math.min(i11, m10 + i12);
            if (max <= min2) {
                while (true) {
                    o2 g5 = g2Var.g(str);
                    int i14 = max << 12;
                    g5.b(1, Math.max(0, min - i12) | i14);
                    g5.b(2, i14 | Math.min(i11, min + i12));
                    while (g5.i()) {
                        try {
                            i6.a aVar = g5.f10128a;
                            aVar.e();
                            nativeGetLong = BundledSQLiteStatementKt.nativeGetLong(aVar.Q, 8);
                            f g10 = g(g5, nativeGetLong + j7);
                            double d13 = k10;
                            arrayList.add(new o(uVar.b(g10.e), g10));
                            k10 = d13;
                        } finally {
                            g5.g();
                        }
                    }
                    d11 = k10;
                    if (max == min2) {
                        break;
                    }
                    max++;
                    k10 = d11;
                    i11 = 4095;
                }
            } else {
                d11 = k10;
            }
            double d14 = i12 * d11;
            if (d14 >= d10 || i12 >= 1024) {
                break;
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i15 = 0;
                while (i15 < size) {
                    Object obj = arrayList.get(i15);
                    i15++;
                    if (((o) obj).f10110a <= d14 && (i13 = i13 + 1) < 0) {
                        z.c.O();
                        throw null;
                    }
                }
            }
            if (i13 >= i10) {
                break;
            }
            i12 *= 2;
            k10 = d11;
            i11 = 4095;
        }
        return d8.o.A0(arrayList, new h1(1));
    }

    public static final ArrayList d(g2 g2Var, String str, String str2, u uVar, long j7) {
        a9.l lVar;
        int i10;
        o2 o2Var;
        Iterator it;
        long j9;
        int codePointCount = str2.codePointCount(0, str2.length());
        a9.l lVar2 = new a9.l();
        lVar2.Q = new ArrayList();
        e(g2Var, uVar, codePointCount, lVar2, str);
        int i11 = 1;
        if (((ArrayList) lVar2.Q).size() >= 20000 && uVar != null) {
            double d10 = 180;
            double d11 = 256;
            int i12 = (int) (((uVar.f10211b + d10) / 360) * d11);
            i10 = 8;
            int b10 = (int) (((1 - (u8.b.b(Math.tan((Math.min(85.05112877980659d, Math.max(-85.05112877980659d, uVar.f10210a)) * 3.141592653589793d) / d10)) / 3.141592653589793d)) / 2) * d11);
            int i13 = -1;
            x8.b bVar = new x8.b(-1, 1, 1);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = bVar.iterator();
            while (true) {
                x8.c cVar = (x8.c) it2;
                if (!cVar.R) {
                    break;
                }
                Object next = cVar.next();
                int intValue = ((Number) next).intValue() + b10;
                if (intValue >= 0 && intValue < 256) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i14 = 0;
            while (i14 < size) {
                Object obj = arrayList.get(i14);
                i14++;
                int intValue2 = ((Number) obj).intValue();
                x8.b bVar2 = new x8.b(i13, i11, i11);
                ArrayList arrayList3 = new ArrayList(d8.p.T(bVar2, 10));
                Iterator it3 = bVar2.iterator();
                while (true) {
                    x8.c cVar2 = (x8.c) it3;
                    if (cVar2.R) {
                        arrayList3.add("g" + (((cVar2.nextInt() + i12) & 255) | ((b10 + intValue2) << 8)));
                        b10 = b10;
                    }
                }
                d8.t.W(arrayList3, arrayList2);
                i13 = -1;
                i11 = 1;
            }
            lVar = lVar2;
            e(g2Var, uVar, codePointCount, lVar, s.y.d("(", str, ") AND geo : (", d8.o.n0(arrayList2, " OR ", null, null, null, 62), ")"));
            HashSet hashSet = new HashSet();
            Iterable iterable = (Iterable) lVar.Q;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : iterable) {
                if (hashSet.add(Long.valueOf(((k2) obj2).f10064a))) {
                    arrayList4.add(obj2);
                }
            }
            lVar.Q = arrayList4;
        } else {
            lVar = lVar2;
            i10 = 8;
        }
        List list = (List) lVar.Q;
        if (list.size() > 1) {
            d8.s.V(list, new h1(2));
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = (ArrayList) lVar.Q;
        Iterator it4 = arrayList6.subList(0, Math.min(250, arrayList6.size())).iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            s8.j.e("next(...)", next2);
            long j10 = ((k2) next2).f10064a;
            o2 g5 = g2Var.g("SELECT kind, poi, name, alias, lat, lon, rank, detail FROM features WHERE id=?");
            g5.d(j10, 1);
            try {
                if (g5.i()) {
                    f g10 = g(g5, j10 + j7);
                    c8.o oVar = r2.f10165a;
                    String str3 = g10.f10002b;
                    String str4 = BuildConfig.FLAVOR;
                    if (str3 == null) {
                        str3 = BuildConfig.FLAVOR;
                    }
                    String a10 = r2.a(str3);
                    double i15 = i(a10, str2);
                    String j11 = g5.j(3);
                    if (j11 != null) {
                        str4 = j11;
                    }
                    Iterator it5 = a9.n.r0(str4, new String[]{" · "}).iterator();
                    while (it5.hasNext()) {
                        i15 = Math.max(i15, i(r2.a((String) it5.next()), str2));
                    }
                    double e = g5.e(6) + i15;
                    if (uVar != null) {
                        it = it4;
                        j9 = j10;
                        o2Var = g5;
                        try {
                            e -= (Math.log((uVar.b(g10.e) / 1000) + 1) * i10) / Math.log(2.0d);
                        } catch (Throwable th) {
                            th = th;
                            o2Var.g();
                            throw th;
                        }
                    } else {
                        it = it4;
                        j9 = j10;
                        o2Var = g5;
                    }
                    arrayList5.add(new i0(g10, (n) n.T.get(f2.e.l((int) (j9 >> 40), 0, 2)), a10, e));
                } else {
                    it = it4;
                    o2Var = g5;
                }
                o2Var.g();
                it4 = it;
                i10 = 8;
            } catch (Throwable th2) {
                th = th2;
                o2Var = g5;
            }
        }
        return arrayList5;
    }

    public static final void e(g2 g2Var, u uVar, int i10, a9.l lVar, String str) {
        long nativeGetLong;
        o2 g5 = g2Var.g("\n        SELECT f.id, f.lat, f.lon, f.rank, length(f.name) FROM features_fts JOIN features f ON f.id = features_fts.rowid\n        WHERE features_fts MATCH ? LIMIT 20000\n        ");
        g5.c(1, str);
        while (g5.i()) {
            try {
                double e = g5.e(3);
                int i11 = 8;
                if (uVar != null) {
                    e -= (Math.log((uVar.b(new u(g5.e(1), g5.e(2))) / 1000) + 1) * 8) / Math.log(2.0d);
                }
                int f10 = g5.f(4) - i10;
                if (f10 <= 1) {
                    i11 = 40;
                } else {
                    if (f10 < 8) {
                    }
                    ArrayList arrayList = (ArrayList) lVar.Q;
                    i6.a aVar = g5.f10128a;
                    aVar.e();
                    nativeGetLong = BundledSQLiteStatementKt.nativeGetLong(aVar.Q, 0);
                    arrayList.add(new k2(e, nativeGetLong));
                }
                e += i11;
                ArrayList arrayList2 = (ArrayList) lVar.Q;
                i6.a aVar2 = g5.f10128a;
                aVar2.e();
                nativeGetLong = BundledSQLiteStatementKt.nativeGetLong(aVar2.Q, 0);
                arrayList2.add(new k2(e, nativeGetLong));
            } catch (Throwable th) {
                g5.g();
                throw th;
            }
        }
        g5.g();
    }

    public static final List f(i iVar, List list, final u uVar, final int i10, final double d10) {
        String str;
        int i11;
        s8.j.f("<this>", iVar);
        if (!list.isEmpty() && i10 > 0) {
            ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((s0) it.next()).ordinal() + 1));
            }
            final String t3 = e2.a.t("SELECT kind, poi, name, alias, lat, lon, rank, detail, id FROM features WHERE poi IN (", d8.o.n0(d8.o.z0(d8.o.e0(arrayList)), ",", null, null, null, 62), ") AND cell BETWEEN ? AND ?");
            List<o> list2 = (List) iVar.U.c(new r8.c() { // from class: y7.j2
                @Override // r8.c
                public final Object g(Object obj) {
                    g2 g2Var = (g2) obj;
                    s8.j.f("it", g2Var);
                    return l2.c(g2Var, t3, uVar, d10, i10 * 2, 0L);
                }
            });
            ArrayList arrayList2 = new ArrayList();
            for (o oVar : list2) {
                double d11 = oVar.f10110a;
                f fVar = oVar.f10111b;
                String str2 = fVar.f10002b;
                s0 s0Var = fVar.f10004d;
                if (d11 > d10 || arrayList2.size() >= i10) {
                    break;
                }
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList2.get(i12);
                        i12++;
                        f fVar2 = (f) obj;
                        s0 s0Var2 = fVar2.f10004d;
                        String str3 = fVar2.f10002b;
                        if (s0Var2 == s0Var && (s8.j.b(str3, str2) || str2 == null || str3 == null)) {
                            double b10 = fVar2.e.b(fVar.e);
                            if (str2 == null) {
                                i11 = 15;
                            } else {
                                i11 = 80;
                            }
                            if (b10 < i11) {
                                break;
                            }
                        }
                    }
                }
                if (str2 != null) {
                    String str4 = fVar.f10006g;
                    if (s0Var == null || (str = j.o(s0Var.P, new String[0])) == null) {
                        str = BuildConfig.FLAVOR;
                    }
                    fVar = f.a(fVar, d8.o.n0(d8.l.f0(new String[]{str4, str, fVar.f10005f}), " · ", null, null, null, 62));
                }
                arrayList2.add(fVar);
            }
            return arrayList2;
        }
        return d8.v.P;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final y7.f g(y7.o2 r12, long r13) {
        /*
            r0 = 2
            java.lang.String r4 = r12.j(r0)
            r0 = 0
            if (r4 == 0) goto L33
            boolean r1 = y7.r2.d(r4)
            if (r1 == 0) goto Lf
            goto L33
        Lf:
            r1 = 3
            java.lang.String r1 = r12.j(r1)
            if (r1 == 0) goto L33
            r2 = 6
            java.lang.String r3 = " · "
            r5 = 0
            int r2 = a9.n.f0(r1, r3, r5, r5, r2)
            r3 = -1
            if (r2 != r3) goto L22
            goto L2b
        L22:
            java.lang.String r1 = r1.substring(r5, r2)
            java.lang.String r2 = "substring(...)"
            s8.j.e(r2, r1)
        L2b:
            boolean r2 = y7.r2.d(r1)
            if (r2 == 0) goto L33
            r9 = r1
            goto L34
        L33:
            r9 = r0
        L34:
            y7.f r1 = new y7.f
            r2 = 0
            java.lang.String r2 = r12.j(r2)
            if (r2 != 0) goto L3f
            java.lang.String r2 = ""
        L3f:
            r5 = r2
            i6.a r2 = r12.f10128a
            r2.e()
            long r2 = r2.Q
            r6 = 1
            int r2 = androidx.sqlite.driver.bundled.BundledSQLiteStatementKt.i(r2, r6)
            r3 = 5
            if (r2 != r3) goto L51
        L4f:
            r6 = r0
            goto L64
        L51:
            y7.r0 r0 = y7.s0.Companion
            int r2 = r12.f(r6)
            r0.getClass()
            k8.b r0 = y7.s0.J0
            int r2 = r2 - r6
            java.lang.Object r0 = d8.o.k0(r0, r2)
            y7.s0 r0 = (y7.s0) r0
            goto L4f
        L64:
            y7.u r7 = new y7.u
            r0 = 4
            double r10 = r12.e(r0)
            double r2 = r12.e(r3)
            r7.<init>(r10, r2)
            r0 = 7
            java.lang.String r8 = r12.j(r0)
            r2 = r13
            r1.<init>(r2, r4, r5, r6, r7, r8, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.l2.g(y7.o2, long):y7.f");
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x05e6, code lost:
    
        if (r2 == null) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0237, code lost:
    
        if (r0 == null) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x025a  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List h(y7.i r28, java.lang.String r29, final y7.u r30, int r31) {
        /*
            Method dump skipped, instructions count: 1632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.l2.h(y7.i, java.lang.String, y7.u, int):java.util.List");
    }

    public static final double i(String str, String str2) {
        if (str.length() != 0) {
            if (str.equals(str2)) {
                return 60.0d;
            }
            if (a9.u.R(str, str2, false)) {
                if (str.charAt(str2.length()) == ' ') {
                    return 30.0d;
                }
                return 20.0d;
            }
            if (a9.n.V(str, " ".concat(str2), false)) {
                return 12.0d;
            }
            return 0.0d;
        }
        return 0.0d;
    }
}
