package y9;

import ha.s;
import ha.w;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements s {
    public final s P;
    public final long Q;
    public boolean R;
    public long S;
    public boolean T;
    public final /* synthetic */ g2.g U;

    public c(g2.g gVar, s sVar, long j7) {
        s8.j.f("delegate", sVar);
        this.U = gVar;
        this.P = sVar;
        this.Q = j7;
    }

    public final void c() {
        this.P.close();
    }

    @Override // ha.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.T) {
            return;
        }
        this.T = true;
        long j7 = this.Q;
        if (j7 != -1 && this.S != j7) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            c();
            e(null);
        } catch (IOException e) {
            throw e(e);
        }
    }

    @Override // ha.s
    public final w d() {
        return this.P.d();
    }

    public final IOException e(IOException iOException) {
        if (this.R) {
            return iOException;
        }
        this.R = true;
        return this.U.a(false, true, iOException);
    }

    @Override // ha.s, java.io.Flushable
    public final void flush() {
        try {
            g();
        } catch (IOException e) {
            throw e(e);
        }
    }

    public final void g() {
        this.P.flush();
    }

    public final String toString() {
        return c.class.getSimpleName() + '(' + this.P + ')';
    }

    @Override // ha.s
    public final void w(ha.f fVar, long j7) {
        if (!this.T) {
            long j9 = this.Q;
            if (j9 != -1 && this.S + j7 > j9) {
                throw new ProtocolException("expected " + j9 + " bytes but received " + (this.S + j7));
            }
            try {
                this.P.w(fVar, j7);
                this.S += j7;
                return;
            } catch (IOException e) {
                throw e(e);
            }
        }
        throw new IllegalStateException("closed");
    }
}
