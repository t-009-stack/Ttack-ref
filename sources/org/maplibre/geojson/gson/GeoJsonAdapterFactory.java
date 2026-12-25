package org.maplibre.geojson.gson;

import h.a;
import org.maplibre.geojson.BoundingBox;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.FeatureCollection;
import org.maplibre.geojson.GeometryCollection;
import org.maplibre.geojson.LineString;
import org.maplibre.geojson.MultiLineString;
import org.maplibre.geojson.MultiPoint;
import org.maplibre.geojson.MultiPolygon;
import org.maplibre.geojson.Point;
import org.maplibre.geojson.Polygon;
import r6.l;
import r6.u;
import r6.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class GeoJsonAdapterFactory implements v {

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static final class GeoJsonAdapterFactoryIml extends GeoJsonAdapterFactory {
        @Override // org.maplibre.geojson.gson.GeoJsonAdapterFactory, r6.v
        public <T> u create(l lVar, y6.a aVar) {
            Class cls = aVar.f9927a;
            if (BoundingBox.class.isAssignableFrom(cls)) {
                return BoundingBox.typeAdapter(lVar);
            }
            if (Feature.class.isAssignableFrom(cls)) {
                return Feature.typeAdapter(lVar);
            }
            if (FeatureCollection.class.isAssignableFrom(cls)) {
                return FeatureCollection.typeAdapter(lVar);
            }
            if (GeometryCollection.class.isAssignableFrom(cls)) {
                return GeometryCollection.typeAdapter(lVar);
            }
            if (LineString.class.isAssignableFrom(cls)) {
                return LineString.typeAdapter(lVar);
            }
            if (MultiLineString.class.isAssignableFrom(cls)) {
                return MultiLineString.typeAdapter(lVar);
            }
            if (MultiPoint.class.isAssignableFrom(cls)) {
                return MultiPoint.typeAdapter(lVar);
            }
            if (MultiPolygon.class.isAssignableFrom(cls)) {
                return MultiPolygon.typeAdapter(lVar);
            }
            if (Polygon.class.isAssignableFrom(cls)) {
                return Polygon.typeAdapter(lVar);
            }
            if (Point.class.isAssignableFrom(cls)) {
                return Point.typeAdapter(lVar);
            }
            return null;
        }
    }

    public static v create() {
        return new GeoJsonAdapterFactoryIml();
    }

    @Override // r6.v
    public abstract /* synthetic */ u create(l lVar, y6.a aVar);
}
