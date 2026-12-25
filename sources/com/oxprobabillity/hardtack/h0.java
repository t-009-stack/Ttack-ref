package com.oxprobabillity.hardtack;

import android.net.wifi.WifiManager;
import android.os.PowerManager;
import java.io.File;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f1687a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1688b = k2.s.x(null);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f1689c = k2.s.x(Boolean.FALSE);

    /* renamed from: d, reason: collision with root package name */
    public static final k2.g1 f1690d = new k2.g1(0);
    public static final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final k2.j1 f1691f;

    /* renamed from: g, reason: collision with root package name */
    public static final k2.j1 f1692g;

    /* renamed from: h, reason: collision with root package name */
    public static final k2.j1 f1693h;

    /* renamed from: i, reason: collision with root package name */
    public static v0 f1694i;

    /* renamed from: j, reason: collision with root package name */
    public static int f1695j;

    /* renamed from: k, reason: collision with root package name */
    public static final c8.o f1696k;

    /* renamed from: l, reason: collision with root package name */
    public static final c8.o f1697l;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.h0, java.lang.Object] */
    static {
        Object d10;
        c8.o oVar = ym.f2412a;
        try {
            r9.q qVar = h7.f1719c;
            String X = o8.j.X(new File(ym.b(), "board.json"));
            qVar.getClass();
            d10 = qVar.a(X, new q9.d(q0.Companion.serializer(), 0));
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (d10 instanceof c8.l) {
            d10 = null;
        }
        Object obj = (List) d10;
        if (obj == null) {
            obj = d8.v.P;
        }
        e = k2.s.x(obj);
        f1691f = k2.s.x(null);
        f1692g = k2.s.x(Boolean.FALSE);
        f1693h = k2.s.x(Boolean.TRUE);
        f1695j = 8080;
        f1696k = z.c.I(new b1.v1(12));
        f1697l = z.c.I(new b1.v1(13));
    }

    public static boolean a() {
        return ((Boolean) f1689c.getValue()).booleanValue();
    }

    public static final String b(ArrayList arrayList, String... strArr) {
        String str;
        Object obj;
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            str = null;
            if (i10 >= length) {
                break;
            }
            String str2 = strArr[i10];
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    obj = arrayList.get(i11);
                    i11++;
                    Object obj2 = ((c8.j) obj).P;
                    s8.j.e("<get-first>(...)", obj2);
                    if (a9.u.R((String) obj2, str2, false)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            c8.j jVar = (c8.j) obj;
            if (jVar != null) {
                str = (String) jVar.Q;
            }
            if (str != null) {
                break;
            }
            i10++;
        }
        return str;
    }

    public static void c() {
        Object d10;
        String str;
        Object d11;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            s8.j.e("getNetworkInterfaces(...)", networkInterfaces);
            d10 = Collections.list(networkInterfaces);
            s8.j.e("list(...)", d10);
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (d10 instanceof c8.l) {
            d10 = d8.v.P;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) d10).iterator();
        while (true) {
            boolean z3 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            NetworkInterface networkInterface = (NetworkInterface) next;
            try {
                if (networkInterface.isUp() && !networkInterface.isLoopback() && !networkInterface.isPointToPoint()) {
                    z3 = true;
                }
                d11 = Boolean.valueOf(z3);
            } catch (Throwable th2) {
                d11 = za.b.d(th2);
            }
            Object obj = Boolean.FALSE;
            if (d11 instanceof c8.l) {
                d11 = obj;
            }
            if (((Boolean) d11).booleanValue()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            NetworkInterface networkInterface2 = (NetworkInterface) obj2;
            Enumeration<InetAddress> inetAddresses = networkInterface2.getInetAddresses();
            s8.j.e("getInetAddresses(...)", inetAddresses);
            ArrayList list = Collections.list(inetAddresses);
            s8.j.e("list(...)", list);
            ArrayList arrayList3 = new ArrayList();
            int size2 = list.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj3 = list.get(i11);
                i11++;
                if (obj3 instanceof Inet4Address) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(d8.p.T(arrayList3, 10));
            int size3 = arrayList3.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj4 = arrayList3.get(i12);
                i12++;
                String name = networkInterface2.getName();
                String hostAddress = ((Inet4Address) obj4).getHostAddress();
                s8.j.c(hostAddress);
                arrayList4.add(new c8.j(name, hostAddress));
            }
            d8.t.W(arrayList4, arrayList2);
        }
        String b10 = b(arrayList2, "ap", "swlan", "softap", "wlan1", "wlan2", "p2p");
        if (b10 == null) {
            b10 = b(arrayList2, "wlan", "eth", "rndis", "bt-pan");
        }
        if (b10 != null) {
            str = "http://" + b10 + ":" + f1695j;
        } else {
            str = null;
        }
        f1688b.setValue(str);
    }

    public static void d() {
        e();
        f1691f.setValue(null);
        f1692g.setValue(Boolean.TRUE);
        d9.z.r(h7.f1718b, null, null, new g0(2, null, 0), 3);
    }

    public static void e() {
        Boolean bool = Boolean.FALSE;
        f1692g.setValue(bool);
        v0 v0Var = f1694i;
        if (v0Var != null) {
            v0Var.j();
        }
        f1694i = null;
        if (a()) {
            f1689c.setValue(bool);
            c8.o oVar = f1696k;
            if (((PowerManager.WakeLock) oVar.getValue()).isHeld()) {
                ((PowerManager.WakeLock) oVar.getValue()).release();
            }
            c8.o oVar2 = f1697l;
            if (((WifiManager.WifiLock) oVar2.getValue()).isHeld()) {
                ((WifiManager.WifiLock) oVar2.getValue()).release();
            }
            NearbyService nearbyService = NearbyService.P;
            e9.H1();
        }
        f1690d.i(0);
        f1688b.setValue(null);
    }
}
