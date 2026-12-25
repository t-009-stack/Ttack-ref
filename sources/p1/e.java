package p1;

import s8.j;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends q {

    /* renamed from: d0, reason: collision with root package name */
    public c f7537d0;

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // y2.q
    public final void G0() {
        c cVar = this.f7537d0;
        if (cVar != null) {
            cVar.f7536a.j(this);
        }
        if (cVar != null) {
            cVar.f7536a.b(this);
        }
        this.f7537d0 = cVar;
    }

    @Override // y2.q
    public final void H0() {
        c cVar = this.f7537d0;
        if (cVar != null) {
            j.d("null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", cVar);
            cVar.f7536a.j(this);
        }
    }
}
