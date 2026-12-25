package org.maplibre.android.snapshotter;

import android.graphics.Bitmap;
import android.graphics.PointF;
import h.a;
import org.maplibre.android.geometry.LatLng;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class MapSnapshot {
    private final String[] attributions;
    private final Bitmap bitmap;
    private final boolean isShowAttribution;
    private final boolean isShowLogo;
    private final long nativePtr;

    private MapSnapshot(long j7, Bitmap bitmap, String[] strArr, boolean z3, boolean z10) {
        this.nativePtr = j7;
        this.bitmap = bitmap;
        this.attributions = strArr;
        this.isShowLogo = z3;
        this.isShowAttribution = z10;
    }

    @a
    private final native void initialize();

    @a
    public final native void finalize();

    public final String[] getAttributions() {
        return this.attributions;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final long getNativePtr() {
        return this.nativePtr;
    }

    public final boolean isShowAttribution() {
        return this.isShowAttribution;
    }

    public final boolean isShowLogo() {
        return this.isShowLogo;
    }

    @a
    public final native LatLng latLngForPixel(PointF pointF);

    @a
    public final native PointF pixelForLatLng(LatLng latLng);
}
