package org.maplibre.android.maps;

import android.graphics.PointF;
import org.maplibre.android.geometry.LatLng;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7373a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7374b;

    public /* synthetic */ h0(g0 g0Var, Object obj) {
        this.f7374b = g0Var;
        this.f7373a = obj;
    }

    public LatLng a(PointF pointF) {
        return ((NativeMapView) ((g0) this.f7374b)).z(pointF);
    }

    public float b() {
        return ((f0) this.f7373a).getHeight();
    }

    public double c(double d10) {
        return ((NativeMapView) ((g0) this.f7374b)).r(d10);
    }

    public float d() {
        return ((f0) this.f7373a).getWidth();
    }

    public PointF e(LatLng latLng) {
        return ((NativeMapView) ((g0) this.f7374b)).B(latLng);
    }

    public h0(f0 f0Var, d dVar) {
        this.f7373a = f0Var;
        this.f7374b = dVar;
    }
}
