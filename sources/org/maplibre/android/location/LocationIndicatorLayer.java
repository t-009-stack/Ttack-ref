package org.maplibre.android.location;

import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.layers.TransitionOptions;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
class LocationIndicatorLayer extends Layer {
    @h.a
    public LocationIndicatorLayer(long j7) {
        super(j7);
    }

    @h.a
    private native Object nativeGetAccuracyRadius();

    @h.a
    private native Object nativeGetAccuracyRadiusBorderColor();

    @h.a
    private native TransitionOptions nativeGetAccuracyRadiusBorderColorTransition();

    @h.a
    private native Object nativeGetAccuracyRadiusColor();

    @h.a
    private native TransitionOptions nativeGetAccuracyRadiusColorTransition();

    @h.a
    private native TransitionOptions nativeGetAccuracyRadiusTransition();

    @h.a
    private native Object nativeGetBearing();

    @h.a
    private native Object nativeGetBearingImage();

    @h.a
    private native Object nativeGetBearingImageSize();

    @h.a
    private native TransitionOptions nativeGetBearingImageSizeTransition();

    @h.a
    private native TransitionOptions nativeGetBearingTransition();

    @h.a
    private native Object nativeGetImageTiltDisplacement();

    @h.a
    private native Object nativeGetLocation();

    @h.a
    private native TransitionOptions nativeGetLocationTransition();

    @h.a
    private native Object nativeGetPerspectiveCompensation();

    @h.a
    private native Object nativeGetShadowImage();

    @h.a
    private native Object nativeGetShadowImageSize();

    @h.a
    private native TransitionOptions nativeGetShadowImageSizeTransition();

    @h.a
    private native Object nativeGetTopImage();

    @h.a
    private native Object nativeGetTopImageSize();

    @h.a
    private native TransitionOptions nativeGetTopImageSizeTransition();

    @h.a
    private native void nativeSetAccuracyRadiusBorderColorTransition(long j7, long j9);

    @h.a
    private native void nativeSetAccuracyRadiusColorTransition(long j7, long j9);

    @h.a
    private native void nativeSetAccuracyRadiusTransition(long j7, long j9);

    @h.a
    private native void nativeSetBearingImageSizeTransition(long j7, long j9);

    @h.a
    private native void nativeSetBearingTransition(long j7, long j9);

    @h.a
    private native void nativeSetLocationTransition(long j7, long j9);

    @h.a
    private native void nativeSetShadowImageSizeTransition(long j7, long j9);

    @h.a
    private native void nativeSetTopImageSizeTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @h.a
    public native void finalize() throws Throwable;

    @h.a
    public native void initialize(String str);
}
