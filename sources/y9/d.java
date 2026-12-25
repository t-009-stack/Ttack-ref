package y9;

import ha.u;
import ha.w;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements u {
    public final u P;
    public final long Q;
    public long R;
    public boolean S;
    public boolean T;
    public boolean U;
    public final /* synthetic */ g2.g V;

    public d(g2.g gVar, u uVar, long j7) {
        s8.j.f("delegate", uVar);
        this.V = gVar;
        this.P = uVar;
        this.Q = j7;
        this.S = true;
        if (j7 == 0) {
            e(null);
        }
    }

    public final void c() {
        this.P.close();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.U) {
            return;
        }
        this.U = true;
        try {
            c();
            e(null);
        } catch (IOException e) {
            throw e(e);
        }
    }

    @Override // ha.u
    public final w d() {
        return this.P.d();
    }

    public final IOException e(IOException iOException) {
        if (this.T) {
            return iOException;
        }
        this.T = true;
        if (iOException == null && this.S) {
            this.S = false;
        }
        return this.V.a(true, false, iOException);
    }

    @Override // ha.u
    public final long s(ha.f fVar, long j7) {
        s8.j.f("sink", fVar);
        if (!this.U) {
            try {
                long s10 = this.P.s(fVar, 8192L);
                if (this.S) {
                    this.S = false;
                }
                if (s10 == -1) {
                    e(null);
                    return -1L;
                }
                long j9 = this.R + s10;
                long j10 = this.Q;
                if (j10 != -1 && j9 > j10) {
                    throw new ProtocolException("expected " + j10 + " bytes but received " + j9);
                }
                this.R = j9;
                if (j9 == j10) {
                    e(null);
                }
                return s10;
            } catch (IOException e) {
                throw e(e);
            }
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        return d.class.getSimpleName() + '(' + this.P + ')';
    }
}
