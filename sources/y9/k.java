package y9;

import a8.o0;
import ba.b0;
import ba.p;
import ba.x;
import ca.m;
import com.oxprobabillity.hardtack.i1;
import ha.n;
import ha.o;
import ha.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import s.b1;
import s.r0;
import s.y;
import u9.q;
import u9.r;
import u9.s;
import u9.t;
import u9.v;
import y3.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends ba.h {

    /* renamed from: b, reason: collision with root package name */
    public final v f10340b;

    /* renamed from: c, reason: collision with root package name */
    public Socket f10341c;

    /* renamed from: d, reason: collision with root package name */
    public Socket f10342d;
    public u9.j e;

    /* renamed from: f, reason: collision with root package name */
    public r f10343f;

    /* renamed from: g, reason: collision with root package name */
    public p f10344g;

    /* renamed from: h, reason: collision with root package name */
    public o f10345h;

    /* renamed from: i, reason: collision with root package name */
    public n f10346i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10347j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10348k;

    /* renamed from: l, reason: collision with root package name */
    public int f10349l;

    /* renamed from: m, reason: collision with root package name */
    public int f10350m;

    /* renamed from: n, reason: collision with root package name */
    public int f10351n;

    /* renamed from: o, reason: collision with root package name */
    public int f10352o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f10353p;

    /* renamed from: q, reason: collision with root package name */
    public long f10354q;

    public k(o0 o0Var, v vVar) {
        s8.j.f("connectionPool", o0Var);
        s8.j.f("route", vVar);
        this.f10340b = vVar;
        this.f10352o = 1;
        this.f10353p = new ArrayList();
        this.f10354q = Long.MAX_VALUE;
    }

    public static void d(q qVar, v vVar, IOException iOException) {
        s8.j.f("failedRoute", vVar);
        s8.j.f("failure", iOException);
        if (vVar.f8959b.type() != Proxy.Type.DIRECT) {
            u9.a aVar = vVar.f8958a;
            aVar.f8826g.connectFailed(aVar.f8827h.g(), vVar.f8959b.address(), iOException);
        }
        r0 r0Var = qVar.f8943n0;
        synchronized (r0Var) {
            ((LinkedHashSet) r0Var.Q).add(vVar);
        }
    }

    @Override // ba.h
    public final synchronized void a(p pVar, b0 b0Var) {
        int i10;
        s8.j.f("settings", b0Var);
        if ((b0Var.f1078a & 16) != 0) {
            i10 = b0Var.f1079b[4];
        } else {
            i10 = Integer.MAX_VALUE;
        }
        this.f10352o = i10;
    }

    @Override // ba.h
    public final void b(x xVar) {
        xVar.c(8, null);
    }

    public final void c(int i10, int i11, int i12, boolean z3, i iVar) {
        boolean z10;
        v vVar;
        if (this.f10343f == null) {
            List list = this.f10340b.f8958a.f8829j;
            b bVar = new b(list);
            u9.a aVar = this.f10340b.f8958a;
            if (aVar.f8823c == null) {
                if (list.contains(u9.h.f8868f)) {
                    String str = this.f10340b.f8958a.f8827h.f8900d;
                    m mVar = m.f1387a;
                    if (!m.f1387a.h(str)) {
                        throw new l(new UnknownServiceException(e2.a.t("CLEARTEXT communication to ", str, " not permitted by network security policy")));
                    }
                } else {
                    throw new l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
            } else if (aVar.f8828i.contains(r.U)) {
                throw new l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
            l lVar = null;
            do {
                try {
                    v vVar2 = this.f10340b;
                    if (vVar2.f8958a.f8823c != null && vVar2.f8959b.type() == Proxy.Type.HTTP) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        f(i10, i11, i12, iVar);
                        if (this.f10341c == null) {
                            vVar = this.f10340b;
                            if (vVar.f8958a.f8823c == null && vVar.f8959b.type() == Proxy.Type.HTTP && this.f10341c == null) {
                                throw new l(new ProtocolException("Too many tunnel connections attempted: 21"));
                            }
                            this.f10354q = System.nanoTime();
                            return;
                        }
                    } else {
                        e(i10, i11, iVar);
                    }
                    g(bVar, iVar);
                    s8.j.f("inetSocketAddress", this.f10340b.f8960c);
                    vVar = this.f10340b;
                    if (vVar.f8958a.f8823c == null) {
                    }
                    this.f10354q = System.nanoTime();
                    return;
                } catch (IOException e) {
                    Socket socket = this.f10342d;
                    if (socket != null) {
                        v9.b.e(socket);
                    }
                    Socket socket2 = this.f10341c;
                    if (socket2 != null) {
                        v9.b.e(socket2);
                    }
                    this.f10342d = null;
                    this.f10341c = null;
                    this.f10345h = null;
                    this.f10346i = null;
                    this.e = null;
                    this.f10343f = null;
                    this.f10344g = null;
                    this.f10352o = 1;
                    s8.j.f("inetSocketAddress", this.f10340b.f8960c);
                    if (lVar == null) {
                        lVar = new l(e);
                    } else {
                        u8.b.a(lVar.P, e);
                        lVar.Q = e;
                    }
                    if (z3) {
                        bVar.f10324d = true;
                        if (bVar.f10323c) {
                            if (!(e instanceof ProtocolException)) {
                                if (!(e instanceof InterruptedIOException)) {
                                    if (!(e instanceof SSLHandshakeException) || !(e.getCause() instanceof CertificateException)) {
                                        if (e instanceof SSLPeerUnverifiedException) {
                                            throw lVar;
                                        }
                                    } else {
                                        throw lVar;
                                    }
                                } else {
                                    throw lVar;
                                }
                            } else {
                                throw lVar;
                            }
                        } else {
                            throw lVar;
                        }
                    } else {
                        throw lVar;
                    }
                }
            } while (e instanceof SSLException);
            throw lVar;
        }
        throw new IllegalStateException("already connected");
    }

    public final void e(int i10, int i11, i iVar) {
        int i12;
        Socket createSocket;
        v vVar = this.f10340b;
        Proxy proxy = vVar.f8959b;
        u9.a aVar = vVar.f8958a;
        Proxy.Type type = proxy.type();
        if (type == null) {
            i12 = -1;
        } else {
            i12 = j.f10339a[type.ordinal()];
        }
        if (i12 != 1 && i12 != 2) {
            createSocket = new Socket(proxy);
        } else {
            createSocket = aVar.f8822b.createSocket();
            s8.j.c(createSocket);
        }
        this.f10341c = createSocket;
        s8.j.f("inetSocketAddress", this.f10340b.f8960c);
        createSocket.setSoTimeout(i11);
        try {
            m mVar = m.f1387a;
            m.f1387a.e(createSocket, this.f10340b.f8960c, i10);
            try {
                this.f10345h = new o(f2.a.L(createSocket));
                this.f10346i = new n(f2.a.K(createSocket));
            } catch (NullPointerException e) {
                if (!s8.j.b(e.getMessage(), "throw with null exception")) {
                } else {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e10) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f10340b.f8960c);
            connectException.initCause(e10);
            throw connectException;
        }
    }

    public final void f(int i10, int i11, int i12, i iVar) {
        cc.a aVar = new cc.a(10);
        v vVar = this.f10340b;
        u9.m mVar = vVar.f8958a.f8827h;
        s8.j.f("url", mVar);
        aVar.f1400a = mVar;
        aVar.y("CONNECT", null);
        u9.a aVar2 = vVar.f8958a;
        aVar.v("Host", v9.b.u(aVar2.f8827h, true));
        aVar.v("Proxy-Connection", "Keep-Alive");
        aVar.v("User-Agent", "okhttp/4.12.0");
        b1 k10 = aVar.k();
        i1 i1Var = new i1(4);
        f2.f.g("Proxy-Authenticate");
        f2.f.h("OkHttp-Preemptive", "Proxy-Authenticate");
        i1Var.t("Proxy-Authenticate");
        i1Var.a("Proxy-Authenticate", "OkHttp-Preemptive");
        i1Var.d();
        aVar2.f8825f.getClass();
        u9.m mVar2 = (u9.m) k10.f8083b;
        e(i10, i11, iVar);
        String str = "CONNECT " + v9.b.u(mVar2, true) + " HTTP/1.1";
        o oVar = this.f10345h;
        s8.j.c(oVar);
        n nVar = this.f10346i;
        s8.j.c(nVar);
        aa.h hVar = new aa.h(null, this, oVar, nVar);
        w d10 = oVar.P.d();
        long j7 = i11;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        d10.g(j7);
        nVar.P.d().g(i12);
        hVar.j((u9.k) k10.f8085d, str);
        hVar.c();
        s g5 = hVar.g(false);
        s8.j.c(g5);
        g5.f8944a = k10;
        t a10 = g5.a();
        int i13 = a10.S;
        long j9 = v9.b.j(a10);
        if (j9 != -1) {
            aa.e i14 = hVar.i(j9);
            v9.b.s(i14, Integer.MAX_VALUE);
            i14.close();
        }
        if (i13 != 200) {
            if (i13 == 407) {
                aVar2.f8825f.getClass();
                throw new IOException("Failed to authenticate with proxy");
            }
            throw new IOException(y.c(i13, "Unexpected response code for CONNECT: "));
        }
        if (oVar.Q.e() && nVar.Q.e()) {
        } else {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    public final void g(b bVar, i iVar) {
        int i10;
        SSLSocket sSLSocket;
        r rVar = r.R;
        u9.a aVar = this.f10340b.f8958a;
        SSLSocketFactory sSLSocketFactory = aVar.f8823c;
        if (sSLSocketFactory == null) {
            List list = aVar.f8828i;
            r rVar2 = r.U;
            if (list.contains(rVar2)) {
                this.f10342d = this.f10341c;
                this.f10343f = rVar2;
                l();
                return;
            } else {
                this.f10342d = this.f10341c;
                this.f10343f = rVar;
                return;
            }
        }
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            s8.j.c(sSLSocketFactory);
            Socket socket = this.f10341c;
            u9.m mVar = aVar.f8827h;
            i10 = 1;
            Socket createSocket = sSLSocketFactory.createSocket(socket, mVar.f8900d, mVar.e, true);
            s8.j.d("null cannot be cast to non-null type javax.net.ssl.SSLSocket", createSocket);
            sSLSocket = (SSLSocket) createSocket;
        } catch (Throwable th) {
            th = th;
        }
        try {
            u9.h a10 = bVar.a(sSLSocket);
            if (a10.f8870b) {
                m mVar2 = m.f1387a;
                m.f1387a.d(sSLSocket, aVar.f8827h.f8900d, aVar.f8828i);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            s8.j.e("sslSocketSession", session);
            u9.j x10 = f2.e.x(session);
            HostnameVerifier hostnameVerifier = aVar.f8824d;
            s8.j.c(hostnameVerifier);
            if (!hostnameVerifier.verify(aVar.f8827h.f8900d, session)) {
                List a11 = x10.a();
                if (!a11.isEmpty()) {
                    Object obj = a11.get(0);
                    s8.j.d("null cannot be cast to non-null type java.security.cert.X509Certificate", obj);
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
                    sb2.append(aVar.f8827h.f8900d);
                    sb2.append(" not verified:\n              |    certificate: ");
                    u9.e eVar = u9.e.f8846c;
                    sb2.append(f2.c.N(x509Certificate));
                    sb2.append("\n              |    DN: ");
                    sb2.append(x509Certificate.getSubjectDN().getName());
                    sb2.append("\n              |    subjectAltNames: ");
                    sb2.append(d8.o.v0(ga.c.a(x509Certificate, 7), ga.c.a(x509Certificate, 2)));
                    sb2.append("\n              ");
                    throw new SSLPeerUnverifiedException(a9.o.E(sb2.toString()));
                }
                throw new SSLPeerUnverifiedException("Hostname " + aVar.f8827h.f8900d + " not verified (no certificates)");
            }
            u9.e eVar2 = aVar.e;
            s8.j.c(eVar2);
            this.e = new u9.j(x10.f8885a, x10.f8886b, x10.f8887c, new j2(eVar2, x10, aVar, i10));
            s8.j.f("hostname", aVar.f8827h.f8900d);
            Iterator it = eVar2.f8847a.iterator();
            if (!it.hasNext()) {
                if (a10.f8870b) {
                    m mVar3 = m.f1387a;
                    str = m.f1387a.f(sSLSocket);
                }
                this.f10342d = sSLSocket;
                this.f10345h = new o(f2.a.L(sSLSocket));
                this.f10346i = new n(f2.a.K(sSLSocket));
                if (str != null) {
                    rVar = f2.h.M(str);
                }
                this.f10343f = rVar;
                m mVar4 = m.f1387a;
                m.f1387a.a(sSLSocket);
                if (this.f10343f == r.T) {
                    l();
                    return;
                }
                return;
            }
            it.next().getClass();
            throw new ClassCastException();
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                m mVar5 = m.f1387a;
                m.f1387a.a(sSLSocket2);
            }
            if (sSLSocket2 != null) {
                v9.b.e(sSLSocket2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
    
        if (ga.c.c(r6, (java.security.cert.X509Certificate) r12) != false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(u9.a r11, java.util.List r12) {
        /*
            r10 = this;
            java.lang.String r0 = "hostname"
            u9.m r1 = r11.f8827h
            byte[] r2 = v9.b.f9108a
            java.util.ArrayList r2 = r10.f10353p
            int r2 = r2.size()
            int r3 = r10.f10352o
            r4 = 0
            if (r2 >= r3) goto Le1
            boolean r2 = r10.f10347j
            if (r2 == 0) goto L17
            goto Le1
        L17:
            u9.v r2 = r10.f10340b
            u9.a r3 = r2.f8958a
            u9.a r5 = r2.f8958a
            boolean r3 = r3.a(r11)
            if (r3 != 0) goto L25
            goto Le1
        L25:
            java.lang.String r3 = r1.f8900d
            java.lang.String r6 = r1.f8900d
            u9.m r7 = r5.f8827h
            java.lang.String r7 = r7.f8900d
            boolean r3 = s8.j.b(r3, r7)
            r7 = 1
            if (r3 == 0) goto L35
            return r7
        L35:
            ba.p r3 = r10.f10344g
            if (r3 != 0) goto L3b
            goto Le1
        L3b:
            if (r12 == 0) goto Le1
            boolean r3 = r12.isEmpty()
            if (r3 == 0) goto L45
            goto Le1
        L45:
            java.util.Iterator r12 = r12.iterator()
        L49:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto Le1
            java.lang.Object r3 = r12.next()
            u9.v r3 = (u9.v) r3
            java.net.Proxy r8 = r3.f8959b
            java.net.Proxy$Type r8 = r8.type()
            java.net.Proxy$Type r9 = java.net.Proxy.Type.DIRECT
            if (r8 != r9) goto L49
            java.net.Proxy r8 = r2.f8959b
            java.net.Proxy$Type r8 = r8.type()
            if (r8 != r9) goto L49
            java.net.InetSocketAddress r8 = r2.f8960c
            java.net.InetSocketAddress r3 = r3.f8960c
            boolean r3 = s8.j.b(r8, r3)
            if (r3 == 0) goto L49
            javax.net.ssl.HostnameVerifier r12 = r11.f8824d
            ga.c r2 = ga.c.f3941a
            if (r12 == r2) goto L78
            goto Le1
        L78:
            byte[] r12 = v9.b.f9108a
            u9.m r12 = r5.f8827h
            int r1 = r1.e
            int r2 = r12.e
            if (r1 == r2) goto L83
            goto Le1
        L83:
            java.lang.String r12 = r12.f8900d
            boolean r12 = s8.j.b(r6, r12)
            if (r12 == 0) goto L8c
            goto Laf
        L8c:
            boolean r12 = r10.f10348k
            if (r12 != 0) goto Le1
            u9.j r12 = r10.e
            if (r12 == 0) goto Le1
            java.util.List r12 = r12.a()
            boolean r1 = r12.isEmpty()
            if (r1 != 0) goto Le1
            java.lang.Object r12 = r12.get(r4)
            java.lang.String r1 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            s8.j.d(r1, r12)
            java.security.cert.X509Certificate r12 = (java.security.cert.X509Certificate) r12
            boolean r12 = ga.c.c(r6, r12)
            if (r12 == 0) goto Le1
        Laf:
            u9.e r11 = r11.e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            s8.j.c(r11)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            u9.j r10 = r10.e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            s8.j.c(r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.util.List r10 = r10.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            s8.j.f(r0, r6)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.lang.String r12 = "peerCertificates"
            s8.j.f(r12, r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.util.Set r10 = r11.f8847a     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.util.Iterator r10 = r10.iterator()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            boolean r11 = r10.hasNext()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            if (r11 != 0) goto Ld4
            return r7
        Ld4:
            java.lang.Object r10 = r10.next()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            r10.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.lang.ClassCastException r10 = new java.lang.ClassCastException     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            r10.<init>()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            throw r10     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
        Le1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y9.k.h(u9.a, java.util.List):boolean");
    }

    public final boolean i(boolean z3) {
        long j7;
        byte[] bArr = v9.b.f9108a;
        long nanoTime = System.nanoTime();
        Socket socket = this.f10341c;
        s8.j.c(socket);
        Socket socket2 = this.f10342d;
        s8.j.c(socket2);
        s8.j.c(this.f10345h);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        p pVar = this.f10344g;
        if (pVar != null) {
            synchronized (pVar) {
                if (pVar.U) {
                    return false;
                }
                if (pVar.f1116c0 < pVar.f1115b0) {
                    if (nanoTime >= pVar.f1117d0) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j7 = nanoTime - this.f10354q;
        }
        if (j7 < 10000000000L || !z3) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !r4.c();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final z9.d j(q qVar, z9.f fVar) {
        int i10 = fVar.f10724g;
        Socket socket = this.f10342d;
        s8.j.c(socket);
        o oVar = this.f10345h;
        s8.j.c(oVar);
        n nVar = this.f10346i;
        s8.j.c(nVar);
        p pVar = this.f10344g;
        if (pVar != null) {
            return new ba.q(qVar, this, fVar, pVar);
        }
        socket.setSoTimeout(i10);
        w d10 = oVar.P.d();
        long j7 = i10;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        d10.g(j7);
        nVar.P.d().g(fVar.f10725h);
        return new aa.h(qVar, this, oVar, nVar);
    }

    public final synchronized void k() {
        this.f10347j = true;
    }

    public final void l() {
        int i10;
        int i11;
        Socket socket = this.f10342d;
        s8.j.c(socket);
        o oVar = this.f10345h;
        s8.j.c(oVar);
        n nVar = this.f10346i;
        s8.j.c(nVar);
        socket.setSoTimeout(0);
        x9.c cVar = x9.c.f9529h;
        b1 b1Var = new b1(cVar);
        String str = this.f10340b.f8958a.f8827h.f8900d;
        s8.j.f("peerName", str);
        b1Var.f8084c = socket;
        String str2 = v9.b.f9112f + ' ' + str;
        s8.j.f("<set-?>", str2);
        b1Var.f8085d = str2;
        b1Var.e = oVar;
        b1Var.f8086f = nVar;
        b1Var.f8087g = this;
        p pVar = new p(b1Var);
        this.f10344g = pVar;
        b0 b0Var = p.f1113o0;
        if ((b0Var.f1078a & 16) != 0) {
            i10 = b0Var.f1079b[4];
        } else {
            i10 = Integer.MAX_VALUE;
        }
        this.f10352o = i10;
        ba.y yVar = pVar.f1125l0;
        synchronized (yVar) {
            try {
                if (!yVar.S) {
                    Logger logger = ba.y.U;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(v9.b.h(">> CONNECTION " + ba.f.f1095a.b(), new Object[0]));
                    }
                    yVar.P.t(ba.f.f1095a);
                    yVar.P.flush();
                } else {
                    throw new IOException("closed");
                }
            } finally {
            }
        }
        ba.y yVar2 = pVar.f1125l0;
        b0 b0Var2 = pVar.f1118e0;
        synchronized (yVar2) {
            try {
                s8.j.f("settings", b0Var2);
                if (!yVar2.S) {
                    yVar2.g(0, Integer.bitCount(b0Var2.f1078a) * 6, 4, 0);
                    for (int i12 = 0; i12 < 10; i12++) {
                        boolean z3 = true;
                        if (((1 << i12) & b0Var2.f1078a) == 0) {
                            z3 = false;
                        }
                        if (z3) {
                            if (i12 != 4) {
                                if (i12 != 7) {
                                    i11 = i12;
                                } else {
                                    i11 = 4;
                                }
                            } else {
                                i11 = 3;
                            }
                            yVar2.P.writeShort(i11);
                            yVar2.P.writeInt(b0Var2.f1079b[i12]);
                        }
                    }
                    yVar2.P.flush();
                } else {
                    throw new IOException("closed");
                }
            } finally {
            }
        }
        if (pVar.f1118e0.a() != 65535) {
            pVar.f1125l0.o(r9 - 65535, 0);
        }
        cVar.e().c(new ba.n(pVar.R, pVar.f1126m0, 1), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        v vVar = this.f10340b;
        sb2.append(vVar.f8958a.f8827h.f8900d);
        sb2.append(':');
        sb2.append(vVar.f8958a.f8827h.e);
        sb2.append(", proxy=");
        sb2.append(vVar.f8959b);
        sb2.append(" hostAddress=");
        sb2.append(vVar.f8960c);
        sb2.append(" cipherSuite=");
        u9.j jVar = this.e;
        if (jVar == null || (obj = jVar.f8886b) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f10343f);
        sb2.append('}');
        return sb2.toString();
    }
}
