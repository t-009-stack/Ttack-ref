package org.maplibre.android.location;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.maplibre.android.geometry.LatLng;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p implements org.maplibre.android.maps.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f7199a;

    public p(u uVar) {
        this.f7199a = uVar;
    }

    @Override // org.maplibre.android.maps.u
    public final boolean a(LatLng latLng) {
        u uVar = this.f7199a;
        CopyOnWriteArrayList copyOnWriteArrayList = uVar.f7223u;
        if (!copyOnWriteArrayList.isEmpty()) {
            org.maplibre.android.maps.v vVar = uVar.f7210h.f7295b;
            if (!vVar.h(vVar.f7458c.e(latLng), "mapbox-location-background-layer", "mapbox-location-foreground-layer", "mapbox-location-bearing-layer").isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                if (!it.hasNext()) {
                    return true;
                }
                throw a1.a.k(it);
            }
            return false;
        }
        return false;
    }
}
