package l1;

import d2.y0;
import j1.g2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends n1.m {

    /* renamed from: b */
    public final d2.h f6005b = new d2.h();

    public i(r8.c cVar) {
        cVar.g(this);
    }

    public static void p(i iVar, Object obj, s2.d dVar, int i10) {
        h hVar = null;
        if ((i10 & 1) != 0) {
            obj = null;
        }
        d2.h hVar2 = iVar.f6005b;
        if (obj != null) {
            hVar = new h(0, obj);
        }
        hVar2.a(1, new g(hVar, new g2(2), new s2.d(new y0(1, dVar), true, -857469575)));
    }

    public static /* synthetic */ void r(i iVar, int i10, s2.d dVar) {
        iVar.q(i10, null, r.P, dVar);
    }

    @Override // n1.m
    public final d2.h k() {
        return this.f6005b;
    }

    public final void q(int i10, r8.c cVar, r8.c cVar2, s2.d dVar) {
        this.f6005b.a(i10, new g(cVar, cVar2, dVar));
    }
}
