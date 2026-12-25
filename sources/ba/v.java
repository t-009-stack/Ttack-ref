package ba;

import java.io.IOException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements ha.u {
    public final long P;
    public boolean Q;
    public final ha.f R = new Object();
    public final ha.f S = new Object();
    public boolean T;
    public final /* synthetic */ x U;

    /* JADX WARN: Type inference failed for: r1v1, types: [ha.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ha.f, java.lang.Object] */
    public v(x xVar, long j7, boolean z3) {
        this.U = xVar;
        this.P = j7;
        this.Q = z3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j7;
        x xVar = this.U;
        synchronized (xVar) {
            this.T = true;
            ha.f fVar = this.S;
            j7 = fVar.Q;
            fVar.skip(j7);
            xVar.notifyAll();
        }
        if (j7 > 0) {
            x xVar2 = this.U;
            byte[] bArr = v9.b.f9108a;
            xVar2.f1137b.l(j7);
        }
        this.U.a();
    }

    @Override // ha.u
    public final ha.w d() {
        return this.U.f1145k;
    }

    @Override // ha.u
    public final long s(ha.f fVar, long j7) {
        int i10;
        Throwable th;
        boolean z3;
        long j9;
        s8.j.f("sink", fVar);
        do {
            x xVar = this.U;
            synchronized (xVar) {
                xVar.f1145k.h();
                try {
                    synchronized (xVar) {
                        i10 = xVar.f1147m;
                    }
                } finally {
                    xVar.f1145k.k();
                }
            }
            if (i10 != 0 && !this.Q) {
                th = xVar.f1148n;
                if (th == null) {
                    synchronized (xVar) {
                        int i11 = xVar.f1147m;
                        e2.a.o(i11);
                        th = new c0(i11);
                    }
                }
            } else {
                th = null;
            }
            if (!this.T) {
                ha.f fVar2 = this.S;
                long j10 = fVar2.Q;
                z3 = false;
                if (j10 > 0) {
                    j9 = fVar2.s(fVar, Math.min(8192L, j10));
                    long j11 = xVar.f1138c + j9;
                    xVar.f1138c = j11;
                    long j12 = j11 - xVar.f1139d;
                    if (th == null && j12 >= xVar.f1137b.f1118e0.a() / 2) {
                        xVar.f1137b.o(j12, xVar.f1136a);
                        xVar.f1139d = xVar.f1138c;
                    }
                } else {
                    if (!this.Q && th == null) {
                        try {
                            xVar.wait();
                            z3 = true;
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                    j9 = -1;
                }
            } else {
                throw new IOException("stream closed");
            }
        } while (z3);
        if (j9 != -1) {
            return j9;
        }
        if (th == null) {
            return -1L;
        }
        throw th;
    }
}
