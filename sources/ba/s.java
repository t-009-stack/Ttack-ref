package ba;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s implements ha.u {
    public final ha.h P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;

    public s(ha.h hVar) {
        s8.j.f("source", hVar);
        this.P = hVar;
    }

    @Override // ha.u
    public final ha.w d() {
        return this.P.d();
    }

    @Override // ha.u
    public final long s(ha.f fVar, long j7) {
        int i10;
        int readInt;
        s8.j.f("sink", fVar);
        do {
            int i11 = this.T;
            ha.h hVar = this.P;
            if (i11 == 0) {
                hVar.skip(this.U);
                this.U = 0;
                if ((this.R & 4) == 0) {
                    i10 = this.S;
                    int r4 = v9.b.r(hVar);
                    this.T = r4;
                    this.Q = r4;
                    int readByte = hVar.readByte() & 255;
                    this.R = hVar.readByte() & 255;
                    Logger logger = t.S;
                    if (logger.isLoggable(Level.FINE)) {
                        ha.i iVar = f.f1095a;
                        logger.fine(f.a(true, this.S, this.Q, readByte, this.R));
                    }
                    readInt = hVar.readInt() & Integer.MAX_VALUE;
                    this.S = readInt;
                    if (readByte != 9) {
                        throw new IOException(readByte + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long s10 = hVar.s(fVar, Math.min(8192L, i11));
                if (s10 != -1) {
                    this.T -= (int) s10;
                    return s10;
                }
            }
            return -1L;
        } while (readInt == i10);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
