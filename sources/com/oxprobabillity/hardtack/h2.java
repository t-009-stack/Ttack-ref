package com.oxprobabillity.hardtack;

import android.app.NotificationManager;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.util.Base64;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public static final h2 f1698a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1699b;

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f1700c;

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f1701d;
    public static final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final k2.j1 f1702f;

    /* renamed from: g, reason: collision with root package name */
    public static final k2.j1 f1703g;

    /* renamed from: h, reason: collision with root package name */
    public static final k2.j1 f1704h;

    /* renamed from: i, reason: collision with root package name */
    public static final k2.j1 f1705i;

    /* renamed from: j, reason: collision with root package name */
    public static final k2.j1 f1706j;

    /* renamed from: k, reason: collision with root package name */
    public static final k2.j1 f1707k;

    /* renamed from: l, reason: collision with root package name */
    public static final k2.j1 f1708l;

    /* renamed from: m, reason: collision with root package name */
    public static a8.j0 f1709m;

    /* renamed from: n, reason: collision with root package name */
    public static z7.b0 f1710n;

    /* renamed from: o, reason: collision with root package name */
    public static z7.s f1711o;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f1712p;

    /* renamed from: q, reason: collision with root package name */
    public static boolean f1713q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f1714r;

    /* renamed from: s, reason: collision with root package name */
    public static final c8.o f1715s;

    /* renamed from: t, reason: collision with root package name */
    public static final d9.t f1716t;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.h2, java.lang.Object] */
    static {
        d8.w wVar = d8.w.P;
        f1699b = k2.s.x(wVar);
        f1700c = k2.s.x(wVar);
        f1701d = k2.s.x(wVar);
        e = k2.s.x(wVar);
        v1 v1Var = v1.P;
        f1702f = k2.s.x(v1Var);
        f1703g = k2.s.x(v1Var);
        f1704h = k2.s.x(null);
        f1705i = k2.s.x(BuildConfig.FLAVOR);
        f1706j = k2.s.x(null);
        f1707k = k2.s.x(null);
        f1708l = k2.s.x(null);
        f1715s = z.c.I(new b1.v1(16));
        k9.e eVar = d9.j0.f2961a;
        f1716t = k9.d.R.L(1);
    }

    public static final Long a(c2 c2Var) {
        z1 z1Var;
        List list = (List) i().get(c2Var.f1504a);
        if (list != null && (z1Var = (z1) d8.o.q0(list)) != null) {
            return Long.valueOf(z1Var.f2421f);
        }
        return null;
    }

    public static String b(a8.c cVar, boolean z3) {
        boolean z10;
        String str = cVar.f164f.f203a;
        if (s8.j.b(str, (String) f1705i.getValue())) {
            return null;
        }
        l(cVar);
        c2 c2Var = (c2) h().get(str);
        if (c2Var != null) {
            Map h6 = h();
            if (!c2Var.e && !z3) {
                z10 = false;
            } else {
                z10 = true;
            }
            t(d8.c0.L(h6, new c8.j(str, c2.a(c2Var, null, null, 0L, z10, false, 47))));
        }
        c2 c2Var2 = (c2) h().get(str);
        if (c2Var2 != null && c2Var2.f1508f) {
            c(str, false);
        }
        a8.j0 j0Var = f1709m;
        if (j0Var != null) {
            j0Var.f217f.b(new a8.u(2, j0Var, cVar));
        }
        s();
        return str;
    }

    public static void c(String str, boolean z3) {
        boolean z10;
        a8.j0 j0Var;
        byte[] K;
        List list;
        s8.j.f("id", str);
        c2 c2Var = (c2) h().get(str);
        if (c2Var != null) {
            z10 = z3;
            t(d8.c0.L(h(), new c8.j(str, c2.a(c2Var, null, null, 0L, false, z10, 95))));
        } else {
            z10 = z3;
        }
        if (z10 && (list = (List) i().get("room")) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!s8.j.b(((z1) obj).f2418b, str)) {
                    arrayList.add(obj);
                }
            }
            o("room", arrayList);
        }
        a8.g1 g1Var = null;
        if (str.length() == 32 && (K = u8.b.K(str)) != null) {
            g1Var = new a8.g1(u8.b.G(K));
        }
        if (g1Var != null && (j0Var = f1709m) != null) {
            j0Var.f217f.b(new a8.q(0, j0Var, g1Var, z10));
        }
        s();
    }

    public static void d(r8.a aVar) {
        d9.z.r(h7.f1718b, f1716t, null, new n1(aVar, null, 1), 2);
    }

    public static List e() {
        Collection values = h().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (((c2) obj).f1508f) {
                arrayList.add(obj);
            }
        }
        return d8.o.A0(arrayList, new w0(5));
    }

    public static String f() {
        uk.f2252a.getClass();
        return (String) uk.E.u(uk.f2253b[28]);
    }

    public static Map g() {
        return (Map) e.getValue();
    }

    public static Map h() {
        return (Map) f1699b.getValue();
    }

    public static Map i() {
        return (Map) f1700c.getValue();
    }

    public static void j() {
        Object d10;
        if (!f1714r) {
            f1714r = true;
            c8.o oVar = ym.f2412a;
            try {
                r9.q qVar = h7.f1719c;
                String X = o8.j.X(new File(ym.b(), "chat.json"));
                qVar.getClass();
                d10 = qVar.a(X, f2.Companion.serializer());
            } catch (Throwable th) {
                d10 = za.b.d(th);
            }
            if (d10 instanceof c8.l) {
                d10 = null;
            }
            f2 f2Var = (f2) d10;
            if (f2Var != null) {
                t(f2Var.f1615a);
                f1700c.setValue(f2Var.f1616b);
                f1701d.setValue(f2Var.f1617c);
            }
        }
    }

    public static void k(List list, y1 y1Var, String str) {
        List<String> H0;
        Set K0 = d8.o.K0(list);
        if (str != null) {
            H0 = z.c.J(str);
        } else {
            H0 = d8.o.H0(i().keySet());
        }
        for (String str2 : H0) {
            List<z1> list2 = (List) i().get(str2);
            if (list2 != null && !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z1 z1Var = (z1) it.next();
                        if (z1Var.b() && K0.contains(z1Var.f2417a) && z1Var.f2422g.compareTo(y1Var) < 0) {
                            ArrayList arrayList = new ArrayList(d8.p.T(list2, 10));
                            for (z1 z1Var2 : list2) {
                                if (z1Var2.b() && K0.contains(z1Var2.f2417a) && z1Var2.f2422g.compareTo(y1Var) < 0) {
                                    z1Var2 = z1.a(z1Var2, y1Var, 0L, 191);
                                }
                                arrayList.add(z1Var2);
                            }
                            o(str2, arrayList);
                        }
                    }
                }
            }
        }
    }

    public static void l(a8.c cVar) {
        long j7;
        c2 c2Var;
        a8.c b10;
        String str = cVar.f164f.f203a;
        if (!s8.j.b(str, (String) f1705i.getValue())) {
            c2 c2Var2 = (c2) h().get(str);
            if (c2Var2 != null && (b10 = c2Var2.b()) != null) {
                j7 = b10.f162c;
            } else {
                j7 = 0;
            }
            long j9 = cVar.f162c;
            if (j7 <= j9) {
                if (c2Var2 == null) {
                    c2Var = new c2(str, BuildConfig.FLAVOR, BuildConfig.FLAVOR, j9, false, false, false);
                } else {
                    c2Var = c2Var2;
                }
                String str2 = cVar.f163d;
                if (str2.length() == 0) {
                    str2 = e9.F1("No name", new Object[0], null, null, 28);
                }
                String encodeToString = Base64.encodeToString(cVar.e, 2);
                s8.j.e("encodeToString(...)", encodeToString);
                t(d8.c0.L(h(), new c8.j(str, c2.a(c2Var, str2, encodeToString, Math.max(c2Var.f1507d, Math.min(cVar.f162c, System.currentTimeMillis())), false, false, 113))));
                if (h().size() > 500) {
                    LinkedHashSet D = d8.h0.D(d8.h0.C(i().keySet(), g().keySet()), str);
                    Collection values = h().values();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : values) {
                        c2 c2Var3 = (c2) obj;
                        if (!c2Var3.f1509g && !c2Var3.e && !c2Var3.f1508f && !D.contains(c2Var3.f1504a)) {
                            arrayList.add(obj);
                        }
                    }
                    List C0 = d8.o.C0(d8.o.A0(arrayList, new w0(3)), 100);
                    ArrayList arrayList2 = new ArrayList(d8.p.T(C0, 10));
                    Iterator it = C0.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((c2) it.next()).f1504a);
                    }
                    Set K0 = d8.o.K0(arrayList2);
                    Map h6 = h();
                    s8.j.f("<this>", h6);
                    LinkedHashMap P = d8.c0.P(h6);
                    Set keySet = P.keySet();
                    s8.j.f("<this>", keySet);
                    keySet.removeAll(d8.t.X(K0));
                    t(d8.c0.J(P));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(boolean z3) {
        f1712p = z3;
        uk.f2252a.getClass();
        if (uk.c()) {
            int i10 = 7;
            int i11 = 1;
            char c10 = 1;
            if (z3) {
                q();
                a8.j0 j0Var = f1709m;
                if (j0Var != null) {
                    j0Var.f217f.b(new a8.s(j0Var, 4));
                }
                z7.b0 b0Var = f1710n;
                if (b0Var != null) {
                    b0Var.f10623b.b(new z7.v(b0Var, i11));
                }
                z7.s sVar = f1711o;
                if (sVar != null) {
                    sVar.f10675c.b(new z7.a(sVar, 1));
                }
                z7.s sVar2 = f1711o;
                int i12 = 0;
                Object[] objArr = 0;
                if (sVar2 != null) {
                    sVar2.f10675c.b(new a8.v((Object) sVar2, (boolean) (objArr == true ? 1 : 0), i10));
                }
                NearbyService nearbyService = NearbyService.P;
                e9.H1();
                String str = (String) f1708l.getValue();
                if (str != null) {
                    k2.j1 j1Var = f1701d;
                    j1Var.setValue(d8.c0.L((Map) j1Var.getValue(), new c8.j(str, Long.valueOf(System.currentTimeMillis()))));
                    s();
                }
                c8.o oVar = f1715s;
                StatusBarNotification[] activeNotifications = ((NotificationManager) oVar.getValue()).getActiveNotifications();
                s8.j.e("getActiveNotifications(...)", activeNotifications);
                ArrayList arrayList = new ArrayList();
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (s8.j.b(statusBarNotification.getTag(), "chat")) {
                        arrayList.add(statusBarNotification);
                    }
                }
                int size = arrayList.size();
                while (i12 < size) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    ((NotificationManager) oVar.getValue()).cancel("chat", ((StatusBarNotification) obj).getId());
                }
                return;
            }
            z7.s sVar3 = f1711o;
            if (sVar3 != null) {
                sVar3.f10675c.b(new a8.v((Object) sVar3, (boolean) (c10 == true ? 1 : 0), i10));
            }
            d(new a8.s(f1709m, 6));
            y();
        }
    }

    public static void n(a8.o0 o0Var, String str) {
        a8.j0 j0Var;
        byte[] K;
        if (s8.j.b(str, "room")) {
            a8.j0 j0Var2 = f1709m;
            if (j0Var2 != null) {
                j0Var2.f217f.b(new a8.u(4, j0Var2, o0Var));
                return;
            }
            return;
        }
        s8.j.f("s", str);
        a8.g1 g1Var = null;
        if (str.length() == 32 && (K = u8.b.K(str)) != null) {
            g1Var = new a8.g1(u8.b.G(K));
        }
        a8.g1 g1Var2 = g1Var;
        if (g1Var2 != null && (j0Var = f1709m) != null) {
            j0Var.f217f.b(new a8.r(j0Var, g1Var2, o0Var, new vc(19), 0));
        }
    }

    public static void o(String str, List list) {
        f1700c.setValue(d8.c0.L(i(), new c8.j(str, list)));
    }

    public static void p(a8.o0 o0Var, String str, String str2, String str3) {
        int i10;
        Collection collection = (List) i().get(str3);
        if (collection == null) {
            collection = d8.v.P;
        }
        if (!collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (s8.j.b(((z1) it.next()).f2417a, (UUID) o0Var.f242b)) {
                    return;
                }
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList w02 = d8.o.w0(collection, new z1((UUID) o0Var.f242b, str, str2, (String) o0Var.f244d, (a8.s0) o0Var.f243c, Math.min(o0Var.f241a, currentTimeMillis), y1.R, currentTimeMillis));
        if (s8.j.b(str3, "room")) {
            i10 = 500;
        } else {
            i10 = 1000;
        }
        o(str3, d8.o.D0(w02, i10));
        if (f1712p) {
            if (s8.j.b((String) f1708l.getValue(), str3)) {
                k2.j1 j1Var = f1701d;
                j1Var.setValue(d8.c0.L((Map) j1Var.getValue(), new c8.j(str3, Long.valueOf(currentTimeMillis))));
                ka.a(2);
                return;
            } else {
                if (!s8.j.b(str3, "room")) {
                    ka.a(1);
                    return;
                }
                return;
            }
        }
        if (!s8.j.b(str3, "room")) {
            String str4 = null;
            e9.e1(4, "chat", e9.F1("Messages", new Object[0], null, null, 28));
            if (Build.VERSION.SDK_INT >= 33 && h7.g().checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                return;
            }
            String str5 = (String) o0Var.f244d;
            if (str5.length() == 0) {
                str5 = e9.F1("Sent their position", new Object[0], null, null, 28);
            }
            int w10 = w(str3);
            NotificationManager notificationManager = (NotificationManager) f1715s.getValue();
            int hashCode = str3.hashCode();
            b5.b bVar = new b5.b(h7.g(), "chat");
            bVar.f821u.icon = 2131165285;
            bVar.e = b5.b.b(v(str3));
            bVar.f806f = b5.b.b(str5);
            b2.s sVar = new b2.s(3);
            sVar.R = b5.b.b(str5);
            bVar.d(sVar);
            if (w10 > 1) {
                str4 = e9.F1("{0} new messages", new Object[]{Integer.valueOf(w10)}, null, null, 28);
            }
            bVar.f811k = b5.b.b(str4);
            bVar.c(16);
            bVar.f815o = "msg";
            bVar.f817q = 0;
            bVar.f807g = e9.r1("chat:".concat(str3));
            notificationManager.notify("chat", hashCode, bVar.a());
        }
    }

    public static void q() {
        a8.g1 g1Var;
        byte[] K;
        j();
        uk.f2252a.getClass();
        if (uk.c() && f1709m == null) {
            f1704h.setValue(null);
            try {
                dp dpVar = dp.f1581a;
                a8.o i10 = a4.a.i();
                String f10 = f();
                Collection values = h().values();
                ArrayList arrayList = new ArrayList();
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    a8.c b10 = ((c2) it.next()).b();
                    if (b10 != null) {
                        arrayList.add(b10);
                    }
                }
                Collection values2 = h().values();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : values2) {
                    if (((c2) obj).f1508f) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i11 = 0;
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList2.get(i12);
                    i12++;
                    String str = ((c2) obj2).f1504a;
                    s8.j.f("s", str);
                    if (str.length() == 32 && (K = u8.b.K(str)) != null) {
                        g1Var = new a8.g1(u8.b.G(K));
                    } else {
                        g1Var = null;
                    }
                    if (g1Var != null) {
                        arrayList3.add(g1Var);
                    }
                }
                Set K0 = d8.o.K0(arrayList3);
                File file = new File(ym.b(), "mesh.bin");
                dp dpVar2 = dp.f1581a;
                a8.j0 j0Var = new a8.j0(i10, f10, arrayList, K0, file);
                j0Var.e = new u1(j0Var, i11);
                f1709m = j0Var;
                f1705i.setValue(i10.b().f203a);
                a8.j0 j0Var2 = f1709m;
                int i13 = 7;
                if (j0Var2 != null) {
                    d(new a8.s(j0Var2, i13));
                }
                z7.b0 b0Var = new z7.b0(h7.g(), j0Var);
                z7.s sVar = new z7.s(h7.g(), j0Var);
                int i14 = 1;
                b0Var.f10634n = new u1(j0Var, i14);
                sVar.f10685n = new u1(j0Var, 2);
                f1710n = b0Var;
                f1711o = sVar;
                sVar.f10675c.b(new a8.v(sVar, !f1712p, i13));
                sVar.f10675c.b(new z7.a(sVar, 1));
                b0Var.f10623b.b(new z7.v(b0Var, i14));
            } catch (Exception unused) {
                f1704h.setValue("Your chats could not be opened. Restart the phone and open Hardtack again.");
            }
        }
    }

    public static void r(long j7, String str) {
        List<z1> list = (List) i().get(str);
        if (list != null) {
            c2 c2Var = (c2) h().get(str);
            if (c2Var == null || !c2Var.f1508f) {
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    z1 z1Var = (z1) obj;
                    if (z1Var.b() && z1Var.f2422g != y1.R && currentTimeMillis - z1Var.f2423h > j7) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(d8.p.T(arrayList, 10));
                    int size = arrayList.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        arrayList2.add(((z1) obj2).f2417a);
                    }
                    Set K0 = d8.o.K0(arrayList2);
                    ArrayList arrayList3 = new ArrayList(d8.p.T(list, 10));
                    for (z1 z1Var2 : list) {
                        if (K0.contains(z1Var2.f2417a)) {
                            z1Var2 = z1.a(z1Var2, null, currentTimeMillis, 127);
                        }
                        arrayList3.add(z1Var2);
                    }
                    o(str, arrayList3);
                    int size2 = arrayList.size();
                    while (i10 < size2) {
                        Object obj3 = arrayList.get(i10);
                        i10++;
                        z1 z1Var3 = (z1) obj3;
                        n(new a8.o0(z1Var3.f2417a, z1Var3.f2421f, z1Var3.f2420d, z1Var3.e), str);
                    }
                }
            }
        }
    }

    public static void s() {
        if (f1713q) {
            return;
        }
        f1713q = true;
        d9.z.r(h7.f1718b, null, null, new g0(2, null, 1), 3);
    }

    public static void t(Map map) {
        f1699b.setValue(map);
    }

    public static void u(boolean z3) {
        z7.b0 b0Var = f1710n;
        int i10 = 0;
        if (b0Var != null) {
            b0Var.f10623b.b(new z7.v(b0Var, i10));
        }
        z7.s sVar = f1711o;
        if (sVar != null) {
            sVar.f10675c.b(new z7.a(sVar, 0));
        }
        a8.j0 j0Var = f1709m;
        if (j0Var != null) {
            a8.n0 n0Var = j0Var.f217f;
            a8.v vVar = new a8.v(z3, j0Var, i10);
            n0Var.getClass();
            n0Var.b(new a8.u(5, vVar, n0Var));
        }
        if (z3) {
            y();
        }
        f1710n = null;
        f1711o = null;
        f1709m = null;
        e.setValue(d8.w.P);
        v1 v1Var = v1.P;
        f1702f.setValue(v1Var);
        f1703g.setValue(v1Var);
        NearbyService nearbyService = NearbyService.P;
        e9.H1();
    }

    public static String v(String str) {
        s8.j.f("id", str);
        if (str.equals("room")) {
            return e9.F1("Everyone nearby", new Object[0], null, null, 28);
        }
        c2 c2Var = (c2) h().get(str);
        if (c2Var == null) {
            return e9.F1("Unknown", new Object[0], null, null, 28);
        }
        String str2 = c2Var.f1505b;
        String f10 = h7.f(str2);
        if (!f10.equals(h7.f(f()))) {
            Collection<c2> values = h().values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                for (c2 c2Var2 : values) {
                    if (s8.j.b(c2Var2.f1504a, str) || !h7.f(c2Var2.f1505b).equals(f10)) {
                    }
                }
            }
            return str2;
        }
        return e2.a.j(str2, " · ", a9.n.x0(4, str));
    }

    public static int w(String str) {
        List list;
        long j7;
        s8.j.f("id", str);
        int i10 = 0;
        if ((!s8.j.b((String) f1708l.getValue(), str) || !f1712p) && (list = (List) i().get(str)) != null) {
            Long l10 = (Long) ((Map) f1701d.getValue()).get(str);
            if (l10 != null) {
                j7 = l10.longValue();
            } else {
                j7 = 0;
            }
            a9.h hVar = new a9.h(list);
            ArrayList arrayList = new ArrayList();
            Iterator it = hVar.iterator();
            while (true) {
                ListIterator listIterator = (ListIterator) ((d8.d0) it).Q;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object previous = listIterator.previous();
                if (((z1) previous).f2423h <= j7) {
                    break;
                }
                arrayList.add(previous);
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    if (!((z1) obj).b() && (i10 = i10 + 1) < 0) {
                        z.c.O();
                        throw null;
                    }
                }
                return i10;
            }
        }
        return 0;
    }

    public static void x(String str, boolean z3) {
        s8.j.f("id", str);
        c2 c2Var = (c2) h().get(str);
        if (c2Var != null) {
            t(d8.c0.L(h(), new c8.j(str, c2.a(c2Var, null, null, 0L, z3, false, 111))));
        }
        s();
    }

    public static void y() {
        f1713q = false;
        uk.f2252a.getClass();
        if (!uk.c() && h().isEmpty()) {
            return;
        }
        d(new a0.a(12, new f2(h(), i(), (Map) f1701d.getValue())));
    }
}
