package org.maplibre.android.location;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f7203a;

    public t(u uVar) {
        this.f7203a = uVar;
    }

    public final void a() {
        u uVar = this.f7203a;
        u.a(uVar);
        Iterator it = uVar.f7225w.iterator();
        while (it.hasNext()) {
            ((t) it.next()).a();
        }
    }
}
