package com.oxprobabillity.hardtack;

import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.icu.util.TimeUnit;
import com.github.luben.zstd.BuildConfig;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b8 {

    /* renamed from: g, reason: collision with root package name */
    public static volatile long f1470g;

    /* renamed from: h, reason: collision with root package name */
    public static d9.p1 f1471h;

    /* renamed from: i, reason: collision with root package name */
    public static d9.p1 f1472i;

    /* renamed from: o, reason: collision with root package name */
    public static long f1478o;

    /* renamed from: p, reason: collision with root package name */
    public static d9.p1 f1479p;

    /* renamed from: a, reason: collision with root package name */
    public static final b8 f1465a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1466b = k2.s.x(d8.v.P);

    /* renamed from: c, reason: collision with root package name */
    public static final w2.s f1467c = new w2.s();

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f1468d = k2.s.x(Double.valueOf(0.0d));
    public static final HashMap e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f1469f = new ConcurrentHashMap();

    /* renamed from: j, reason: collision with root package name */
    public static final a1.p1 f1473j = new a1.p1(12);

    /* renamed from: k, reason: collision with root package name */
    public static final HashMap f1474k = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public static final HashSet f1475l = new HashSet();

    /* renamed from: m, reason: collision with root package name */
    public static final HashMap f1476m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public static final ConcurrentHashMap f1477n = new ConcurrentHashMap();

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(9:5|6|7|(1:(1:(7:11|12|13|14|15|(8:19|(1:23)|24|(1:28)|29|(1:33)|34|35)|37)(2:68|69))(1:70))(3:82|(1:84)|75)|71|72|73|(5:76|14|15|(9:17|19|(2:21|23)|24|(2:26|28)|29|(2:31|33)|34|35)|37)|75))|88|6|7|(0)(0)|71|72|73|(0)|75|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0176, code lost:
    
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x017c, code lost:
    
        r4 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0147, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0112, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0113, code lost:
    
        r2 = r15;
        r1 = r0;
        r15 = r10;
        r3 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x010c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x010d, code lost:
    
        r2 = r15;
        r1 = r9;
        r15 = r10;
        r3 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(com.oxprobabillity.hardtack.o7 r15, int r16, java.lang.String r17, j8.c r18) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.b8.a(com.oxprobabillity.hardtack.o7, int, java.lang.String, j8.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0242, code lost:
    
        r0 = r9.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x024e, code lost:
    
        if (r0.hasNext() == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0250, code lost:
    
        r3 = (java.util.Map.Entry) r0.next();
        r6 = (java.lang.String) r3.getKey();
        r3 = (c8.p) r3.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x026e, code lost:
    
        if (((java.lang.Number) r3.P).longValue() != 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x027e, code lost:
    
        if ((r7 - ((java.lang.Number) r3.R).longValue()) <= 30000) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x028a, code lost:
    
        if (com.oxprobabillity.hardtack.b8.f1476m.values().contains(r6) == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x028c, code lost:
    
        a1.p1.O(com.oxprobabillity.hardtack.b8.f1473j, r6, null, 6);
        p(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0373 -> B:10:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(j8.c r26) {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.b8.b(j8.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(1:40)(1:164)|41|(1:43)(3:(1:161)|162|163)|44|(1:159)(2:48|(9:50|51|52|53|54|56|(3:58|59|60)(1:143)|61|(5:62|(10:65|(1:67)|68|(9:70|71|72|73|(1:75)(1:103)|76|329|81|(3:84|85|(6:88|89|(2:91|(1:93)(1:97))(1:98)|94|95|96)(1:87))(1:83))(1:108)|144|145|146|147|148|63)|136|137|138))(1:157))|158|53|54|56|(0)(0)|61|(6:62|(1:63)|136|137|138|87)) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03c2, code lost:
    
        if (s8.j.b(r12.f1987j, "phone") != false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x03dd, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x03e0, code lost:
    
        if (r20 == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x03e6, code lost:
    
        if (r29 <= 0) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x03ea, code lost:
    
        if (r1 != r29) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0400, code lost:
    
        throw new com.oxprobabillity.hardtack.p7(com.oxprobabillity.hardtack.e9.F1("The connection dropped. Tap to try again.", new java.lang.Object[0], null, null, 28), 200, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0401, code lost:
    
        r5 = new com.oxprobabillity.hardtack.q7(r1, null, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0408, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x040d, code lost:
    
        if (r0 == null) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x040f, code lost:
    
        r3 = r0.longValue();
        r8 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x041f, code lost:
    
        if (r1 < java.lang.Math.min(r8, r3)) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0421, code lost:
    
        r5 = new com.oxprobabillity.hardtack.q7(r1 - r21, r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x043e, code lost:
    
        throw new com.oxprobabillity.hardtack.p7(com.oxprobabillity.hardtack.e9.F1("The connection dropped. Tap to try again.", new java.lang.Object[0], null, null, 28), 206, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0416, code lost:
    
        r3 = r26;
        r8 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03c4, code lost:
    
        r11.getFD().sync();
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x03cc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x03cd, code lost:
    
        r2 = com.oxprobabillity.hardtack.ui.f2238a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x03dc, code lost:
    
        throw new com.oxprobabillity.hardtack.p7(com.oxprobabillity.hardtack.ui.e(r12.f1987j, r0), -1, null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x047b A[Catch: all -> 0x0288, TryCatch #7 {all -> 0x0288, blocks: (B:52:0x0273, B:54:0x029e, B:111:0x03dd, B:118:0x03ed, B:119:0x0400, B:120:0x0401, B:123:0x040f, B:124:0x0419, B:126:0x0421, B:127:0x042b, B:128:0x043e, B:151:0x0446, B:152:0x0449, B:154:0x044b, B:155:0x045a, B:170:0x045b, B:172:0x047b, B:173:0x047f, B:174:0x0482, B:148:0x0444, B:60:0x02ae, B:61:0x02c6, B:63:0x02e5, B:65:0x02eb, B:68:0x02fe, B:71:0x0307, B:73:0x030c, B:76:0x031f, B:77:0x0329, B:80:0x033a, B:81:0x033b, B:85:0x0349, B:89:0x0358, B:91:0x0360, B:93:0x036a, B:95:0x038e, B:96:0x0391, B:97:0x037c, B:98:0x0389, B:101:0x03a7, B:102:0x03a8, B:103:0x0319, B:109:0x03ba, B:131:0x03c4, B:134:0x03cd, B:135:0x03dc, B:106:0x03aa, B:107:0x03b9, B:137:0x043f, B:138:0x0443, B:141:0x02b3, B:142:0x02c1), top: B:36:0x0227, inners: #1, #3, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02eb A[Catch: all -> 0x0379, TryCatch #8 {all -> 0x0379, blocks: (B:60:0x02ae, B:61:0x02c6, B:63:0x02e5, B:65:0x02eb, B:68:0x02fe, B:71:0x0307, B:73:0x030c, B:76:0x031f, B:77:0x0329, B:80:0x033a, B:81:0x033b, B:85:0x0349, B:89:0x0358, B:91:0x0360, B:93:0x036a, B:95:0x038e, B:96:0x0391, B:97:0x037c, B:98:0x0389, B:101:0x03a7, B:102:0x03a8, B:103:0x0319, B:109:0x03ba, B:131:0x03c4, B:134:0x03cd, B:135:0x03dc, B:106:0x03aa, B:107:0x03b9, B:137:0x043f, B:138:0x0443, B:141:0x02b3, B:142:0x02c1, B:79:0x032a), top: B:56:0x02a9, outer: #7, inners: #0, #5, #9, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.oxprobabillity.hardtack.z7, j8.c] */
    /* JADX WARN: Type inference failed for: r7v11, types: [long] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [u9.t] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(com.oxprobabillity.hardtack.o7 r39, int r40, java.lang.String r41, j8.c r42) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.b8.c(com.oxprobabillity.hardtack.o7, int, java.lang.String, j8.c):java.lang.Object");
    }

    public static void d(of ofVar) {
        long j7;
        String F1;
        s8.j.f("source", ofVar);
        long j9 = ofVar.f1999g;
        o7 o10 = o(ofVar.f1994a);
        if (o10 != null) {
            n7 n7Var = o10.f1980b;
            if (n7Var != n7.T && n7Var != n7.R) {
                return;
            }
            u(o10.f1979a.f1994a);
            return;
        }
        uk.f2252a.getClass();
        String a10 = uk.a();
        k2.j1 j1Var = ui.f2238a;
        if (ui.o(a10)) {
            if (j9 <= ui.k(a10)) {
                long max = Math.max(0L, (ui.g(a10) - t(a10)) - ui.t(a10));
                if (j9 >= max) {
                    boolean equals = a10.equals("phone");
                    Object[] objArr = {h7.h(j9), h7.h(max)};
                    if (equals) {
                        F1 = e9.F1("This needs {0} and the phone has {1} free. Delete something or choose a smaller version.", objArr, null, null, 28);
                    } else {
                        F1 = e9.F1("This needs {0} and the SD card has {1} free. Delete something or choose a smaller version.", objArr, null, null, 28);
                    }
                    throw new bj(F1);
                }
                if (!a10.equals("phone")) {
                    j7 = 16777216;
                } else if (j9 > 20000000000L) {
                    j7 = 134217728;
                } else if (j9 > 2000000000) {
                    j7 = 67108864;
                } else {
                    j7 = 33554432;
                }
                long j10 = j7;
                List k10 = k();
                n7 n7Var2 = n7.P;
                w(d8.o.w0(k10, new o7(ofVar, ofVar.f1999g, j10, 0L, a10, 496)));
                e9.Z0();
                v();
                r();
                return;
            }
            throw new bj(e9.F1("This card can't hold files bigger than 4 GB. Save this one in the phone, or choose a smaller version.", new Object[0], null, null, 28));
        }
        throw new bj(ui.i());
    }

    public static void e(String str, String str2, int i10, String str3, Long l10) {
        long j7;
        Object d10;
        o7 o10 = o(str);
        if (o10 != null && o10.f1980b == n7.Q) {
            HashMap hashMap = f1474k;
            List list = (List) hashMap.get(str);
            int i11 = 1;
            h8.c cVar = null;
            if (list != null && list.size() > 1 && !str3.equals("lb.download.kiwix.org")) {
                c8.o oVar = gg.f1669a;
                if (gg.b() && (i10 == 0 || i10 >= 300)) {
                    if (i10 != 404 && i10 != 410) {
                        a1.p1.O(f1473j, str3, l10, 4);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            String str4 = (String) obj;
                            s8.j.f("url", str4);
                            try {
                                d10 = new URI(str4).getHost();
                            } catch (Throwable th) {
                                d10 = za.b.d(th);
                            }
                            if (d10 instanceof c8.l) {
                                d10 = null;
                            }
                            String str5 = (String) d10;
                            if (str5 == null) {
                                str5 = BuildConfig.FLAVOR;
                            }
                            if (!str5.equals(str3)) {
                                arrayList.add(obj);
                            }
                        }
                        hashMap.put(str, arrayList);
                    }
                    if (z.c.K(404, 410, 429, 503).contains(Integer.valueOf(i10))) {
                        r();
                        return;
                    }
                }
            }
            int i12 = 3;
            if (i10 == 429) {
                long currentTimeMillis = System.currentTimeMillis();
                if (l10 != null) {
                    j7 = l10.longValue();
                } else {
                    j7 = 60;
                }
                long j9 = (j7 * 1000) + currentTimeMillis;
                d9.p1 p1Var = f1479p;
                if (p1Var == null || !p1Var.c()) {
                    f1479p = d9.z.r(h7.f1718b, null, null, new x7(j9, null), 3);
                    return;
                }
                return;
            }
            if (i10 != 404 && i10 != 410) {
                if (i10 == -1) {
                    ui.p(null);
                    if (o10.d()) {
                        h(str, str2);
                        return;
                    }
                    return;
                }
                c8.o oVar2 = gg.f1669a;
                if (!gg.b()) {
                    x5.U();
                    return;
                }
                f(str, new s4(18));
                if (o10.f1986i >= 12) {
                    h(str, str2);
                    return;
                } else {
                    d9.z.r(h7.f1718b, null, null, new s7(o10, cVar, i11), 3);
                    return;
                }
            }
            d9.z.r(h7.f1718b, null, null, new g0(2, cVar, i12), 3);
            h(str, e9.F1("The publisher replaced this file with a newer version. Tap to get the new one.", new Object[0], null, null, 28));
        }
    }

    public static void f(String str, r8.c cVar) {
        List<o7> k10 = k();
        ArrayList arrayList = new ArrayList(d8.p.T(k10, 10));
        for (o7 o7Var : k10) {
            if (s8.j.b(o7Var.f1979a.f1994a, str)) {
                o7Var = (o7) cVar.g(o7Var);
            }
            arrayList.add(o7Var);
        }
        w(arrayList);
    }

    public static void g(String str, int i10, d9.b1 b1Var) {
        HashMap hashMap = (HashMap) e.get(str);
        if (hashMap != null && s8.j.b(hashMap.get(Integer.valueOf(i10)), b1Var)) {
            hashMap.remove(Integer.valueOf(i10));
            f1476m.remove(new c8.j(str, Integer.valueOf(i10)));
        }
    }

    public static void h(String str, String str2) {
        y(str);
        f(str, new x2(str2, 3));
        v();
        r();
    }

    public static void i(o7 o7Var) {
        k2.j1 j1Var = ui.f2238a;
        ui.d(o7Var.f1987j, "Partial/" + o7Var.c().getName());
        of ofVar = o7Var.f1979a;
        f1469f.remove(ofVar.f1994a);
        f1467c.remove(ofVar.f1994a);
    }

    public static String j() {
        long max;
        TimeUnit timeUnit;
        String str;
        if (m() >= 20000.0d && l() > 0) {
            long l10 = (long) (l() / m());
            if (l10 >= 86400) {
                max = l10 / 86400;
                timeUnit = MeasureUnit.DAY;
                str = "DAY";
            } else if (l10 >= 3600) {
                max = l10 / 3600;
                timeUnit = MeasureUnit.HOUR;
                str = "HOUR";
            } else if (l10 >= 60) {
                max = l10 / 60;
                timeUnit = MeasureUnit.MINUTE;
                str = "MINUTE";
            } else {
                max = Math.max(1L, l10);
                timeUnit = MeasureUnit.SECOND;
                str = "SECOND";
            }
            s8.j.e(str, timeUnit);
            return x(max, timeUnit);
        }
        return null;
    }

    public static List k() {
        return (List) f1466b.getValue();
    }

    public static long l() {
        List k10 = k();
        ArrayList arrayList = new ArrayList();
        for (Object obj : k10) {
            o7 o7Var = (o7) obj;
            if (o7Var.f1980b != n7.T && o7Var.d()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        long j7 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            o7 o7Var2 = (o7) obj2;
            j7 += Math.max(0L, o7Var2.f1981c - s(o7Var2));
        }
        return j7;
    }

    public static double m() {
        return ((Number) f1468d.getValue()).doubleValue();
    }

    public static boolean n() {
        n7 n7Var;
        List<o7> k10 = k();
        if (k10 == null || !k10.isEmpty()) {
            for (o7 o7Var : k10) {
                if (o7Var.d() && ((n7Var = o7Var.f1980b) == n7.Q || n7Var == n7.S || n7Var == n7.P)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static o7 o(String str) {
        Object obj;
        s8.j.f("id", str);
        Iterator it = k().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (s8.j.b(((o7) obj).f1979a.f1994a, str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (o7) obj;
    }

    public static void p(String str) {
        d9.b1 b1Var;
        Object d10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap hashMap = f1476m;
        for (Map.Entry entry : hashMap.entrySet()) {
            if (s8.j.b((String) entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = keySet.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            o7 o10 = o((String) ((c8.j) next).P);
            if (o10 != null) {
                String str2 = o10.f1979a.f1998f;
                s8.j.f("url", str2);
                try {
                    d10 = new URI(str2).getHost();
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (!(d10 instanceof c8.l)) {
                    obj = d10;
                }
                String str3 = (String) obj;
                if (str3 == null) {
                    str3 = BuildConfig.FLAVOR;
                }
                if (str3.equals("lb.download.kiwix.org")) {
                    arrayList.add(next);
                }
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            c8.j jVar = (c8.j) obj2;
            hashMap.remove(jVar);
            HashMap hashMap2 = (HashMap) e.get(jVar.P);
            if (hashMap2 != null && (b1Var = (d9.b1) hashMap2.remove(jVar.Q)) != null) {
                b1Var.e(null);
            }
        }
        if (!arrayList.isEmpty()) {
            r();
        }
    }

    public static void q() {
        long j7;
        Collection values;
        Iterator it = k().iterator();
        while (it.hasNext()) {
            String str = ((o7) it.next()).f1979a.f1994a;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f1469f.get(str);
            if (concurrentHashMap != null && (values = concurrentHashMap.values()) != null) {
                j7 = d8.o.B0(values);
            } else {
                j7 = 0;
            }
            f1467c.put(str, Long.valueOf(j7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [h8.c, h8.h, d9.y] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v2, types: [h8.c, h8.h, d9.y] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void r() {
        /*
            Method dump skipped, instructions count: 1033
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.b8.r():void");
    }

    public static long s(o7 o7Var) {
        long j7;
        s8.j.f("d", o7Var);
        of ofVar = o7Var.f1979a;
        long j9 = 0;
        if (ofVar.f2007o) {
            j7 = 0;
        } else {
            Iterator it = o7Var.e.iterator();
            j7 = 0;
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                long j10 = o7Var.f1982d;
                j7 += Math.min(j10, o7Var.f1981c - (intValue * j10));
            }
        }
        Long l10 = (Long) f1467c.get(ofVar.f1994a);
        if (l10 != null) {
            j9 = l10.longValue();
        }
        return j7 + j9;
    }

    public static long t(String str) {
        s8.j.f("place", str);
        List k10 = k();
        ArrayList arrayList = new ArrayList();
        for (Object obj : k10) {
            o7 o7Var = (o7) obj;
            if (o7Var.f1980b != n7.T && s8.j.b(o7Var.f1987j, str)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        long j7 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            o7 o7Var2 = (o7) obj2;
            j7 += Math.max(0L, o7Var2.f1981c - s(o7Var2));
        }
        return j7;
    }

    public static void u(String str) {
        s8.j.f("id", str);
        f(str, new s4(20));
        f1474k.remove(str);
        o7 o10 = o(str);
        if (o10 == null) {
            return;
        }
        p1 p1Var = p1.f2026a;
        s1 b10 = p1.b(str);
        if (b10 != null && !s8.j.b(b10.f(), o10.f1979a.f1998f)) {
            i(o10);
            f(str, new b1.k0(13, b10, o10));
        }
        v();
        r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void v() {
        List k10 = k();
        ArrayList arrayList = new ArrayList(d8.p.T(k10, 10));
        Iterator it = k10.iterator();
        while (true) {
            Map map = null;
            Object[] objArr = 0;
            if (it.hasNext()) {
                o7 o7Var = (o7) it.next();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f1469f.get(o7Var.f1979a.f1994a);
                if (concurrentHashMap != null) {
                    map = d8.c0.N(concurrentHashMap);
                }
                if (map == null) {
                    map = d8.w.P;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (!o7Var.e.contains(Integer.valueOf(((Number) entry.getKey()).intValue()))) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                arrayList.add(o7.a(o7Var, null, 0L, null, linkedHashMap, null, 0, 991));
            } else {
                i9.d dVar = h7.f1718b;
                k9.e eVar = d9.j0.f2961a;
                d9.z.r(dVar, k9.d.R, null, new y7(arrayList, objArr == true ? 1 : 0, 0), 2);
                return;
            }
        }
    }

    public static void w(ArrayList arrayList) {
        f1466b.setValue(arrayList);
    }

    public static String x(long j7, TimeUnit timeUnit) {
        List list = jb.f1817a;
        String format = MeasureFormat.getInstance(jb.f().f1658b, MeasureFormat.FormatWidth.SHORT).format(new Measure(Long.valueOf(j7), timeUnit));
        s8.j.e("format(...)", format);
        return format;
    }

    public static void y(String str) {
        Collection<d9.b1> values;
        HashMap hashMap = (HashMap) e.remove(str);
        if (hashMap != null && (values = hashMap.values()) != null) {
            for (d9.b1 b1Var : values) {
                s8.j.c(b1Var);
                b1Var.e(null);
            }
        }
        Set keySet = f1476m.keySet();
        s8.j.e("<get-keys>(...)", keySet);
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            c8.j jVar = (c8.j) it.next();
            s8.j.f("it", jVar);
            if (s8.j.b(jVar.P, str)) {
                it.remove();
            }
        }
        q();
    }

    public static o7 z(o7 o7Var) {
        if (!o7Var.d() || ((o7Var.e.isEmpty() && o7Var.f1983f.isEmpty()) || o7Var.c().exists())) {
            return o7Var;
        }
        return o7.a(o7Var, null, 0L, d8.x.P, d8.w.P, null, 0, 975);
    }
}
