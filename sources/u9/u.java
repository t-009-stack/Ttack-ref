package u9;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements Closeable {
    public final /* synthetic */ int P;
    public final long Q;
    public final ha.h R;

    public /* synthetic */ u(long j7, ha.h hVar, int i10) {
        this.P = i10;
        this.Q = j7;
        this.R = hVar;
    }

    public final byte[] c() {
        long e = e();
        if (e <= 2147483647L) {
            ha.h g5 = g();
            try {
                byte[] r4 = g5.r();
                g5.close();
                int length = r4.length;
                if (e != -1 && e != length) {
                    throw new IOException("Content-Length (" + e + ") and stream length (" + length + ") disagree");
                }
                return r4;
            } finally {
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        v9.b.d(g());
    }

    public final long e() {
        switch (this.P) {
            case 0:
                return this.Q;
            default:
                return this.Q;
        }
    }

    public final ha.h g() {
        switch (this.P) {
            case 0:
                return (ha.f) this.R;
            default:
                return (ha.o) this.R;
        }
    }
}
