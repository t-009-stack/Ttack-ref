package com.oxprobabillity.hardtack;

import android.net.nsd.NsdManager;
import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 {

    /* renamed from: n, reason: collision with root package name */
    public static final Object f2286n = d8.c0.I(new c8.j(200, "OK"), new c8.j(206, "Partial Content"), new c8.j(303, "See Other"), new c8.j(400, "Bad Request"), new c8.j(403, "Forbidden"), new c8.j(404, "Not Found"), new c8.j(405, "Method Not Allowed"), new c8.j(413, "Too Large"), new c8.j(416, "Range Not Satisfiable"));

    /* renamed from: a, reason: collision with root package name */
    public final s0 f2287a;

    /* renamed from: b, reason: collision with root package name */
    public d0 f2288b;

    /* renamed from: c, reason: collision with root package name */
    public d0 f2289c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadPoolExecutor f2290d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f2291f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f2292g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f2293h;

    /* renamed from: i, reason: collision with root package name */
    public List f2294i;

    /* renamed from: j, reason: collision with root package name */
    public ServerSocket f2295j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f2296k;

    /* renamed from: l, reason: collision with root package name */
    public final NsdManager f2297l;

    /* renamed from: m, reason: collision with root package name */
    public final t0 f2298m;

    /* JADX WARN: Type inference failed for: r10v9, types: [com.oxprobabillity.hardtack.t0, java.lang.Object] */
    public v0(s0 s0Var, List list) {
        s8.j.f("shelf", s0Var);
        s8.j.f("notes", list);
        this.f2287a = s0Var;
        this.f2290d = new ThreadPoolExecutor(0, 60, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new k0(0));
        this.e = new Object();
        this.f2291f = new HashSet();
        this.f2292g = new HashSet();
        this.f2293h = new HashMap();
        this.f2294i = list;
        this.f2297l = (NsdManager) h7.g().getSystemService(NsdManager.class);
        this.f2298m = new Object();
    }

    public static final void a(v0 v0Var, Socket socket) {
        synchronized (v0Var.e) {
            v0Var.f2291f.remove(socket);
        }
        try {
            socket.close();
        } catch (Throwable th) {
            za.b.d(th);
        }
    }

    public static String b(String str) {
        String c10 = c(e9.F1("Search everything", new Object[0], null, null, 28));
        String c11 = c(str);
        return a1.a.p(s.y.e("<form action=/search><input name=q placeholder=\"", c10, "\" value=\"", c11, "\"><button>"), c(e9.F1("Search", new Object[0], null, null, 28)), "</button></form>");
    }

    public static String c(String str) {
        return a9.u.P(a9.u.P(a9.u.P(a9.u.P(a9.u.P(str, "&", "&amp;"), "<", "&lt;"), ">", "&gt;"), "\"", "&quot;"), "'", "&#39;");
    }

    public static r0 d(v0 v0Var, String str, String str2, int i10) {
        int i11;
        String str3;
        String str4;
        Integer num = 15;
        if ((i10 & 4) != 0) {
            i11 = 200;
        } else {
            i11 = 404;
        }
        int i12 = i11;
        if ((i10 & 8) != 0) {
            num = null;
        }
        if (num == null || (str3 = e2.a.h(num.intValue() * 1000, "<script>setInterval(function(){if(!document.querySelector('textarea').value)location.reload()},", ")</script>")) == null) {
            str3 = BuildConfig.FLAVOR;
        }
        List list = jb.f1817a;
        String str5 = jb.f().f1657a;
        if (jb.f().f1660d) {
            str4 = "rtl";
        } else {
            str4 = "ltr";
        }
        String c10 = c(str);
        StringBuilder e = s.y.e("<!doctype html><html lang=", str5, " dir=", str4, "><meta charset=utf-8><meta name=viewport content=\"width=device-width,initial-scale=1\"><title>");
        a1.a.x(e, c10, "</title><style>:root{color-scheme:dark light}body{font:17px/1.5 -apple-system,system-ui,Roboto,sans-serif;background:#0C0D0B;color:#F3EEDF;max-width:42rem;margin:0 auto;padding:24px 20px 60px}\nh1{font-size:2rem;line-height:1.1;margin:.4em 0}h2{font-size:1.3rem;margin:1.6em 0 .4em}h3{font-size:1rem;color:#A6A595;margin:1.2em 0 .2em}a{color:#E9C988}.d,small{color:#A6A595}small{display:block}\nul{list-style:none;padding:0}li{padding:9px 0;border-bottom:1px solid #34382E}.s{padding-inline-start:1.4em;list-style:decimal}ul.s{list-style:disc}.n small{display:inline}.w{background:#3a160c;padding:14px;border-radius:12px}\nform{display:flex;gap:8px;margin:18px 0}.v{flex-direction:column}input,textarea{flex:1;font:inherit;padding:12px 14px;border-radius:12px;border:1px solid #34382E;background:#181A16;color:inherit;min-width:0}\nbutton,.b{font:inherit;font-weight:600;padding:12px 18px;border:0;border-radius:12px;background:#E9C988;color:#1B150A;text-decoration:none;display:inline-block}table{border-collapse:collapse;width:100%}td,th{border-bottom:1px solid #34382E;padding:8px;text-align:start;vertical-align:top}\n@media(prefers-color-scheme:light){body{background:#F1F1EC;color:#14150F}a{color:#7C5208}input,textarea{background:#fff;border-color:#D0D0C5}.w{background:#fbded5}li,td,th{border-color:#D0D0C5}}</style>", str2, str3);
        e.append("</html>");
        byte[] bytes = e.toString().getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        return new r0(i12, d8.c0.I(new c8.j("Content-Type", "text/html; charset=utf-8"), new c8.j("Content-Security-Policy", "default-src 'none'; style-src 'unsafe-inline'; script-src 'unsafe-inline'; form-action 'self'"), new c8.j("Cache-Control", "no-store")), bytes.length, new i0(bytes, 0));
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map, java.lang.Object] */
    public static void g(OutputStream outputStream, r0 r0Var, boolean z3, boolean z10) {
        String str;
        Map map = r0Var.f2088b;
        long j7 = r0Var.f2089c;
        c8.j jVar = new c8.j("Content-Length", String.valueOf(j7));
        if (z3) {
            str = "keep-alive";
        } else {
            str = "close";
        }
        LinkedHashMap K = d8.c0.K(map, d8.c0.I(jVar, new c8.j("Connection", str), new c8.j("X-Content-Type-Options", "nosniff")));
        int i10 = r0Var.f2087a;
        String str2 = (String) f2286n.get(Integer.valueOf(i10));
        if (str2 == null) {
            str2 = "OK";
        }
        String n02 = d8.o.n0(K.entrySet(), BuildConfig.FLAVOR, null, null, new b9.f(14), 30);
        StringBuilder sb2 = new StringBuilder("HTTP/1.1 ");
        sb2.append(i10);
        sb2.append(" ");
        sb2.append(str2);
        sb2.append("\r\n");
        byte[] bytes = a1.a.p(sb2, n02, "\r\n").getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        outputStream.write(bytes);
        if (!z10 && j7 > 0) {
            Closeable closeable = (Closeable) r0Var.f2090d.a();
            try {
                InputStream inputStream = (InputStream) closeable;
                byte[] bArr = new byte[65536];
                while (j7 > 0) {
                    int read = inputStream.read(bArr, 0, (int) Math.min(j7, 65536));
                    if (read > 0) {
                        outputStream.write(bArr, 0, read);
                        j7 -= read;
                    } else {
                        throw new IOException("short");
                    }
                }
                f2.d.j(closeable, null);
            } finally {
            }
        }
        outputStream.flush();
    }

    public static final ServerSocket i(int i10) {
        ServerSocket serverSocket = new ServerSocket();
        serverSocket.setReuseAddress(true);
        try {
            serverSocket.bind(new InetSocketAddress(i10), 50);
            return serverSocket;
        } catch (Exception e) {
            serverSocket.close();
            throw e;
        }
    }

    public final String e(List list) {
        return e2.a.t("<ul>", d8.o.n0(list, BuildConfig.FLAVOR, null, null, new b9.f(this, 12), 30), "</ul>");
    }

    public final void f(q0 q0Var) {
        Integer valueOf;
        List list;
        synchronized (this.e) {
            this.f2294i = d8.o.D0(d8.o.w0(this.f2294i, q0Var), 300);
            valueOf = Integer.valueOf(this.f2292g.size());
            list = this.f2294i;
        }
        int intValue = valueOf.intValue();
        d0 d0Var = this.f2288b;
        if (d0Var != null) {
            d0Var.e(Integer.valueOf(intValue), list);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:154:0x032f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0c40  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0c52 A[LOOP:0: B:2:0x0020->B:103:0x0c52, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0c69 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0c42  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0ac8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0c69 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v81, types: [java.lang.Object, s8.t] */
    /* JADX WARN: Type inference failed for: r0v87, types: [c8.l] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r9v80, types: [java.lang.Object, cc.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.net.Socket r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 3200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.v0.h(java.net.Socket, java.lang.String):void");
    }

    public final void j() {
        List H0;
        synchronized (this.e) {
            this.f2296k = true;
            try {
                ServerSocket serverSocket = this.f2295j;
                if (serverSocket != null) {
                    serverSocket.close();
                }
            } catch (Throwable th) {
                za.b.d(th);
            }
            this.f2295j = null;
            H0 = d8.o.H0(this.f2291f);
            this.f2291f.clear();
        }
        try {
            this.f2297l.unregisterService(this.f2298m);
        } catch (Throwable th2) {
            za.b.d(th2);
        }
        new Thread(new a3.a(6, H0, this)).start();
        this.f2290d.shutdown();
    }
}
