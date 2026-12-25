package ha;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements u {
    public final o P;
    public final Inflater Q;
    public int R;
    public boolean S;

    public l(o oVar, Inflater inflater) {
        this.P = oVar;
        this.Q = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.S) {
            return;
        }
        this.Q.end();
        this.S = true;
        this.P.close();
    }

    @Override // ha.u
    public final w d() {
        return this.P.P.d();
    }

    @Override // ha.u
    public final long s(f fVar, long j7) {
        long j9;
        Inflater inflater = this.Q;
        s8.j.f("sink", fVar);
        while (!this.S) {
            try {
                p p5 = fVar.p(1);
                int min = (int) Math.min(8192L, 8192 - p5.f4516c);
                boolean needsInput = inflater.needsInput();
                o oVar = this.P;
                if (needsInput && !oVar.c()) {
                    p pVar = oVar.Q.P;
                    s8.j.c(pVar);
                    int i10 = pVar.f4516c;
                    int i11 = pVar.f4515b;
                    int i12 = i10 - i11;
                    this.R = i12;
                    inflater.setInput(pVar.f4514a, i11, i12);
                }
                int inflate = inflater.inflate(p5.f4514a, p5.f4516c, min);
                int i13 = this.R;
                if (i13 != 0) {
                    int remaining = i13 - inflater.getRemaining();
                    this.R -= remaining;
                    oVar.skip(remaining);
                }
                if (inflate > 0) {
                    p5.f4516c += inflate;
                    j9 = inflate;
                    fVar.Q += j9;
                } else {
                    if (p5.f4515b == p5.f4516c) {
                        fVar.P = p5.a();
                        q.a(p5);
                    }
                    j9 = 0;
                }
                if (j9 > 0) {
                    return j9;
                }
                if (!inflater.finished() && !inflater.needsDictionary()) {
                    if (oVar.c()) {
                        throw new EOFException("source exhausted prematurely");
                    }
                } else {
                    return -1L;
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        throw new IllegalStateException("closed");
    }
}
