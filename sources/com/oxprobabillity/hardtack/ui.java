package com.oxprobabillity.hardtack;

import android.system.ErrnoException;
import android.system.OsConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ui {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f2239b;

    /* renamed from: c, reason: collision with root package name */
    public static List f2240c;
    public static final ArrayList e;

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f2238a = k2.s.x(d8.v.P);

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f2241d = new HashSet();

    static {
        List<String> K = z.c.K("Atlas/atlas.mbtiles", "Atlas/photos/atlas.mbtiles");
        ArrayList arrayList = new ArrayList();
        for (String str : K) {
            d8.t.W(z.c.K(str, e2.a.i(str, "-wal"), e2.a.i(str, "-shm")), arrayList);
        }
        e = arrayList;
    }

    public static File a(String str) {
        s8.j.f("place", str);
        if (str.equals("phone")) {
            return (File) ym.f2414c.getValue();
        }
        File file = new File(r(str), "Atlas");
        if (o(str)) {
            file.mkdirs();
        }
        return file;
    }

    public static oi b(String str) {
        Object obj;
        s8.j.f("place", str);
        Iterator it = h().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((oi) obj).f2010a.equals(str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (oi) obj;
    }

    public static void c(String str) {
        s8.j.f("place", str);
        uk.f2252a.getClass();
        uk.f2264n.E(uk.f2253b[11], str);
        k2.j1 j1Var = uf.f2235a;
        if (!uf.c()) {
            uf.h(null);
        }
        if (!s8.j.b(uk.f(), str)) {
            fe feVar = fe.f1630a;
            if (fe.r()) {
                uk.o(str);
                fe.w();
            }
        }
    }

    public static void d(String str, String str2) {
        s8.j.f("place", str);
        s8.j.f("path", str2);
        if (!o(str)) {
            s(d8.o.e0(d8.o.w0(q(), new ri(str, str2))));
            return;
        }
        File f10 = f(str, str2);
        if (f10.exists()) {
            String str3 = "Partial/gone-" + UUID.randomUUID();
            ri riVar = new ri(str, str3);
            if (!f10.renameTo(f(str, str3))) {
                f10.delete();
                return;
            }
            s(d8.o.w0(q(), riVar));
            if (!f2241d.add(riVar)) {
                return;
            }
            d9.z.r(h7.f1718b, null, null, new xa(riVar, null, 3), 3);
        }
    }

    public static String e(String str, Exception exc) {
        Object next;
        Integer num;
        s8.j.f("place", str);
        z8.e eVar = new z8.e(new z8.f(z8.j.I(exc, new vc(24)), true, si.P));
        if (!eVar.hasNext()) {
            next = null;
        } else {
            next = eVar.next();
        }
        ErrnoException errnoException = (ErrnoException) next;
        if (errnoException != null) {
            num = Integer.valueOf(errnoException.errno);
        } else {
            num = null;
        }
        if (!o(str)) {
            return i();
        }
        int i10 = OsConstants.EFBIG;
        if (num != null && num.intValue() == i10) {
            return e9.F1("This card can't hold files bigger than 4 GB. Save this one in the phone, or choose a smaller version.", new Object[0], null, null, 28);
        }
        return v(str);
    }

    public static File f(String str, String str2) {
        File a10;
        s8.j.f("place", str);
        s8.j.f("path", str2);
        List q02 = a9.n.q0(str2, new char[]{'/'}, 2);
        String str3 = (String) q02.get(0);
        String str4 = (String) q02.get(1);
        if (s8.j.b(str3, "Modules")) {
            a10 = m(str);
        } else if (s8.j.b(str3, "Partial")) {
            a10 = n(str);
        } else {
            a10 = a(str);
        }
        return new File(a10, str4);
    }

    public static long g(String str) {
        File file;
        s8.j.f("place", str);
        if (str.equals("phone")) {
            return ym.b().getUsableSpace();
        }
        oi b10 = b(str);
        if (b10 != null && (file = b10.f2011b) != null) {
            return file.getUsableSpace();
        }
        return 0L;
    }

    public static List h() {
        return (List) f2238a.getValue();
    }

    public static String i() {
        return e9.F1("The SD card is not in the phone. Put it back, or choose the phone in Settings, Where to save.", new Object[0], null, null, 28);
    }

    public static boolean j(String str) {
        Object d10;
        try {
            ArrayList W = o8.j.W(new File("/proc/self/mounts"));
            boolean z3 = false;
            if (!W.isEmpty()) {
                int size = W.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        break;
                    }
                    Object obj = W.get(i10);
                    i10++;
                    List q02 = a9.n.q0((String) obj, new char[]{' '}, 6);
                    if (q02.size() > 2) {
                        if (a9.u.J((String) q02.get(1), "/" + str) && s8.j.b(q02.get(2), "vfat")) {
                            z3 = true;
                            break;
                        }
                    }
                }
            }
            d10 = Boolean.valueOf(z3);
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        Object obj2 = Boolean.FALSE;
        if (d10 instanceof c8.l) {
            d10 = obj2;
        }
        return ((Boolean) d10).booleanValue();
    }

    public static long k(String str) {
        s8.j.f("place", str);
        oi b10 = b(str);
        if (b10 != null) {
            return b10.f2013d;
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARN: Type inference failed for: r0v1, types: [c8.l] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List l() {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.ui.l():java.util.List");
    }

    public static File m(String str) {
        s8.j.f("place", str);
        if (str.equals("phone")) {
            return (File) ym.f2413b.getValue();
        }
        File file = new File(r(str), "Modules");
        if (o(str)) {
            file.mkdirs();
        }
        return file;
    }

    public static File n(String str) {
        s8.j.f("place", str);
        if (str.equals("phone")) {
            return (File) ym.f2415d.getValue();
        }
        File file = new File(r(str), "Partial");
        if (o(str)) {
            file.mkdirs();
        }
        return file;
    }

    public static boolean o(String str) {
        s8.j.f("place", str);
        if (!str.equals("phone") && b(str) == null) {
            return false;
        }
        return true;
    }

    public static void p(String str) {
        List h6 = h();
        ArrayList arrayList = new ArrayList(d8.p.T(h6, 10));
        Iterator it = h6.iterator();
        while (it.hasNext()) {
            arrayList.add(((oi) it.next()).f2010a);
        }
        Set K0 = d8.o.K0(arrayList);
        List l10 = l();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : l10) {
            if (!((oi) obj).f2010a.equals(str)) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.equals(h())) {
            f2238a.setValue(arrayList2);
            ArrayList arrayList3 = new ArrayList(d8.p.T(arrayList2, 10));
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                arrayList3.add(((oi) obj2).f2010a);
            }
            Set K02 = d8.o.K0(arrayList3);
            Set set = K02;
            for (String str2 : d8.h0.B(K0, set)) {
                k2.j1 j1Var = uf.f2235a;
                s8.j.f("id", str2);
                qf d10 = uf.d();
                if (d10 != null) {
                    String str3 = d10.f2063a;
                    if (d10.f2066d == null && (s8.j.b(str3, str2) || s8.j.b(str3, "phone"))) {
                        uk.f2252a.getClass();
                        String str4 = (String) uk.f2266p.u(uk.f2253b[13]);
                        d9.p1 p1Var = uf.f2236b;
                        if (p1Var != null) {
                            p1Var.e(null);
                        }
                        uf.h(null);
                        uk.p(str4);
                    }
                }
                b8 b8Var = b8.f1465a;
                for (o7 o7Var : b8.k()) {
                    String str5 = o7Var.f1987j;
                    of ofVar = o7Var.f1979a;
                    if (s8.j.b(str5, str2)) {
                        String str6 = ofVar.f1994a;
                        b8.y(str6);
                        b8.f1469f.remove(str6);
                        b8.f1467c.remove(str6);
                    }
                }
                b8.v();
                b8.r();
                nb nbVar = nb.f1948a;
                for (ab abVar : nb.d()) {
                    String str7 = abVar.e;
                    of ofVar2 = abVar.f1444a;
                    if (s8.j.b(str7, str2)) {
                        nb.c(ofVar2.f1994a);
                        if (ofVar2.f1995b == lf.T) {
                            k2.j1 j1Var2 = l8.f1892a;
                            l8.i();
                        }
                    }
                }
                Set set2 = (Set) nb.e.getValue();
                List d11 = nb.d();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : d11) {
                    if (s8.j.b(((ab) obj3).e, str2)) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList arrayList5 = new ArrayList(d8.p.T(arrayList4, 10));
                int size2 = arrayList4.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj4 = arrayList4.get(i11);
                    i11++;
                    arrayList5.add(((ab) obj4).f1444a.f1994a);
                }
                nb.e.setValue(d8.h0.B(set2, d8.o.K0(arrayList5)));
            }
            if (!K0.equals(K02)) {
                nb nbVar2 = nb.f1948a;
                nb.m();
                Set set3 = K0;
                for (String str8 : d8.h0.B(K02, set3)) {
                    b8 b8Var2 = b8.f1465a;
                    s8.j.f("id", str8);
                    List<o7> k10 = b8.k();
                    ArrayList arrayList6 = new ArrayList(d8.p.T(k10, 10));
                    for (o7 o7Var2 : k10) {
                        if (s8.j.b(o7Var2.f1987j, str8)) {
                            b8 b8Var3 = b8.f1465a;
                            o7Var2 = b8.z(o7Var2);
                        }
                        arrayList6.add(o7Var2);
                    }
                    b8.w(arrayList6);
                    b8.v();
                    b8.r();
                }
                LinkedHashSet C = d8.h0.C(d8.h0.B(K0, set), d8.h0.B(K02, set3));
                uk.f2252a.getClass();
                if (C.contains(uk.f())) {
                    fe feVar = fe.f1630a;
                    fe.w();
                }
                k2.j1 j1Var3 = uf.f2235a;
                uf.b();
            }
        }
    }

    public static List q() {
        Object d10;
        List list = f2240c;
        if (list == null) {
            c8.o oVar = ym.f2412a;
            try {
                r9.q qVar = h7.f1719c;
                String X = o8.j.X(new File(ym.b(), "leftovers.json"));
                qVar.getClass();
                d10 = qVar.a(X, new q9.d(ri.Companion.serializer(), 0));
            } catch (Throwable th) {
                d10 = za.b.d(th);
            }
            if (d10 instanceof c8.l) {
                d10 = null;
            }
            list = (List) d10;
            if (list == null) {
                list = d8.v.P;
            }
            f2240c = list;
        }
        return list;
    }

    public static File r(String str) {
        File file;
        oi b10 = b(str);
        if (b10 != null && (file = b10.f2011b) != null) {
            return file;
        }
        return new File(s.y.d("/storage/", str, "/Android/data/", h7.g().getPackageName(), "/files"));
    }

    public static void s(List list) {
        if (!list.equals(q())) {
            f2240c = list;
            c8.o oVar = ym.f2412a;
            ym.c("leftovers.json", h7.f1719c.b(new q9.d(ri.Companion.serializer(), 0), list));
        }
    }

    public static long t(String str) {
        s8.j.f("place", str);
        if (str.equals("phone")) {
            return 500000000L;
        }
        return 50000000L;
    }

    public static String u(String str) {
        s8.j.f("place", str);
        if (str.equals("phone")) {
            return e9.F1("Phone memory", new Object[0], null, null, 28);
        }
        if (h().size() > 1) {
            oi b10 = b(str);
            if (b10 != null) {
                return b10.f2012c;
            }
            return e9.F1("SD card", new Object[0], null, null, 28);
        }
        return e9.F1("SD card", new Object[0], null, null, 28);
    }

    public static String v(String str) {
        s8.j.f("place", str);
        if (str.equals("phone")) {
            return e9.F1("Couldn't save to the phone. Is there space left?", new Object[0], null, null, 28);
        }
        return e9.F1("Couldn't save to the SD card. Is it in the phone, and is there space left?", new Object[0], null, null, 28);
    }
}
