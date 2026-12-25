package org.maplibre.android.style.sources;

import android.graphics.Bitmap;
import h.a;
import org.maplibre.android.geometry.LatLngQuad;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ImageSource extends Source {
    @a
    public ImageSource(long j7) {
        super(j7);
    }

    @a
    public final native void finalize() throws Throwable;

    @a
    public final native void initialize(String str, LatLngQuad latLngQuad);

    @a
    public final native String nativeGetUrl();

    @a
    public final native void nativeSetCoordinates(LatLngQuad latLngQuad);

    @a
    public final native void nativeSetImage(Bitmap bitmap);

    @a
    public final native void nativeSetUrl(String str);
}
