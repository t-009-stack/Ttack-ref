package org.maplibre.android.style.sources;

import h.a;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.FeatureCollection;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class CustomGeometrySource extends Source {
    static {
        new AtomicInteger();
    }

    @a
    private final void cancelTile(int i10, int i11, int i12) {
        throw null;
    }

    @a
    private final void fetchTile(int i10, int i11, int i12) {
        new AtomicBoolean(false);
        new WeakReference(this);
        throw null;
    }

    @a
    private final native void initialize(String str, Object obj);

    @a
    private final boolean isCancelled(int i10, int i11, int i12) {
        throw null;
    }

    @a
    private final native void nativeInvalidateBounds(LatLngBounds latLngBounds);

    @a
    private final native void nativeInvalidateTile(int i10, int i11, int i12);

    @a
    private final native void nativeSetTileData(int i10, int i11, int i12, FeatureCollection featureCollection);

    @a
    private final native Feature[] querySourceFeatures(Object[] objArr);

    @a
    private final void releaseThreads() {
        throw null;
    }

    @a
    private final void startThreads() {
        throw null;
    }

    @a
    public final native void finalize() throws Throwable;
}
