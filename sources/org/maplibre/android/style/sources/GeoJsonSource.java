package org.maplibre.android.style.sources;

import h.a;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.FeatureCollection;
import org.maplibre.geojson.Geometry;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class GeoJsonSource extends Source {
    @a
    public GeoJsonSource(long j7) {
        super(j7);
    }

    @a
    private final native Feature[] nativeGetClusterChildren(Feature feature);

    @a
    private final native int nativeGetClusterExpansionZoom(Feature feature);

    @a
    private final native Feature[] nativeGetClusterLeaves(Feature feature, long j7, long j9);

    @a
    private final native boolean nativeIsUpdateSynchronous();

    @a
    private final native void nativeSetFeature(Feature feature);

    @a
    private final native void nativeSetFeatureCollection(FeatureCollection featureCollection);

    @a
    private final native void nativeSetGeoJsonString(String str);

    @a
    private final native void nativeSetGeometry(Geometry geometry);

    @a
    private final native void nativeSetOverrideSynchronousUpdate(boolean z3);

    @a
    private final native Feature[] querySourceFeatures(Object[] objArr);

    public final void a(String str) {
        j.f("json", str);
        if (this.detached) {
            return;
        }
        checkThread();
        nativeSetGeoJsonString(str);
    }

    public final void b(Feature feature) {
        if (this.detached) {
            return;
        }
        checkThread();
        nativeSetFeature(feature);
    }

    @a
    public final native void finalize() throws Throwable;

    @a
    public final native void initialize(String str, Object obj);

    @a
    public final native String nativeGetUrl();

    @a
    public final native void nativeSetUrl(String str);
}
