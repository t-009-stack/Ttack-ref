package p3;

import android.view.KeyEvent;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends q implements e {

    /* renamed from: d0, reason: collision with root package name */
    public r8.c f7572d0;

    /* renamed from: e0, reason: collision with root package name */
    public r8.c f7573e0;

    @Override // p3.e
    public final boolean T(KeyEvent keyEvent) {
        r8.c cVar = this.f7572d0;
        if (cVar != null) {
            return ((Boolean) cVar.g(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p3.e
    public final boolean h(KeyEvent keyEvent) {
        r8.c cVar = this.f7573e0;
        if (cVar != null) {
            return ((Boolean) cVar.g(new b(keyEvent))).booleanValue();
        }
        return false;
    }
}
