package z7;

import a8.c1;
import a8.e1;
import a8.j0;
import a8.n0;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import com.oxprobabillity.hardtack.c7;
import com.oxprobabillity.hardtack.u1;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f10622a;

    /* renamed from: b, reason: collision with root package name */
    public final n0 f10623b;

    /* renamed from: c, reason: collision with root package name */
    public final NsdManager f10624c;

    /* renamed from: d, reason: collision with root package name */
    public final ConnectivityManager f10625d;
    public final WifiManager.MulticastLock e;

    /* renamed from: f, reason: collision with root package name */
    public ServerSocket f10626f;

    /* renamed from: g, reason: collision with root package name */
    public z f10627g;

    /* renamed from: h, reason: collision with root package name */
    public y f10628h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f10629i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f10630j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10631k;

    /* renamed from: l, reason: collision with root package name */
    public int f10632l;

    /* renamed from: m, reason: collision with root package name */
    public Object f10633m;

    /* renamed from: n, reason: collision with root package name */
    public volatile u1 f10634n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedHashSet f10635o;

    /* renamed from: p, reason: collision with root package name */
    public c8.j f10636p;

    public b0(Application application, j0 j0Var) {
        WifiManager.MulticastLock multicastLock;
        this.f10622a = j0Var;
        Context applicationContext = application.getApplicationContext();
        this.f10623b = j0Var.f217f;
        this.f10624c = (NsdManager) applicationContext.getSystemService(NsdManager.class);
        this.f10625d = (ConnectivityManager) applicationContext.getSystemService(ConnectivityManager.class);
        WifiManager wifiManager = (WifiManager) applicationContext.getSystemService(WifiManager.class);
        if (wifiManager != null && (multicastLock = wifiManager.createMulticastLock("hardtack-chat")) != null) {
            multicastLock.setReferenceCounted(false);
        } else {
            multicastLock = null;
        }
        this.e = multicastLock;
        this.f10629i = new HashMap();
        this.f10630j = new HashMap();
        this.f10633m = d8.x.P;
        this.f10635o = new LinkedHashSet();
    }

    public static List b() {
        Iterable iterable;
        d8.v vVar = d8.v.P;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                iterable = Collections.list(networkInterfaces);
                s8.j.e("list(...)", iterable);
            } else {
                iterable = null;
            }
            if (iterable == null) {
                iterable = vVar;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (((NetworkInterface) obj).isUp()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return vVar;
        }
    }

    public static HashSet e() {
        List b10 = b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : b10) {
            NetworkInterface networkInterface = (NetworkInterface) obj;
            try {
                if (networkInterface.supportsMulticast() && !networkInterface.isLoopback() && !networkInterface.isPointToPoint()) {
                    arrayList.add(obj);
                }
            } catch (IOException unused) {
            }
        }
        HashSet hashSet = new HashSet();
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
            ArrayList arrayList2 = new ArrayList();
            int size2 = list.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj3 = list.get(i11);
                i11++;
                if (obj3 instanceof Inet4Address) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList(d8.p.T(arrayList2, 10));
            int size3 = arrayList2.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj4 = arrayList2.get(i12);
                i12++;
                arrayList3.add(networkInterface2.getName() + " " + ((Inet4Address) obj4).getHostAddress());
            }
            d8.t.W(arrayList3, hashSet);
        }
        return hashSet;
    }

    public static void j(Socket socket) {
        try {
            socket.setKeepAlive(true);
            ParcelFileDescriptor fromSocket = ParcelFileDescriptor.fromSocket(socket);
            try {
                for (c8.j jVar : z.c.K(new c8.j(4, 15), new c8.j(5, 5), new c8.j(6, 3), new c8.j(18, 30000))) {
                    Os.setsockoptInt(fromSocket.getFileDescriptor(), OsConstants.IPPROTO_TCP, ((Number) jVar.P).intValue(), ((Number) jVar.Q).intValue());
                }
                f2.d.j(fromSocket, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    f2.d.j(fromSocket, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void a(r8.a aVar) {
        this.f10623b.a(3000L, new c7(this, this.f10632l, aVar));
    }

    public final void c() {
        u1 u1Var;
        this.f10633m = e();
        y yVar = new y(this);
        this.f10628h = yVar;
        try {
            this.f10624c.discoverServices("_hardtack._tcp", 1, yVar);
        } catch (RuntimeException e) {
            this.f10628h = null;
            if ((e instanceof SecurityException) && (u1Var = this.f10634n) != null) {
                u1Var.g(Boolean.FALSE);
            }
            a(new v(this, 2));
        }
    }

    public final void d() {
        HashMap hashMap;
        boolean z3;
        a8.b bVar;
        long j7;
        b0 b0Var = this;
        if (!b0Var.f10631k) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        j0 j0Var = b0Var.f10622a;
        a8.b bVar2 = j0Var.f218g;
        HashMap hashMap2 = b0Var.f10629i;
        Set keySet = hashMap2.keySet();
        s8.j.e("<get-keys>(...)", keySet);
        Set K0 = d8.o.K0(keySet);
        s8.j.f("me", bVar2);
        Set set = K0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((a8.b) obj).compareTo(bVar2) > 0) {
                arrayList.add(obj);
            }
        }
        List z02 = d8.o.z0(arrayList);
        int i10 = 9;
        if (K0.size() > 9) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : set) {
                if (((a8.b) obj2).compareTo(bVar2) < 0) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList v0 = d8.o.v0(z02, d8.o.z0(arrayList2));
            int i11 = 0;
            z02 = z8.j.M(z8.j.J(z8.j.L(new o8.h(3, z8.j.I(1, new a8.g(i11)), new a8.h(i11, v0)), 9), new a8.h(1, v0)));
        }
        Set K02 = d8.o.K0(z02);
        Iterator it = hashMap2.keySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = b0Var.f10630j;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            s8.j.e("next(...)", next);
            a8.b bVar3 = (a8.b) next;
            if (!j0Var.j(bVar3, a8.p.P)) {
                Object obj3 = hashMap.get(bVar3);
                if (obj3 == null) {
                    if (K02.contains(bVar3)) {
                        j7 = elapsedRealtime;
                    } else {
                        j7 = 6000 + elapsedRealtime;
                    }
                    obj3 = new w(j7, 0);
                    hashMap.put(bVar3, obj3);
                }
                w wVar = (w) obj3;
                if (elapsedRealtime >= wVar.f10695b) {
                    if (K02.contains(bVar3) || hashMap2.size() <= i10) {
                        LinkedHashSet linkedHashSet = b0Var.f10635o;
                        if (!linkedHashSet.contains(bVar3)) {
                            c8.j jVar = b0Var.f10636p;
                            if (jVar != null) {
                                bVar = (a8.b) jVar.P;
                            } else {
                                bVar = null;
                            }
                            if (!bVar3.equals(bVar)) {
                                int i12 = wVar.f10694a;
                                long j9 = elapsedRealtime;
                                hashMap.put(bVar3, new w(j9 + ((long) Math.min(60000.0d, Math.pow(1.5d, i12) * 9000)), i12 + 1));
                                linkedHashSet.add(bVar3);
                                i10 = 9;
                                b0Var = this;
                                elapsedRealtime = j9;
                            }
                        }
                    }
                }
            }
            b0Var = this;
        }
        Set keySet2 = hashMap.keySet();
        s8.j.e("<get-keys>(...)", keySet2);
        Iterator it2 = keySet2.iterator();
        while (it2.hasNext()) {
            a8.b bVar4 = (a8.b) it2.next();
            s8.j.f("it", bVar4);
            if (hashMap2.containsKey(bVar4) && !j0Var.j(bVar4, a8.p.P)) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                it2.remove();
            }
        }
        i();
    }

    public final void f() {
        try {
            ServerSocket serverSocket = new ServerSocket(0);
            this.f10626f = serverSocket;
            f2.e.Q("mesh-accept", new d(6, serverSocket, this), 21);
            h(serverSocket.getLocalPort());
        } catch (IOException unused) {
            a(new c1(0, this, b0.class, "listen", "listen()V", 0, 0, 15));
        }
    }

    public final ArrayList g(int... iArr) {
        ConnectivityManager connectivityManager = this.f10625d;
        Network[] allNetworks = connectivityManager.getAllNetworks();
        s8.j.e("getAllNetworks(...)", allNetworks);
        ArrayList arrayList = new ArrayList();
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null) {
                int length = iArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (networkCapabilities.hasTransport(iArr[i10])) {
                        if (!networkCapabilities.hasTransport(4)) {
                            arrayList.add(network);
                        }
                    } else {
                        i10++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final void h(int i10) {
        String G = u8.b.G(this.f10622a.f218g.P);
        u uVar = new u(this, i10, 2);
        z zVar = new z(this, G, uVar);
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        nsdServiceInfo.setServiceName(G);
        nsdServiceInfo.setServiceType("_hardtack._tcp");
        nsdServiceInfo.setPort(i10);
        this.f10627g = zVar;
        try {
            this.f10624c.registerService(nsdServiceInfo, 1, zVar);
        } catch (Exception unused) {
            this.f10627g = null;
            uVar.a();
        }
    }

    public final void i() {
        n0 n0Var = this.f10623b;
        if (this.f10636p == null) {
            LinkedHashSet linkedHashSet = this.f10635o;
            a8.b bVar = (a8.b) d8.o.i0(linkedHashSet);
            if (bVar == null) {
                return;
            }
            linkedHashSet.remove(bVar);
            NsdServiceInfo nsdServiceInfo = (NsdServiceInfo) this.f10629i.get(bVar);
            if (nsdServiceInfo == null) {
                i();
                return;
            }
            a0 a0Var = new a0(this);
            this.f10636p = new c8.j(bVar, a0Var);
            try {
                this.f10624c.resolveService(nsdServiceInfo, a0Var);
            } catch (Exception unused) {
                n0Var.b(new e1(this, (Object) null, a0Var, 24));
            }
            n0Var.a(10000L, new d(5, this, a0Var));
        }
    }

    public final void k() {
        y yVar = this.f10628h;
        if (yVar != null) {
            try {
                this.f10624c.stopServiceDiscovery(yVar);
            } catch (Exception unused) {
            }
        }
        this.f10628h = null;
        this.f10629i.clear();
        this.f10630j.clear();
        this.f10635o.clear();
    }
}
