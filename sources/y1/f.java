package y1;

import v3.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements z1.e {
    public final long P;
    public final /* synthetic */ g Q;

    public f(g gVar, long j7) {
        this.Q = gVar;
        this.P = j7;
    }

    @Override // z1.e
    public final e3.c N(u uVar) {
        return g0.d.a(u(uVar), 0L);
    }

    @Override // z1.e
    public final long u(u uVar) {
        u uVar2 = (u) this.Q.f9632g0.getValue();
        if (uVar2 != null) {
            return uVar.t(uVar2, this.P);
        }
        i1.b.d("Tried to open context menu before the anchor was placed.");
        throw new RuntimeException();
    }

    @Override // z1.e
    public final v1.c v0() {
        return h.b(this.Q);
    }
}
