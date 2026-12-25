package aa;

import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends b {
    public boolean S;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Q) {
            return;
        }
        if (!this.S) {
            c();
        }
        this.Q = true;
    }

    @Override // aa.b, ha.u
    public final long s(ha.f fVar, long j7) {
        j.f("sink", fVar);
        if (!this.Q) {
            if (this.S) {
                return -1L;
            }
            long s10 = super.s(fVar, 8192L);
            if (s10 == -1) {
                this.S = true;
                c();
                return -1L;
            }
            return s10;
        }
        throw new IllegalStateException("closed");
    }
}
