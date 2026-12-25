package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class HeatmapLayer extends Layer {
    @a
    public HeatmapLayer(long j7) {
        super(j7);
    }

    @a
    private native Object nativeGetHeatmapColor();

    @a
    private native Object nativeGetHeatmapIntensity();

    @a
    private native TransitionOptions nativeGetHeatmapIntensityTransition();

    @a
    private native Object nativeGetHeatmapOpacity();

    @a
    private native TransitionOptions nativeGetHeatmapOpacityTransition();

    @a
    private native Object nativeGetHeatmapRadius();

    @a
    private native TransitionOptions nativeGetHeatmapRadiusTransition();

    @a
    private native Object nativeGetHeatmapWeight();

    @a
    private native void nativeSetHeatmapIntensityTransition(long j7, long j9);

    @a
    private native void nativeSetHeatmapOpacityTransition(long j7, long j9);

    @a
    private native void nativeSetHeatmapRadiusTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @a
    public native void finalize() throws Throwable;

    @a
    public native void initialize(String str, String str2);
}
