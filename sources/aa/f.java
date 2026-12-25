package aa;

import ha.j;
import ha.s;
import ha.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements s {
    public final j P;
    public boolean Q;
    public final /* synthetic */ h R;

    public f(h hVar) {
        this.R = hVar;
        this.P = new j(hVar.f281d.d());
    }

    @Override // ha.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        j jVar = this.P;
        w wVar = jVar.e;
        jVar.e = w.f4524d;
        wVar.a();
        wVar.b();
        this.R.e = 3;
    }

    @Override // ha.s
    public final w d() {
        return this.P;
    }

    @Override // ha.s, java.io.Flushable
    public final void flush() {
        if (this.Q) {
            return;
        }
        this.R.f281d.flush();
    }

    @Override // ha.s
    public final void w(ha.f fVar, long j7) {
        if (!this.Q) {
            v9.b.c(fVar.Q, 0L, j7);
            this.R.f281d.w(fVar, j7);
            return;
        }
        throw new IllegalStateException("closed");
    }
}
