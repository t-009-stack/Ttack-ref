package org.maplibre.android.location;

import android.animation.TypeEvaluator;
import org.maplibre.android.geometry.LatLng;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f7149a = new LatLng();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f10, Object obj, Object obj2) {
        LatLng latLng = (LatLng) obj;
        LatLng latLng2 = (LatLng) obj2;
        double b10 = latLng.b();
        double b11 = latLng2.b() - latLng.b();
        double d10 = f10;
        LatLng latLng3 = this.f7149a;
        latLng3.d((b11 * d10) + b10);
        latLng3.e(((latLng2.c() - latLng.c()) * d10) + latLng.c());
        return latLng3;
    }
}
