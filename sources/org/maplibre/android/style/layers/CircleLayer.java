package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class CircleLayer extends Layer {
    @a
    public CircleLayer(long j7) {
        super(j7);
    }

    @a
    private native Object nativeGetCircleBlur();

    @a
    private native TransitionOptions nativeGetCircleBlurTransition();

    @a
    private native Object nativeGetCircleColor();

    @a
    private native TransitionOptions nativeGetCircleColorTransition();

    @a
    private native Object nativeGetCircleOpacity();

    @a
    private native TransitionOptions nativeGetCircleOpacityTransition();

    @a
    private native Object nativeGetCirclePitchAlignment();

    @a
    private native Object nativeGetCirclePitchScale();

    @a
    private native Object nativeGetCircleRadius();

    @a
    private native TransitionOptions nativeGetCircleRadiusTransition();

    @a
    private native Object nativeGetCircleSortKey();

    @a
    private native Object nativeGetCircleStrokeColor();

    @a
    private native TransitionOptions nativeGetCircleStrokeColorTransition();

    @a
    private native Object nativeGetCircleStrokeOpacity();

    @a
    private native TransitionOptions nativeGetCircleStrokeOpacityTransition();

    @a
    private native Object nativeGetCircleStrokeWidth();

    @a
    private native TransitionOptions nativeGetCircleStrokeWidthTransition();

    @a
    private native Object nativeGetCircleTranslate();

    @a
    private native Object nativeGetCircleTranslateAnchor();

    @a
    private native TransitionOptions nativeGetCircleTranslateTransition();

    @a
    private native void nativeSetCircleBlurTransition(long j7, long j9);

    @a
    private native void nativeSetCircleColorTransition(long j7, long j9);

    @a
    private native void nativeSetCircleOpacityTransition(long j7, long j9);

    @a
    private native void nativeSetCircleRadiusTransition(long j7, long j9);

    @a
    private native void nativeSetCircleStrokeColorTransition(long j7, long j9);

    @a
    private native void nativeSetCircleStrokeOpacityTransition(long j7, long j9);

    @a
    private native void nativeSetCircleStrokeWidthTransition(long j7, long j9);

    @a
    private native void nativeSetCircleTranslateTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @a
    public native void finalize() throws Throwable;

    @a
    public native void initialize(String str, String str2);

    public CircleLayer(String str) {
        initialize(str, "mapbox-location-source");
    }
}
