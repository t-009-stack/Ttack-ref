package aa;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends b {
    public long S;
    public final /* synthetic */ h T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, long j7) {
        super(hVar);
        this.T = hVar;
        this.S = j7;
        if (j7 == 0) {
            c();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z3;
        if (this.Q) {
            return;
        }
        if (this.S != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = v9.b.f9108a;
            j.f("timeUnit", timeUnit);
            try {
                z3 = v9.b.s(this, 100);
            } catch (IOException unused) {
                z3 = false;
            }
            if (!z3) {
                this.T.f279b.k();
                c();
            }
        }
        this.Q = true;
    }

    @Override // aa.b, ha.u
    public final long s(ha.f fVar, long j7) {
        j.f("sink", fVar);
        if (!this.Q) {
            long j9 = this.S;
            if (j9 == 0) {
                return -1L;
            }
            long s10 = super.s(fVar, Math.min(j9, 8192L));
            if (s10 != -1) {
                long j10 = this.S - s10;
                this.S = j10;
                if (j10 == 0) {
                    c();
                }
                return s10;
            }
            this.T.f279b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            c();
            throw protocolException;
        }
        throw new IllegalStateException("closed");
    }
}
