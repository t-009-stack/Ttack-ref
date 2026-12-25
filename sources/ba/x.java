package ba;

import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f1136a;

    /* renamed from: b, reason: collision with root package name */
    public final p f1137b;

    /* renamed from: c, reason: collision with root package name */
    public long f1138c;

    /* renamed from: d, reason: collision with root package name */
    public long f1139d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f1140f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f1141g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1142h;

    /* renamed from: i, reason: collision with root package name */
    public final v f1143i;

    /* renamed from: j, reason: collision with root package name */
    public final u f1144j;

    /* renamed from: k, reason: collision with root package name */
    public final w f1145k;

    /* renamed from: l, reason: collision with root package name */
    public final w f1146l;

    /* renamed from: m, reason: collision with root package name */
    public int f1147m;

    /* renamed from: n, reason: collision with root package name */
    public IOException f1148n;

    public x(int i10, p pVar, boolean z3, boolean z10, u9.k kVar) {
        s8.j.f("connection", pVar);
        this.f1136a = i10;
        this.f1137b = pVar;
        this.f1140f = pVar.f1119f0.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f1141g = arrayDeque;
        this.f1143i = new v(this, pVar.f1118e0.a(), z10);
        this.f1144j = new u(this, z3);
        this.f1145k = new w(this);
        this.f1146l = new w(this);
        if (kVar != null) {
            if (!g()) {
                arrayDeque.add(kVar);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (g()) {
        } else {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    public final void a() {
        boolean z3;
        boolean h6;
        byte[] bArr = v9.b.f9108a;
        synchronized (this) {
            try {
                v vVar = this.f1143i;
                if (!vVar.Q && vVar.T) {
                    u uVar = this.f1144j;
                    if (!uVar.P) {
                        if (uVar.R) {
                        }
                    }
                    z3 = true;
                    h6 = h();
                }
                z3 = false;
                h6 = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            c(9, null);
        } else if (!h6) {
            this.f1137b.g(this.f1136a);
        }
    }

    public final void b() {
        u uVar = this.f1144j;
        if (!uVar.R) {
            if (!uVar.P) {
                if (this.f1147m != 0) {
                    IOException iOException = this.f1148n;
                    if (iOException == null) {
                        int i10 = this.f1147m;
                        e2.a.o(i10);
                        throw new c0(i10);
                    }
                    throw iOException;
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final void c(int i10, IOException iOException) {
        e2.a.q(i10, "rstStatusCode");
        if (!d(i10, iOException)) {
            return;
        }
        p pVar = this.f1137b;
        pVar.getClass();
        e2.a.q(i10, "statusCode");
        pVar.f1125l0.n(this.f1136a, i10);
    }

    public final boolean d(int i10, IOException iOException) {
        byte[] bArr = v9.b.f9108a;
        synchronized (this) {
            if (this.f1147m != 0) {
                return false;
            }
            this.f1147m = i10;
            this.f1148n = iOException;
            notifyAll();
            if (this.f1143i.Q) {
                if (this.f1144j.P) {
                    return false;
                }
            }
            this.f1137b.g(this.f1136a);
            return true;
        }
    }

    public final void e(int i10) {
        e2.a.q(i10, "errorCode");
        if (!d(i10, null)) {
            return;
        }
        this.f1137b.n(this.f1136a, i10);
    }

    public final u f() {
        synchronized (this) {
            if (!this.f1142h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f1144j;
    }

    public final boolean g() {
        boolean z3;
        if ((this.f1136a & 1) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1137b.getClass();
        if (true == z3) {
            return true;
        }
        return false;
    }

    public final synchronized boolean h() {
        try {
            if (this.f1147m != 0) {
                return false;
            }
            v vVar = this.f1143i;
            if (!vVar.Q) {
                if (vVar.T) {
                }
                return true;
            }
            u uVar = this.f1144j;
            if (uVar.P || uVar.R) {
                if (this.f1142h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:8:0x0010, B:10:0x0021, B:11:0x0025, B:19:0x0018), top: B:3:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(u9.k r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            s8.j.f(r0, r3)
            byte[] r0 = v9.b.f9108a
            monitor-enter(r2)
            boolean r0 = r2.f1142h     // Catch: java.lang.Throwable -> L16
            r1 = 1
            if (r0 == 0) goto L18
            if (r4 != 0) goto L10
            goto L18
        L10:
            ba.v r3 = r2.f1143i     // Catch: java.lang.Throwable -> L16
            r3.getClass()     // Catch: java.lang.Throwable -> L16
            goto L1f
        L16:
            r3 = move-exception
            goto L37
        L18:
            r2.f1142h = r1     // Catch: java.lang.Throwable -> L16
            java.util.ArrayDeque r0 = r2.f1141g     // Catch: java.lang.Throwable -> L16
            r0.add(r3)     // Catch: java.lang.Throwable -> L16
        L1f:
            if (r4 == 0) goto L25
            ba.v r3 = r2.f1143i     // Catch: java.lang.Throwable -> L16
            r3.Q = r1     // Catch: java.lang.Throwable -> L16
        L25:
            boolean r3 = r2.h()     // Catch: java.lang.Throwable -> L16
            r2.notifyAll()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r2)
            if (r3 != 0) goto L36
            ba.p r3 = r2.f1137b
            int r2 = r2.f1136a
            r3.g(r2)
        L36:
            return
        L37:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ba.x.i(u9.k, boolean):void");
    }

    public final synchronized void j(int i10) {
        e2.a.q(i10, "errorCode");
        if (this.f1147m == 0) {
            this.f1147m = i10;
            notifyAll();
        }
    }
}
