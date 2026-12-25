package z9;

import a8.o0;
import com.oxprobabillity.hardtack.i1;
import d2.h;
import d8.v;
import g2.g;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLSocketFactory;
import s.b1;
import s8.j;
import u9.k;
import u9.m;
import u9.n;
import u9.o;
import u9.q;
import u9.s;
import u9.t;
import u9.u;
import y9.i;
import y9.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10716a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10717b;

    public a(u9.b bVar) {
        j.f("cookieJar", bVar);
        this.f10717b = bVar;
    }

    public static int d(t tVar, int i10) {
        String c10 = t.c("Retry-After", tVar);
        if (c10 == null) {
            return i10;
        }
        Pattern compile = Pattern.compile("\\d+");
        j.e("compile(...)", compile);
        if (compile.matcher(c10).matches()) {
            Integer valueOf = Integer.valueOf(c10);
            j.e("valueOf(header)", valueOf);
            return valueOf.intValue();
        }
        return Integer.MAX_VALUE;
    }

    @Override // u9.n
    public final t a(f fVar) {
        u uVar;
        SSLSocketFactory sSLSocketFactory;
        ga.c cVar;
        u9.e eVar;
        switch (this.f10716a) {
            case 0:
                u9.b bVar = (u9.b) this.f10717b;
                b1 b1Var = fVar.e;
                k kVar = (k) b1Var.f8085d;
                cc.a n9 = b1Var.n();
                m mVar = (m) b1Var.f8083b;
                h hVar = (h) b1Var.e;
                if (hVar != null) {
                    o oVar = (o) hVar.f2681c;
                    if (oVar != null) {
                        n9.v("Content-Type", oVar.f8907a);
                    }
                    long j7 = hVar.f2680b;
                    if (j7 != -1) {
                        n9.v("Content-Length", String.valueOf(j7));
                        ((i1) n9.f1402c).t("Transfer-Encoding");
                    } else {
                        n9.v("Transfer-Encoding", "chunked");
                        ((i1) n9.f1402c).t("Content-Length");
                    }
                }
                boolean z3 = false;
                if (kVar.a("Host") == null) {
                    n9.v("Host", v9.b.u(mVar, false));
                }
                if (kVar.a("Connection") == null) {
                    n9.v("Connection", "Keep-Alive");
                }
                if (kVar.a("Accept-Encoding") == null && kVar.a("Range") == null) {
                    n9.v("Accept-Encoding", "gzip");
                    z3 = true;
                }
                bVar.getClass();
                j.f("url", mVar);
                if (kVar.a("User-Agent") == null) {
                    n9.v("User-Agent", "okhttp/4.12.0");
                }
                t b10 = fVar.b(n9.k());
                k kVar2 = b10.U;
                e.b(bVar, mVar, kVar2);
                s e = b10.e();
                e.f8944a = b1Var;
                if (z3 && "gzip".equalsIgnoreCase(t.c("Content-Encoding", b10)) && e.a(b10) && (uVar = b10.V) != null) {
                    ha.k kVar3 = new ha.k(uVar.g());
                    i1 c10 = kVar2.c();
                    c10.t("Content-Encoding");
                    c10.t("Content-Length");
                    e.f8948f = c10.d().c();
                    t.c("Content-Type", b10);
                    e.f8949g = new u(-1L, new ha.o(kVar3), 1);
                }
                return e.a();
            default:
                b1 b1Var2 = fVar.e;
                i iVar = fVar.f10719a;
                List list = v.P;
                t tVar = null;
                int i10 = 0;
                b1 b1Var3 = b1Var2;
                while (true) {
                    boolean z10 = true;
                    while (iVar.X == null) {
                        synchronized (iVar) {
                            try {
                                if (!iVar.Z) {
                                    if (iVar.Y) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                } else {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z10) {
                            o0 o0Var = iVar.R;
                            m mVar2 = (m) b1Var3.f8083b;
                            q qVar = iVar.P;
                            if (mVar2.f8904i) {
                                SSLSocketFactory sSLSocketFactory2 = qVar.f8933d0;
                                if (sSLSocketFactory2 != null) {
                                    ga.c cVar2 = qVar.f8937h0;
                                    eVar = qVar.f8938i0;
                                    sSLSocketFactory = sSLSocketFactory2;
                                    cVar = cVar2;
                                } else {
                                    throw new IllegalStateException("CLEARTEXT-only client");
                                }
                            } else {
                                sSLSocketFactory = null;
                                cVar = null;
                                eVar = null;
                            }
                            iVar.V = new y9.e(o0Var, new u9.a(mVar2.f8900d, mVar2.e, qVar.Z, qVar.f8932c0, sSLSocketFactory, cVar, eVar, qVar.f8931b0, qVar.f8936g0, qVar.f8935f0, qVar.f8930a0), iVar);
                        }
                        try {
                            if (!iVar.f10336b0) {
                                try {
                                    try {
                                        t b11 = fVar.b(b1Var3);
                                        if (tVar != null) {
                                            s e10 = b11.e();
                                            s e11 = tVar.e();
                                            e11.f8949g = null;
                                            t a10 = e11.a();
                                            if (a10.V == null) {
                                                e10.f8952j = a10;
                                                b11 = e10.a();
                                            } else {
                                                throw new IllegalArgumentException("priorResponse.body != null");
                                            }
                                        }
                                        tVar = b11;
                                        b1Var3 = b(tVar, iVar.X);
                                        if (b1Var3 == null) {
                                            iVar.g(false);
                                            return tVar;
                                        }
                                        u uVar2 = tVar.V;
                                        if (uVar2 != null) {
                                            v9.b.d(uVar2);
                                        }
                                        i10++;
                                        if (i10 <= 20) {
                                            iVar.g(true);
                                        } else {
                                            throw new ProtocolException("Too many follow-up requests: " + i10);
                                        }
                                    } catch (IOException e12) {
                                        if (c(e12, iVar, b1Var3, !(e12 instanceof ba.a))) {
                                            list = d8.o.w0(list, e12);
                                            iVar.g(true);
                                            z10 = false;
                                        } else {
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                u8.b.a(e12, (Exception) it.next());
                                            }
                                            throw e12;
                                        }
                                    }
                                } catch (l e13) {
                                    if (c(e13.Q, iVar, b1Var3, false)) {
                                        list = d8.o.w0(list, e13.P);
                                        iVar.g(true);
                                        z10 = false;
                                    } else {
                                        IOException iOException = e13.P;
                                        j.f("<this>", iOException);
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            u8.b.a(iOException, (Exception) it2.next());
                                        }
                                        throw iOException;
                                    }
                                }
                            } else {
                                throw new IOException("Canceled");
                            }
                        } catch (Throwable th2) {
                            iVar.g(true);
                            throw th2;
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                }
        }
    }

    public b1 b(t tVar, g gVar) {
        u9.v vVar;
        u9.l lVar;
        m mVar;
        t tVar2;
        y9.k kVar;
        h hVar = null;
        if (gVar != null && (kVar = (y9.k) gVar.e) != null) {
            vVar = kVar.f10340b;
        } else {
            vVar = null;
        }
        int i10 = tVar.S;
        String str = (String) tVar.P.f8084c;
        boolean z3 = false;
        if (i10 != 307 && i10 != 308) {
            if (i10 != 401) {
                if (i10 != 421) {
                    if (i10 != 503) {
                        if (i10 != 407) {
                            if (i10 != 408) {
                                switch (i10) {
                                }
                            } else if (((q) this.f10717b).U && (((tVar2 = tVar.Y) == null || tVar2.S != 408) && d(tVar, 0) <= 0)) {
                                return tVar.P;
                            }
                        } else {
                            j.c(vVar);
                            if (vVar.f8959b.type() == Proxy.Type.HTTP) {
                                ((q) this.f10717b).f8931b0.getClass();
                                return null;
                            }
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                    } else {
                        t tVar3 = tVar.Y;
                        if ((tVar3 == null || tVar3.S != 503) && d(tVar, Integer.MAX_VALUE) == 0) {
                            return tVar.P;
                        }
                    }
                } else if (gVar != null && !j.b(((y9.e) gVar.f3803c).f10326b.f8827h.f8900d, ((y9.k) gVar.e).f10340b.f8958a.f8827h.f8900d)) {
                    y9.k kVar2 = (y9.k) gVar.e;
                    synchronized (kVar2) {
                        kVar2.f10348k = true;
                    }
                    return tVar.P;
                }
                return null;
            }
            ((q) this.f10717b).V.getClass();
            return null;
        }
        q qVar = (q) this.f10717b;
        if (qVar.W) {
            String c10 = t.c("Location", tVar);
            b1 b1Var = tVar.P;
            if (c10 != null) {
                m mVar2 = (m) b1Var.f8083b;
                mVar2.getClass();
                try {
                    lVar = new u9.l();
                    lVar.c(mVar2, c10);
                } catch (IllegalArgumentException unused) {
                    lVar = null;
                }
                if (lVar != null) {
                    mVar = lVar.a();
                } else {
                    mVar = null;
                }
                if (mVar != null && (j.b(mVar.f8897a, ((m) b1Var.f8083b).f8897a) || qVar.X)) {
                    cc.a n9 = b1Var.n();
                    if (f2.c.M(str)) {
                        int i11 = tVar.S;
                        if (str.equals("PROPFIND") || i11 == 308 || i11 == 307) {
                            z3 = true;
                        }
                        if (!str.equals("PROPFIND") && i11 != 308 && i11 != 307) {
                            n9.y("GET", null);
                        } else {
                            if (z3) {
                                hVar = (h) b1Var.e;
                            }
                            n9.y(str, hVar);
                        }
                        if (!z3) {
                            ((i1) n9.f1402c).t("Transfer-Encoding");
                            ((i1) n9.f1402c).t("Content-Length");
                            ((i1) n9.f1402c).t("Content-Type");
                        }
                    }
                    if (!v9.b.a((m) b1Var.f8083b, mVar)) {
                        ((i1) n9.f1402c).t("Authorization");
                    }
                    n9.f1400a = mVar;
                    return n9.k();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001f, code lost:
    
        if (r6 == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(java.io.IOException r3, y9.i r4, s.b1 r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Object r2 = r2.f10717b
            u9.q r2 = (u9.q) r2
            boolean r2 = r2.U
            r5 = 0
            if (r2 != 0) goto Lb
            goto L9d
        Lb:
            if (r6 == 0) goto L12
            boolean r2 = r3 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L12
            return r5
        L12:
            boolean r2 = r3 instanceof java.net.ProtocolException
            if (r2 == 0) goto L17
            return r5
        L17:
            boolean r2 = r3 instanceof java.io.InterruptedIOException
            if (r2 == 0) goto L22
            boolean r2 = r3 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L9d
            if (r6 != 0) goto L9d
            goto L35
        L22:
            boolean r2 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r2 == 0) goto L30
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof java.security.cert.CertificateException
            if (r2 == 0) goto L30
            goto L9d
        L30:
            boolean r2 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r2 == 0) goto L35
            return r5
        L35:
            y9.e r2 = r4.V
            s8.j.c(r2)
            int r3 = r2.f10329f
            r4 = 1
            if (r3 != 0) goto L49
            int r6 = r2.f10330g
            if (r6 != 0) goto L49
            int r6 = r2.f10331h
            if (r6 != 0) goto L49
            r2 = r5
            goto L9b
        L49:
            u9.v r6 = r2.f10332i
            if (r6 == 0) goto L4e
            goto L96
        L4e:
            r6 = 0
            if (r3 > r4) goto L81
            int r3 = r2.f10330g
            if (r3 > r4) goto L81
            int r3 = r2.f10331h
            if (r3 <= 0) goto L5a
            goto L81
        L5a:
            y9.i r3 = r2.f10327c
            y9.k r3 = r3.W
            if (r3 != 0) goto L61
            goto L81
        L61:
            monitor-enter(r3)
            int r0 = r3.f10349l     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L68
            monitor-exit(r3)
            goto L81
        L68:
            u9.v r0 = r3.f10340b     // Catch: java.lang.Throwable -> L7e
            u9.a r0 = r0.f8958a     // Catch: java.lang.Throwable -> L7e
            u9.m r0 = r0.f8827h     // Catch: java.lang.Throwable -> L7e
            u9.a r1 = r2.f10326b     // Catch: java.lang.Throwable -> L7e
            u9.m r1 = r1.f8827h     // Catch: java.lang.Throwable -> L7e
            boolean r0 = v9.b.a(r0, r1)     // Catch: java.lang.Throwable -> L7e
            if (r0 != 0) goto L7a
            monitor-exit(r3)
            goto L81
        L7a:
            u9.v r6 = r3.f10340b     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r3)
            goto L81
        L7e:
            r2 = move-exception
            monitor-exit(r3)
            throw r2
        L81:
            if (r6 == 0) goto L87
            r2.f10332i = r6
        L85:
            r2 = r4
            goto L9b
        L87:
            f1.c1 r3 = r2.f10328d
            if (r3 == 0) goto L92
            boolean r3 = r3.a()
            if (r3 != r4) goto L92
            goto L96
        L92:
            m.n r2 = r2.e
            if (r2 != 0) goto L97
        L96:
            goto L85
        L97:
            boolean r2 = r2.b()
        L9b:
            if (r2 != 0) goto L9e
        L9d:
            return r5
        L9e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: z9.a.c(java.io.IOException, y9.i, s.b1, boolean):boolean");
    }

    public a(q qVar) {
        this.f10717b = qVar;
    }
}
