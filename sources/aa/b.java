package aa;

import ha.j;
import ha.u;
import ha.w;
import java.io.IOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b implements u {
    public final j P;
    public boolean Q;
    public final /* synthetic */ h R;

    public b(h hVar) {
        this.R = hVar;
        this.P = new j(hVar.f280c.d());
    }

    public final void c() {
        h hVar = this.R;
        int i10 = hVar.e;
        if (i10 == 6) {
            return;
        }
        if (i10 == 5) {
            j jVar = this.P;
            w wVar = jVar.e;
            jVar.e = w.f4524d;
            wVar.a();
            wVar.b();
            hVar.e = 6;
            return;
        }
        throw new IllegalStateException("state: " + hVar.e);
    }

    @Override // ha.u
    public final w d() {
        return this.P;
    }

    @Override // ha.u
    public long s(ha.f fVar, long j7) {
        h hVar = this.R;
        s8.j.f("sink", fVar);
        try {
            return hVar.f280c.s(fVar, j7);
        } catch (IOException e) {
            hVar.f279b.k();
            this.c();
            throw e;
        }
    }
}
