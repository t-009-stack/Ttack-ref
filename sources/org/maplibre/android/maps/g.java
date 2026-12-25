package org.maplibre.android.maps;

import java.util.Iterator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f7372a;

    public g(n nVar) {
        this.f7372a = nVar;
    }

    public final void a(gb.d dVar, float f10, float f11) {
        if (!Float.isNaN(f10) && !Float.isNaN(f11)) {
            if (f10 != 0.0f || f11 != 0.0f) {
                n nVar = this.f7372a;
                nVar.e.c(1);
                if (!nVar.f7406c.f7437o) {
                    f10 = 0.0f;
                }
                nVar.f7404a.h(-f10, -f11, 0L);
                Iterator it = nVar.f7411i.iterator();
                while (it.hasNext()) {
                    org.maplibre.android.location.h hVar = (org.maplibre.android.location.h) it.next();
                    org.maplibre.android.location.l lVar = hVar.f7175b;
                    if (hVar.f7174a) {
                        if (dVar.f3982q) {
                            dVar.f3983r = true;
                        }
                    } else if (lVar.d() || org.maplibre.android.location.l.a(lVar)) {
                        lVar.e(8, null, 750L, null, null, null);
                        if (dVar.f3982q) {
                            dVar.f3983r = true;
                        }
                    }
                }
                return;
            }
            return;
        }
        Logger.e("MapGestureDetector", "Could not call onMove with parameters " + f10 + "," + f11);
    }
}
