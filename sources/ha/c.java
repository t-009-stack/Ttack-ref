package ha;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements s {
    public final /* synthetic */ int P = 0;
    public final t Q;
    public final Object R;

    public c(OutputStream outputStream, t tVar) {
        this.R = outputStream;
        this.Q = tVar;
    }

    @Override // ha.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.P) {
            case 0:
                c cVar = (c) this.R;
                t tVar = this.Q;
                tVar.h();
                try {
                    cVar.close();
                    if (!tVar.i()) {
                        return;
                    } else {
                        throw tVar.k(null);
                    }
                } catch (IOException e) {
                    if (!tVar.i()) {
                        throw e;
                    }
                    throw tVar.k(e);
                } finally {
                    tVar.i();
                }
            default:
                ((OutputStream) this.R).close();
                return;
        }
    }

    @Override // ha.s
    public final w d() {
        switch (this.P) {
            case 0:
                return this.Q;
            default:
                return this.Q;
        }
    }

    @Override // ha.s, java.io.Flushable
    public final void flush() {
        switch (this.P) {
            case 0:
                c cVar = (c) this.R;
                t tVar = this.Q;
                tVar.h();
                try {
                    cVar.flush();
                    if (!tVar.i()) {
                        return;
                    } else {
                        throw tVar.k(null);
                    }
                } catch (IOException e) {
                    if (!tVar.i()) {
                        throw e;
                    }
                    throw tVar.k(e);
                } finally {
                    tVar.i();
                }
            default:
                ((OutputStream) this.R).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.P) {
            case 0:
                return "AsyncTimeout.sink(" + ((c) this.R) + ')';
            default:
                return "sink(" + ((OutputStream) this.R) + ')';
        }
    }

    @Override // ha.s
    public final void w(f fVar, long j7) {
        switch (this.P) {
            case 0:
                f2.g.o(fVar.Q, 0L, j7);
                long j9 = j7;
                while (true) {
                    long j10 = 0;
                    if (j9 > 0) {
                        p pVar = fVar.P;
                        s8.j.c(pVar);
                        while (true) {
                            if (j10 < 65536) {
                                j10 += pVar.f4516c - pVar.f4515b;
                                if (j10 >= j9) {
                                    j10 = j9;
                                } else {
                                    pVar = pVar.f4518f;
                                    s8.j.c(pVar);
                                }
                            }
                        }
                        c cVar = (c) this.R;
                        t tVar = this.Q;
                        tVar.h();
                        try {
                            try {
                                cVar.w(fVar, j10);
                                if (!tVar.i()) {
                                    j9 -= j10;
                                } else {
                                    throw tVar.k(null);
                                }
                            } catch (IOException e) {
                                if (!tVar.i()) {
                                    throw e;
                                }
                                throw tVar.k(e);
                            }
                        } catch (Throwable th) {
                            tVar.i();
                            throw th;
                        }
                    } else {
                        return;
                    }
                }
            default:
                f2.g.o(fVar.Q, 0L, j7);
                while (j7 > 0) {
                    this.Q.f();
                    p pVar2 = fVar.P;
                    s8.j.c(pVar2);
                    int min = (int) Math.min(j7, pVar2.f4516c - pVar2.f4515b);
                    ((OutputStream) this.R).write(pVar2.f4514a, pVar2.f4515b, min);
                    int i10 = pVar2.f4515b + min;
                    pVar2.f4515b = i10;
                    long j11 = min;
                    j7 -= j11;
                    fVar.Q -= j11;
                    if (i10 == pVar2.f4516c) {
                        fVar.P = pVar2.a();
                        q.a(pVar2);
                    }
                }
                return;
        }
    }

    public c(t tVar, c cVar) {
        this.Q = tVar;
        this.R = cVar;
    }
}
