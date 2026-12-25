package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class RasterLayer extends Layer {
    @a
    public RasterLayer(long j7) {
        super(j7);
    }

    @a
    private native Object nativeGetRasterBrightnessMax();

    @a
    private native TransitionOptions nativeGetRasterBrightnessMaxTransition();

    @a
    private native Object nativeGetRasterBrightnessMin();

    @a
    private native TransitionOptions nativeGetRasterBrightnessMinTransition();

    @a
    private native Object nativeGetRasterContrast();

    @a
    private native TransitionOptions nativeGetRasterContrastTransition();

    @a
    private native Object nativeGetRasterFadeDuration();

    @a
    private native Object nativeGetRasterHueRotate();

    @a
    private native TransitionOptions nativeGetRasterHueRotateTransition();

    @a
    private native Object nativeGetRasterOpacity();

    @a
    private native TransitionOptions nativeGetRasterOpacityTransition();

    @a
    private native Object nativeGetRasterResampling();

    @a
    private native Object nativeGetRasterSaturation();

    @a
    private native TransitionOptions nativeGetRasterSaturationTransition();

    @a
    private native void nativeSetRasterBrightnessMaxTransition(long j7, long j9);

    @a
    private native void nativeSetRasterBrightnessMinTransition(long j7, long j9);

    @a
    private native void nativeSetRasterContrastTransition(long j7, long j9);

    @a
    private native void nativeSetRasterHueRotateTransition(long j7, long j9);

    @a
    private native void nativeSetRasterOpacityTransition(long j7, long j9);

    @a
    private native void nativeSetRasterSaturationTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @a
    public native void finalize() throws Throwable;

    @a
    public native void initialize(String str, String str2);
}
