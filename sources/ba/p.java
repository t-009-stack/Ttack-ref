package ba;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import s.b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p implements Closeable {

    /* renamed from: o0, reason: collision with root package name */
    public static final b0 f1113o0;
    public final h P;
    public final LinkedHashMap Q = new LinkedHashMap();
    public final String R;
    public int S;
    public int T;
    public boolean U;
    public final x9.c V;
    public final x9.b W;
    public final x9.b X;
    public final x9.b Y;
    public final a0 Z;

    /* renamed from: a0, reason: collision with root package name */
    public long f1114a0;

    /* renamed from: b0, reason: collision with root package name */
    public long f1115b0;

    /* renamed from: c0, reason: collision with root package name */
    public long f1116c0;

    /* renamed from: d0, reason: collision with root package name */
    public long f1117d0;

    /* renamed from: e0, reason: collision with root package name */
    public final b0 f1118e0;

    /* renamed from: f0, reason: collision with root package name */
    public b0 f1119f0;

    /* renamed from: g0, reason: collision with root package name */
    public long f1120g0;

    /* renamed from: h0, reason: collision with root package name */
    public long f1121h0;

    /* renamed from: i0, reason: collision with root package name */
    public long f1122i0;

    /* renamed from: j0, reason: collision with root package name */
    public long f1123j0;

    /* renamed from: k0, reason: collision with root package name */
    public final Socket f1124k0;

    /* renamed from: l0, reason: collision with root package name */
    public final y f1125l0;

    /* renamed from: m0, reason: collision with root package name */
    public final k f1126m0;

    /* renamed from: n0, reason: collision with root package name */
    public final LinkedHashSet f1127n0;

    static {
        b0 b0Var = new b0();
        b0Var.c(7, 65535);
        b0Var.c(5, 16384);
        f1113o0 = b0Var;
    }

    public p(b1 b1Var) {
        this.P = (h) b1Var.f8087g;
        String str = (String) b1Var.f8085d;
        if (str != null) {
            this.R = str;
            this.T = 3;
            x9.c cVar = (x9.c) b1Var.f8083b;
            this.V = cVar;
            this.W = cVar.e();
            this.X = cVar.e();
            this.Y = cVar.e();
            this.Z = a0.f1069a;
            b0 b0Var = new b0();
            b0Var.c(7, 16777216);
            this.f1118e0 = b0Var;
            this.f1119f0 = f1113o0;
            this.f1123j0 = r0.a();
            Socket socket = (Socket) b1Var.f8084c;
            if (socket != null) {
                this.f1124k0 = socket;
                ha.n nVar = (ha.n) b1Var.f8086f;
                if (nVar != null) {
                    this.f1125l0 = new y(nVar);
                    ha.o oVar = (ha.o) b1Var.e;
                    if (oVar != null) {
                        this.f1126m0 = new k(this, new t(oVar));
                        this.f1127n0 = new LinkedHashSet();
                        return;
                    } else {
                        s8.j.k("source");
                        throw null;
                    }
                }
                s8.j.k("sink");
                throw null;
            }
            s8.j.k("socket");
            throw null;
        }
        s8.j.k("connectionName");
        throw null;
    }

    public final void c(int i10, int i11, IOException iOException) {
        int i12;
        Object[] objArr;
        e2.a.q(i10, "connectionCode");
        e2.a.q(i11, "streamCode");
        byte[] bArr = v9.b.f9108a;
        try {
            j(i10);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.Q.isEmpty()) {
                objArr = this.Q.values().toArray(new x[0]);
                this.Q.clear();
            } else {
                objArr = null;
            }
        }
        x[] xVarArr = (x[]) objArr;
        if (xVarArr != null) {
            for (x xVar : xVarArr) {
                try {
                    xVar.c(i11, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f1125l0.close();
        } catch (IOException unused3) {
        }
        try {
            this.f1124k0.close();
        } catch (IOException unused4) {
        }
        this.W.e();
        this.X.e();
        this.Y.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(1, 9, null);
    }

    public final synchronized x e(int i10) {
        return (x) this.Q.get(Integer.valueOf(i10));
    }

    public final void flush() {
        this.f1125l0.flush();
    }

    public final synchronized x g(int i10) {
        x xVar;
        xVar = (x) this.Q.remove(Integer.valueOf(i10));
        notifyAll();
        return xVar;
    }

    public final void j(int i10) {
        e2.a.q(i10, "statusCode");
        synchronized (this.f1125l0) {
            synchronized (this) {
                if (this.U) {
                    return;
                }
                this.U = true;
                this.f1125l0.j(v9.b.f9108a, this.S, i10);
            }
        }
    }

    public final synchronized void l(long j7) {
        long j9 = this.f1120g0 + j7;
        this.f1120g0 = j9;
        long j10 = j9 - this.f1121h0;
        if (j10 >= this.f1118e0.a() / 2) {
            o(j10, 0);
            this.f1121h0 += j10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f1125l0.R);
        r6 = r2;
        r8.f1122i0 += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(int r9, boolean r10, ha.f r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            ba.y r8 = r8.f1125l0
            r8.e(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.f1122i0     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.f1123j0     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.Q     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            ba.y r4 = r8.f1125l0     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.R     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.f1122i0     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.f1122i0 = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            ba.y r4 = r8.f1125l0
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.e(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ba.p.m(int, boolean, ha.f, long):void");
    }

    public final void n(int i10, int i11) {
        e2.a.q(i11, "errorCode");
        this.W.c(new j(this.R + '[' + i10 + "] writeSynReset", this, i10, i11, 2), 0L);
    }

    public final void o(long j7, int i10) {
        this.W.c(new o(this.R + '[' + i10 + "] windowUpdate", this, i10, j7), 0L);
    }
}
