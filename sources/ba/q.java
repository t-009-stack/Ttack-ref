package ba;

import com.oxprobabillity.hardtack.i1;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import s.b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements z9.d {

    /* renamed from: g, reason: collision with root package name */
    public static final List f1128g = v9.b.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h, reason: collision with root package name */
    public static final List f1129h = v9.b.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a, reason: collision with root package name */
    public final y9.k f1130a;

    /* renamed from: b, reason: collision with root package name */
    public final z9.f f1131b;

    /* renamed from: c, reason: collision with root package name */
    public final p f1132c;

    /* renamed from: d, reason: collision with root package name */
    public volatile x f1133d;
    public final u9.r e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f1134f;

    public q(u9.q qVar, y9.k kVar, z9.f fVar, p pVar) {
        s8.j.f("http2Connection", pVar);
        this.f1130a = kVar;
        this.f1131b = fVar;
        this.f1132c = pVar;
        List list = qVar.f8936g0;
        u9.r rVar = u9.r.U;
        this.e = list.contains(rVar) ? rVar : u9.r.T;
    }

    @Override // z9.d
    public final void a(b1 b1Var) {
        boolean z3;
        int i10;
        x xVar;
        if (this.f1133d != null) {
            return;
        }
        boolean z10 = false;
        if (((d2.h) b1Var.e) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        u9.k kVar = (u9.k) b1Var.f8085d;
        ArrayList arrayList = new ArrayList(kVar.size() + 4);
        arrayList.add(new b(b.f1071f, (String) b1Var.f8084c));
        ha.i iVar = b.f1072g;
        u9.m mVar = (u9.m) b1Var.f8083b;
        s8.j.f("url", mVar);
        String b10 = mVar.b();
        String d10 = mVar.d();
        if (d10 != null) {
            b10 = b10 + '?' + d10;
        }
        arrayList.add(new b(iVar, b10));
        String a10 = ((u9.k) b1Var.f8085d).a("Host");
        if (a10 != null) {
            arrayList.add(new b(b.f1074i, a10));
        }
        arrayList.add(new b(b.f1073h, mVar.f8897a));
        int size = kVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            String b11 = kVar.b(i11);
            Locale locale = Locale.US;
            s8.j.e("US", locale);
            String lowerCase = b11.toLowerCase(locale);
            s8.j.e("this as java.lang.String).toLowerCase(locale)", lowerCase);
            if (!f1128g.contains(lowerCase) || (lowerCase.equals("te") && s8.j.b(kVar.d(i11), "trailers"))) {
                arrayList.add(new b(lowerCase, kVar.d(i11)));
            }
        }
        p pVar = this.f1132c;
        pVar.getClass();
        boolean z11 = !z3;
        synchronized (pVar.f1125l0) {
            synchronized (pVar) {
                try {
                    if (pVar.T > 1073741823) {
                        pVar.j(8);
                    }
                    if (!pVar.U) {
                        i10 = pVar.T;
                        pVar.T = i10 + 2;
                        xVar = new x(i10, pVar, z11, false, null);
                        if (!z3 || pVar.f1122i0 >= pVar.f1123j0 || xVar.e >= xVar.f1140f) {
                            z10 = true;
                        }
                        if (xVar.h()) {
                            pVar.Q.put(Integer.valueOf(i10), xVar);
                        }
                    } else {
                        throw new IOException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            pVar.f1125l0.l(z11, i10, arrayList);
        }
        if (z10) {
            pVar.f1125l0.flush();
        }
        this.f1133d = xVar;
        if (!this.f1134f) {
            x xVar2 = this.f1133d;
            s8.j.c(xVar2);
            w wVar = xVar2.f1145k;
            long j7 = this.f1131b.f10724g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            wVar.g(j7);
            x xVar3 = this.f1133d;
            s8.j.c(xVar3);
            xVar3.f1146l.g(this.f1131b.f10725h);
            return;
        }
        x xVar4 = this.f1133d;
        s8.j.c(xVar4);
        xVar4.e(9);
        throw new IOException("Canceled");
    }

    @Override // z9.d
    public final ha.u b(u9.t tVar) {
        x xVar = this.f1133d;
        s8.j.c(xVar);
        return xVar.f1143i;
    }

    @Override // z9.d
    public final void c() {
        x xVar = this.f1133d;
        s8.j.c(xVar);
        xVar.f().close();
    }

    @Override // z9.d
    public final void cancel() {
        this.f1134f = true;
        x xVar = this.f1133d;
        if (xVar != null) {
            xVar.e(9);
        }
    }

    @Override // z9.d
    public final ha.s d(b1 b1Var, long j7) {
        x xVar = this.f1133d;
        s8.j.c(xVar);
        return xVar.f();
    }

    @Override // z9.d
    public final void e() {
        this.f1132c.flush();
    }

    @Override // z9.d
    public final long f(u9.t tVar) {
        if (!z9.e.a(tVar)) {
            return 0L;
        }
        return v9.b.j(tVar);
    }

    @Override // z9.d
    public final u9.s g(boolean z3) {
        u9.k kVar;
        x xVar = this.f1133d;
        if (xVar != null) {
            synchronized (xVar) {
                xVar.f1145k.h();
                while (xVar.f1141g.isEmpty() && xVar.f1147m == 0) {
                    try {
                        try {
                            xVar.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        xVar.f1145k.k();
                        throw th;
                    }
                }
                xVar.f1145k.k();
                if (!xVar.f1141g.isEmpty()) {
                    Object removeFirst = xVar.f1141g.removeFirst();
                    s8.j.e("headersQueue.removeFirst()", removeFirst);
                    kVar = (u9.k) removeFirst;
                } else {
                    IOException iOException = xVar.f1148n;
                    if (iOException == null) {
                        int i10 = xVar.f1147m;
                        e2.a.o(i10);
                        throw new c0(i10);
                    }
                    throw iOException;
                }
            }
            u9.r rVar = this.e;
            s8.j.f("protocol", rVar);
            ArrayList arrayList = new ArrayList(20);
            int size = kVar.size();
            d2.h hVar = null;
            for (int i11 = 0; i11 < size; i11++) {
                String b10 = kVar.b(i11);
                String d10 = kVar.d(i11);
                if (s8.j.b(b10, ":status")) {
                    hVar = f2.d.y("HTTP/1.1 " + d10);
                } else if (!f1129h.contains(b10)) {
                    s8.j.f("name", b10);
                    s8.j.f("value", d10);
                    arrayList.add(b10);
                    arrayList.add(a9.n.y0(d10).toString());
                }
            }
            if (hVar != null) {
                u9.s sVar = new u9.s();
                sVar.f8945b = rVar;
                sVar.f8946c = hVar.f2680b;
                sVar.f8947d = (String) hVar.f2682d;
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                i1 i1Var = new i1(4);
                ArrayList arrayList2 = i1Var.P;
                s8.j.f("<this>", arrayList2);
                s8.j.f("elements", strArr);
                arrayList2.addAll(d8.l.M(strArr));
                sVar.f8948f = i1Var;
                if (z3 && sVar.f8946c == 100) {
                    return null;
                }
                return sVar;
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
        throw new IOException("stream wasn't created");
    }

    @Override // z9.d
    public final y9.k h() {
        return this.f1130a;
    }
}
