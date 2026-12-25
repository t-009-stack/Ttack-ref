package org.maplibre.geojson.gson;

import h.a;
import org.maplibre.geojson.Geometry;
import org.maplibre.geojson.GeometryAdapterFactory;
import r6.m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class GeometryGeoJson {
    public static Geometry fromJson(String str) {
        m mVar = new m();
        mVar.c(GeoJsonAdapterFactory.create());
        mVar.c(GeometryAdapterFactory.create());
        return (Geometry) mVar.a().b(Geometry.class, str);
    }
}
