package org.maplibre.android.style.sources;

import h.a;
import org.maplibre.geojson.Feature;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class VectorSource extends Source {
    @a
    public VectorSource(long j7) {
        super(j7);
    }

    @a
    private final native Feature[] querySourceFeatures(String[] strArr, Object[] objArr);

    @a
    public final native void finalize() throws Throwable;

    @a
    public final native void initialize(String str, Object obj);

    @a
    public final native String nativeGetUrl();
}
