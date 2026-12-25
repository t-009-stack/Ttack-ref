package org.maplibre.android.location;

import java.util.Iterator;
import org.maplibre.geojson.Feature;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f7200a;

    public q(u uVar) {
        this.f7200a = uVar;
    }

    public final void a(boolean z3) {
        u uVar = this.f7200a;
        z zVar = uVar.f7210h;
        zVar.f7299g = z3;
        cc.a aVar = zVar.f7301i;
        int i10 = zVar.f7294a;
        ((Feature) aVar.f1403d).addBooleanProperty("mapbox-property-location-stale", Boolean.valueOf(z3));
        aVar.z();
        if (i10 != 8) {
            aVar.D("mapbox-location-accuracy-layer", !z3);
        }
        Iterator it = uVar.f7221s.iterator();
        while (it.hasNext()) {
            ((q) it.next()).a(z3);
        }
    }
}
