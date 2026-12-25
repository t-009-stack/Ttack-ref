package aa;

import ha.n;
import ha.o;
import ha.s;
import ha.u;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import s.b1;
import s8.j;
import u9.m;
import u9.q;
import u9.r;
import u9.t;
import y9.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements z9.d {

    /* renamed from: a, reason: collision with root package name */
    public final q f278a;

    /* renamed from: b, reason: collision with root package name */
    public final k f279b;

    /* renamed from: c, reason: collision with root package name */
    public final ha.h f280c;

    /* renamed from: d, reason: collision with root package name */
    public final ha.g f281d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public final a f282f;

    /* renamed from: g, reason: collision with root package name */
    public u9.k f283g;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, aa.a] */
    public h(q qVar, k kVar, o oVar, n nVar) {
        j.f("source", oVar);
        j.f("sink", nVar);
        this.f278a = qVar;
        this.f279b = kVar;
        this.f280c = oVar;
        this.f281d = nVar;
        j.f("source", oVar);
        ?? obj = new Object();
        obj.f277b = oVar;
        obj.f276a = 262144L;
        this.f282f = obj;
    }

    @Override // z9.d
    public final void a(b1 b1Var) {
        Proxy.Type type = this.f279b.f10340b.f8959b.type();
        j.e("connection.route().proxy.type()", type);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((String) b1Var.f8084c);
        sb2.append(' ');
        m mVar = (m) b1Var.f8083b;
        if (!mVar.f8904i && type == Proxy.Type.HTTP) {
            sb2.append(mVar);
        } else {
            String b10 = mVar.b();
            String d10 = mVar.d();
            if (d10 != null) {
                b10 = b10 + '?' + d10;
            }
            sb2.append(b10);
        }
        sb2.append(" HTTP/1.1");
        String sb3 = sb2.toString();
        j.e("StringBuilder().apply(builderAction).toString()", sb3);
        j((u9.k) b1Var.f8085d, sb3);
    }

    @Override // z9.d
    public final u b(t tVar) {
        if (!z9.e.a(tVar)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(t.c("Transfer-Encoding", tVar))) {
            m mVar = (m) tVar.P.f8083b;
            if (this.e == 4) {
                this.e = 5;
                return new d(this, mVar);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        long j7 = v9.b.j(tVar);
        if (j7 != -1) {
            return i(j7);
        }
        if (this.e == 4) {
            this.e = 5;
            this.f279b.k();
            return new b(this);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    @Override // z9.d
    public final void c() {
        this.f281d.flush();
    }

    @Override // z9.d
    public final void cancel() {
        Socket socket = this.f279b.f10341c;
        if (socket != null) {
            v9.b.e(socket);
        }
    }

    @Override // z9.d
    public final s d(b1 b1Var, long j7) {
        if ("chunked".equalsIgnoreCase(((u9.k) b1Var.f8085d).a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new c(this);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        if (j7 != -1) {
            if (this.e == 1) {
                this.e = 2;
                return new f(this);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // z9.d
    public final void e() {
        this.f281d.flush();
    }

    @Override // z9.d
    public final long f(t tVar) {
        if (!z9.e.a(tVar)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(t.c("Transfer-Encoding", tVar))) {
            return -1L;
        }
        return v9.b.j(tVar);
    }

    @Override // z9.d
    public final u9.s g(boolean z3) {
        a aVar = this.f282f;
        int i10 = this.e;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        try {
            String x10 = ((ha.h) aVar.f277b).x(aVar.f276a);
            aVar.f276a -= x10.length();
            d2.h y5 = f2.d.y(x10);
            int i11 = y5.f2680b;
            u9.s sVar = new u9.s();
            sVar.f8945b = (r) y5.f2681c;
            sVar.f8946c = i11;
            sVar.f8947d = (String) y5.f2682d;
            sVar.f8948f = aVar.c().c();
            if (z3 && i11 == 100) {
                return null;
            }
            if (i11 == 100) {
                this.e = 3;
                return sVar;
            }
            if (102 <= i11 && i11 < 200) {
                this.e = 3;
                return sVar;
            }
            this.e = 4;
            return sVar;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.f279b.f10340b.f8958a.f8827h.f()), e);
        }
    }

    @Override // z9.d
    public final k h() {
        return this.f279b;
    }

    public final e i(long j7) {
        if (this.e == 4) {
            this.e = 5;
            return new e(this, j7);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    public final void j(u9.k kVar, String str) {
        j.f("requestLine", str);
        if (this.e == 0) {
            ha.g gVar = this.f281d;
            gVar.D(str).D("\r\n");
            int size = kVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                gVar.D(kVar.b(i10)).D(": ").D(kVar.d(i10)).D("\r\n");
            }
            gVar.D("\r\n");
            this.e = 1;
            return;
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }
}
