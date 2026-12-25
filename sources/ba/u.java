package ba;

import java.io.InterruptedIOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements ha.s {
    public final boolean P;
    public final ha.f Q = new Object();
    public boolean R;
    public final /* synthetic */ x S;

    /* JADX WARN: Type inference failed for: r1v1, types: [ha.f, java.lang.Object] */
    public u(x xVar, boolean z3) {
        this.S = xVar;
        this.P = z3;
    }

    /* JADX WARN: Finally extract failed */
    public final void c(boolean z3) {
        long min;
        boolean z10;
        boolean z11;
        x xVar = this.S;
        synchronized (xVar) {
            xVar.f1146l.h();
            while (xVar.e >= xVar.f1140f && !this.P && !this.R) {
                try {
                    synchronized (xVar) {
                        int i10 = xVar.f1147m;
                        if (i10 != 0) {
                            break;
                        }
                        try {
                            xVar.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    xVar.f1146l.k();
                    throw th;
                }
            }
            xVar.f1146l.k();
            xVar.b();
            min = Math.min(xVar.f1140f - xVar.e, this.Q.Q);
            xVar.e += min;
            if (z3 && min == this.Q.Q) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z10;
        }
        this.S.f1146l.h();
        try {
            x xVar2 = this.S;
            xVar2.f1137b.m(xVar2.f1136a, z11, this.Q, min);
        } finally {
            this.S.f1146l.k();
        }
    }

    @Override // ha.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z3;
        x xVar = this.S;
        byte[] bArr = v9.b.f9108a;
        synchronized (xVar) {
            if (this.R) {
                return;
            }
            synchronized (xVar) {
                int i10 = xVar.f1147m;
                if (i10 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            x xVar2 = this.S;
            if (!xVar2.f1144j.P) {
                if (this.Q.Q > 0) {
                    while (this.Q.Q > 0) {
                        c(true);
                    }
                } else if (z3) {
                    xVar2.f1137b.m(xVar2.f1136a, true, null, 0L);
                }
            }
            synchronized (this.S) {
                this.R = true;
            }
            this.S.f1137b.flush();
            this.S.a();
        }
    }

    @Override // ha.s
    public final ha.w d() {
        return this.S.f1146l;
    }

    @Override // ha.s, java.io.Flushable
    public final void flush() {
        x xVar = this.S;
        byte[] bArr = v9.b.f9108a;
        synchronized (xVar) {
            xVar.b();
        }
        while (this.Q.Q > 0) {
            c(false);
            this.S.f1137b.flush();
        }
    }

    @Override // ha.s
    public final void w(ha.f fVar, long j7) {
        byte[] bArr = v9.b.f9108a;
        ha.f fVar2 = this.Q;
        fVar2.w(fVar, j7);
        while (fVar2.Q >= 16384) {
            c(false);
        }
    }
}
