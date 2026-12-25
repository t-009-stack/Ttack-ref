package org.maplibre.android.annotations;

import ab.a;
import org.maplibre.android.geometry.LatLng;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@Deprecated
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class Marker extends a {
    public boolean Q;

    @h.a
    private String iconId;

    @h.a
    private LatLng position;

    public final LatLng a() {
        return this.position;
    }

    public final String toString() {
        return "Marker [position[" + this.position + "]]";
    }
}
