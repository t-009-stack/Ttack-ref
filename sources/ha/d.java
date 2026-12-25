package ha;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements u {
    public final /* synthetic */ int P;
    public final Object Q;
    public final Object R;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.P) {
            case 0:
                t tVar = (t) this.Q;
                d dVar = (d) this.R;
                tVar.h();
                try {
                    dVar.close();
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
                ((InputStream) this.Q).close();
                return;
        }
    }

    @Override // ha.u
    public final w d() {
        switch (this.P) {
            case 0:
                return (t) this.Q;
            default:
                return (w) this.R;
        }
    }

    @Override // ha.u
    public final long s(f fVar, long j7) {
        switch (this.P) {
            case 0:
                s8.j.f("sink", fVar);
                t tVar = (t) this.Q;
                d dVar = (d) this.R;
                tVar.h();
                try {
                    long s10 = dVar.s(fVar, 8192L);
                    if (!tVar.i()) {
                        return s10;
                    }
                    throw tVar.k(null);
                } catch (IOException e) {
                    if (!tVar.i()) {
                        throw e;
                    }
                    throw tVar.k(e);
                } finally {
                    tVar.i();
                }
            default:
                s8.j.f("sink", fVar);
                try {
                    ((w) this.R).f();
                    p p5 = fVar.p(1);
                    int read = ((InputStream) this.Q).read(p5.f4514a, p5.f4516c, (int) Math.min(8192L, 8192 - p5.f4516c));
                    if (read == -1) {
                        if (p5.f4515b == p5.f4516c) {
                            fVar.P = p5.a();
                            q.a(p5);
                        }
                        return -1L;
                    }
                    p5.f4516c += read;
                    long j9 = read;
                    fVar.Q += j9;
                    return j9;
                } catch (AssertionError e10) {
                    if (f2.a.B(e10)) {
                        throw new IOException(e10);
                    }
                    throw e10;
                }
        }
    }

    public final String toString() {
        switch (this.P) {
            case 0:
                return "AsyncTimeout.source(" + ((d) this.R) + ')';
            default:
                return "source(" + ((InputStream) this.Q) + ')';
        }
    }
}
