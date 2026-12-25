package org.maplibre.geojson;

import h.a;
import org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory;
import r6.l;
import r6.u;
import r6.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class GeometryAdapterFactory implements v {
    private static v geometryTypeFactory;

    public static v create() {
        if (geometryTypeFactory == null) {
            geometryTypeFactory = RuntimeTypeAdapterFactory.of(Geometry.class, "type", true).registerSubtype(GeometryCollection.class, "GeometryCollection").registerSubtype(Point.class, "Point").registerSubtype(MultiPoint.class, "MultiPoint").registerSubtype(LineString.class, "LineString").registerSubtype(MultiLineString.class, "MultiLineString").registerSubtype(Polygon.class, "Polygon").registerSubtype(MultiPolygon.class, "MultiPolygon");
        }
        return geometryTypeFactory;
    }

    @Override // r6.v
    public abstract /* synthetic */ u create(l lVar, y6.a aVar);
}
