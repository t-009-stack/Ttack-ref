package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class nb {

    /* renamed from: a, reason: collision with root package name */
    public static final nb f1948a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1949b = k2.s.x(d8.v.P);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.f0 f1950c = k2.s.q(new g9(15));

    /* renamed from: d, reason: collision with root package name */
    public static final k2.f0 f1951d = k2.s.q(new g9(16));
    public static final k2.j1 e = k2.s.x(d8.x.P);

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f1952f = new HashMap();

    public static b8.y0 a(String str) {
        Object d10;
        s8.j.f("id", str);
        HashMap hashMap = f1952f;
        synchronized (hashMap) {
            try {
                b8.y0 y0Var = (b8.y0) hashMap.get(str);
                if (y0Var != null) {
                    return y0Var;
                }
                ab j7 = j(str);
                h8.c cVar = null;
                if (j7 != null) {
                    if (j7.f1444a.f1995b != lf.R) {
                        j7 = null;
                    }
                    if (j7 != null) {
                        try {
                            d10 = new b8.y0(j7.a());
                        } catch (Throwable th) {
                            d10 = za.b.d(th);
                        }
                        if (d10 instanceof c8.l) {
                            d10 = null;
                        }
                        b8.y0 y0Var2 = (b8.y0) d10;
                        if (y0Var2 == null) {
                            d9.z.r(h7.f1718b, null, null, new o2(1, cVar, str), 3);
                        } else {
                            f1952f.put(str, y0Var2);
                        }
                        return y0Var2;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static long b(lf lfVar) {
        ArrayList l10 = l(lfVar);
        int size = l10.size();
        long j7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = l10.get(i10);
            i10++;
            j7 += ((ab) obj).f1445b;
        }
        return j7;
    }

    public static void c(String str) {
        b8.y0 y0Var;
        HashMap hashMap = f1952f;
        synchronized (hashMap) {
            y0Var = (b8.y0) hashMap.remove(str);
        }
        if (y0Var != null) {
            try {
                y0Var.close();
            } catch (Throwable th) {
                za.b.d(th);
            }
        }
    }

    public static List d() {
        return (List) f1949b.getValue();
    }

    public static List e() {
        return (List) f1951d.getValue();
    }

    public static List f() {
        return (List) f1950c.getValue();
    }

    public static boolean g(String str) {
        s8.j.f("id", str);
        List f10 = f();
        if (f10 == null || !f10.isEmpty()) {
            Iterator it = f10.iterator();
            while (it.hasNext()) {
                if (s8.j.b(((ab) it.next()).f1444a.f1994a, str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static lf i(String str) {
        s8.j.f("name", str);
        String u02 = a9.n.u0(str, '.', BuildConfig.FLAVOR);
        Locale locale = Locale.ROOT;
        s8.j.e("ROOT", locale);
        String lowerCase = u02.toLowerCase(locale);
        s8.j.e("toLowerCase(...)", lowerCase);
        switch (lowerCase.hashCode()) {
            case 110834:
                if (!lowerCase.equals("pdf")) {
                    return null;
                }
                return lf.V;
            case 120606:
                if (lowerCase.equals("zim")) {
                    return lf.R;
                }
                return null;
            case 120609:
                if (lowerCase.equals("zip")) {
                    return lf.U;
                }
                return null;
            case 3171185:
                if (lowerCase.equals("gguf")) {
                    return lf.T;
                }
                return null;
            default:
                return null;
        }
    }

    public static ab j(String str) {
        Object obj;
        s8.j.f("id", str);
        Iterator it = f().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (s8.j.b(((ab) obj).f1444a.f1994a, str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (ab) obj;
    }

    public static void k(ab abVar, File file, String str) {
        s8.j.f("m", abVar);
        String str2 = abVar.e;
        s8.j.f("part", file);
        s8.j.f("to", str);
        of ofVar = abVar.f1444a;
        String str3 = ofVar.f2001i;
        String str4 = ofVar.f1994a;
        List<ab> d10 = d();
        if (d10 == null || !d10.isEmpty()) {
            for (ab abVar2 : d10) {
                if (s8.j.b(abVar2.f1444a.f1994a, str4) && s8.j.b(abVar2.e, str2) && s8.j.b(abVar2.f1444a.f2001i, str3)) {
                    k2.j1 j1Var = ui.f2238a;
                    File file2 = new File(ui.m(str), str3);
                    file2.delete();
                    if (file.renameTo(file2)) {
                        List<ab> d11 = d();
                        ArrayList arrayList = new ArrayList(d8.p.T(d11, 10));
                        for (ab abVar3 : d11) {
                            if (s8.j.b(abVar3.f1444a.f1994a, str4)) {
                                of ofVar2 = abVar3.f1444a;
                                long j7 = abVar3.f1445b;
                                long j9 = abVar3.f1446c;
                                boolean z3 = abVar3.f1447d;
                                s8.j.f("source", ofVar2);
                                abVar3 = new ab(ofVar2, j7, j9, z3, str);
                            }
                            arrayList.add(abVar3);
                        }
                        o(arrayList);
                        n();
                        c(str4);
                        if (ofVar.f1995b == lf.T) {
                            k2.j1 j1Var2 = l8.f1892a;
                            if (!l8.f1893b) {
                                l8.i();
                            }
                        }
                        k2.j1 j1Var3 = e;
                        j1Var3.setValue(d8.h0.A((Set) j1Var3.getValue(), str4));
                        k2.j1 j1Var4 = ui.f2238a;
                        ui.d(str2, "Modules/" + str3);
                        return;
                    }
                    file.delete();
                    throw new bj(ui.v(str));
                }
            }
        }
        file.delete();
    }

    public static ArrayList l(lf lfVar) {
        List f10 = f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : f10) {
            if (((ab) obj).f1444a.f1995b == lfVar) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x021f, code lost:
    
        if (r4 == null) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m() {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.nb.m():void");
    }

    public static void n() {
        c8.o oVar = ym.f2412a;
        ym.c("library.json", h7.f1719c.b(new q9.d(ab.Companion.serializer(), 0), d()));
    }

    public static void o(List list) {
        f1949b.setValue(list);
    }

    public static void p(of ofVar, File file, long j7, String str) {
        Object obj;
        s8.j.f("source", ofVar);
        s8.j.f("place", str);
        k2.j1 j1Var = ui.f2238a;
        File m10 = ui.m(str);
        String str2 = ofVar.f2001i;
        File file2 = new File(m10, str2);
        String str3 = ofVar.f1994a;
        c(str3);
        Iterator it = d().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (s8.j.b(((ab) obj).f1444a.f1994a, str3)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        ab abVar = (ab) obj;
        file2.delete();
        if (file.renameTo(file2)) {
            List d10 = d();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : d10) {
                if (!s8.j.b(((ab) obj2).f1444a.f1994a, str3)) {
                    arrayList.add(obj2);
                }
            }
            o(d8.o.w0(arrayList, new ab(ofVar, j7, System.currentTimeMillis(), false, str)));
            k2.j1 j1Var2 = e;
            j1Var2.setValue(d8.h0.A((Set) j1Var2.getValue(), str3));
            n();
            if (abVar != null) {
                of ofVar2 = abVar.f1444a;
                String str4 = abVar.e;
                if (!s8.j.b(str4, str) || !s8.j.b(ofVar2.f2001i, str2)) {
                    k2.j1 j1Var3 = ui.f2238a;
                    ui.d(str4, "Modules/" + ofVar2.f2001i);
                    return;
                }
                return;
            }
            return;
        }
        k2.j1 j1Var4 = ui.f2238a;
        throw new bj(ui.v(str));
    }

    public static void q() {
        k2.j1 j1Var = ui.f2238a;
        List<ab> d10 = d();
        ArrayList arrayList = new ArrayList(d8.p.T(d10, 10));
        for (ab abVar : d10) {
            arrayList.add(new ri(abVar.e, a1.a.m("Modules/", abVar.f1444a.f2001i)));
        }
        Set K0 = d8.o.K0(arrayList);
        ArrayList arrayList2 = ui.e;
        ArrayList arrayList3 = new ArrayList(d8.p.T(arrayList2, 10));
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            uk.f2252a.getClass();
            arrayList3.add(new ri(uk.f(), (String) obj));
        }
        LinkedHashSet C = d8.h0.C(K0, arrayList3);
        for (ri riVar : ui.q()) {
            if (C.contains(riVar)) {
                ui.s(d8.o.t0(ui.q(), riVar));
            } else {
                String str = riVar.f2141a;
                String str2 = riVar.f2142b;
                if (ui.o(str)) {
                    if (a9.u.R(str2, "Partial/gone-", false)) {
                        if (ui.f2241d.add(riVar)) {
                            d9.z.r(h7.f1718b, null, null, new xa(riVar, null, 3), 3);
                        }
                    } else {
                        ui.s(d8.o.t0(ui.q(), riVar));
                        ui.d(riVar.f2141a, str2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:1|(2:3|(14:5|6|(1:(1:9)(2:50|51))(2:52|(1:54))|10|11|12|(4:32|33|(1:35)(1:38)|36)(1:14)|15|(1:17)|18|(4:21|(3:23|24|25)(1:27)|26|19)|28|29|30))|55|6|(0)(0)|10|11|12|(0)(0)|15|(0)|18|(1:19)|28|29|30|(2:(0)|(1:43))) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x007f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0080, code lost:
    
        r11 = za.b.d(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(android.net.Uri r11, j8.c r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.oxprobabillity.hardtack.mb
            if (r0 == 0) goto L13
            r0 = r12
            com.oxprobabillity.hardtack.mb r0 = (com.oxprobabillity.hardtack.mb) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            com.oxprobabillity.hardtack.mb r0 = new com.oxprobabillity.hardtack.mb
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r10 = r0.T
            i8.a r12 = i8.a.P
            int r1 = r0.V
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            android.net.Uri r11 = r0.S
            za.b.H(r10)
        L29:
            r5 = r11
            goto L4b
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            za.b.H(r10)
            k9.e r10 = d9.j0.f2961a
            k9.d r10 = k9.d.R
            b2.n r1 = new b2.n
            r4 = 5
            r1.<init>(r11, r3, r4)
            r0.S = r11
            r0.V = r2
            java.lang.Object r10 = d9.z.z(r10, r1, r0)
            if (r10 != r12) goto L29
            return r12
        L4b:
            android.app.Application r10 = com.oxprobabillity.hardtack.h7.g()     // Catch: java.lang.Throwable -> L7f
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r10 = "_display_name"
            java.lang.String[] r6 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L7f
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L7f
            if (r10 == 0) goto L7d
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L6e
            if (r11 == 0) goto L71
            r11 = 0
            java.lang.String r11 = r10.getString(r11)     // Catch: java.lang.Throwable -> L6e
            goto L72
        L6e:
            r0 = move-exception
            r11 = r0
            goto L76
        L71:
            r11 = r3
        L72:
            r10.close()     // Catch: java.lang.Throwable -> L7f
            goto L85
        L76:
            throw r11     // Catch: java.lang.Throwable -> L77
        L77:
            r0 = move-exception
            r12 = r0
            f2.d.j(r10, r11)     // Catch: java.lang.Throwable -> L7f
            throw r12     // Catch: java.lang.Throwable -> L7f
        L7d:
            r11 = r3
            goto L85
        L7f:
            r0 = move-exception
            r10 = r0
            c8.l r11 = za.b.d(r10)
        L85:
            boolean r10 = r11 instanceof c8.l
            if (r10 == 0) goto L8a
            goto L8b
        L8a:
            r3 = r11
        L8b:
            java.lang.String r3 = (java.lang.String) r3
            java.util.List r10 = d()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r10 = r10.iterator()
        L9a:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto Lb5
            java.lang.Object r12 = r10.next()
            r0 = r12
            com.oxprobabillity.hardtack.ab r0 = (com.oxprobabillity.hardtack.ab) r0
            com.oxprobabillity.hardtack.of r0 = r0.f1444a
            java.lang.String r0 = r0.f2001i
            boolean r0 = s8.j.b(r0, r3)
            if (r0 != 0) goto L9a
            r11.add(r12)
            goto L9a
        Lb5:
            o(r11)
            m()
            c8.a0 r10 = c8.a0.f1343a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.nb.h(android.net.Uri, j8.c):java.lang.Object");
    }
}
