package org.maplibre.android.location;

import com.github.luben.zstd.BuildConfig;
import com.google.gson.JsonObject;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.log.Logger;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.Point;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7292a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f7293b;

    public /* synthetic */ y(z zVar, int i10) {
        this.f7292a = i10;
        this.f7293b = zVar;
    }

    @Override // org.maplibre.android.location.a0
    public final void a(Object obj) {
        Float f10;
        switch (this.f7292a) {
            case 0:
                LatLng latLng = (LatLng) obj;
                cc.a aVar = this.f7293b.f7301i;
                aVar.getClass();
                Point fromLngLat = Point.fromLngLat(latLng.c(), latLng.b());
                JsonObject properties = ((Feature) aVar.f1403d).properties();
                if (properties != null) {
                    aVar.f1403d = Feature.fromGeometry(fromLngLat, properties, "maplibre:location-component", null);
                    aVar.z();
                    return;
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f7293b.f7301i.C((Float) obj);
                return;
            case Logger.VERBOSE /* 2 */:
                Float f11 = (Float) obj;
                cc.a aVar2 = this.f7293b.f7301i;
                aVar2.getClass();
                f11.floatValue();
                ((Feature) aVar2.f1403d).addNumberProperty("mapbox-property-compass-bearing", f11);
                aVar2.z();
                return;
            case Logger.DEBUG /* 3 */:
                Float f12 = (Float) obj;
                cc.a aVar3 = this.f7293b.f7301i;
                aVar3.getClass();
                f12.floatValue();
                ((Feature) aVar3.f1403d).addNumberProperty("mapbox-property-accuracy-radius", f12);
                aVar3.z();
                return;
            default:
                Float f13 = (Float) obj;
                z zVar = this.f7293b;
                if (zVar.f7297d.f7291z0.booleanValue()) {
                    f10 = Float.valueOf(1.0f - ((f13.floatValue() / 100.0f) * 3.0f));
                } else {
                    f10 = null;
                }
                cc.a aVar4 = zVar.f7301i;
                ((Feature) aVar4.f1403d).addNumberProperty("mapbox-property-pulsing-circle-radius", Float.valueOf(f13.floatValue()));
                if (f10 != null) {
                    ((Feature) aVar4.f1403d).addNumberProperty("mapbox-property-pulsing-circle-opacity", f10);
                }
                aVar4.z();
                return;
        }
    }
}
