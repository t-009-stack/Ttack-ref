package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class FillLayer extends Layer {
    @a
    public FillLayer(long j7) {
        super(j7);
    }

    @a
    private native Object nativeGetFillAntialias();

    @a
    private native Object nativeGetFillColor();

    @a
    private native TransitionOptions nativeGetFillColorTransition();

    @a
    private native Object nativeGetFillOpacity();

    @a
    private native TransitionOptions nativeGetFillOpacityTransition();

    @a
    private native Object nativeGetFillOutlineColor();

    @a
    private native TransitionOptions nativeGetFillOutlineColorTransition();

    @a
    private native Object nativeGetFillPattern();

    @a
    private native TransitionOptions nativeGetFillPatternTransition();

    @a
    private native Object nativeGetFillSortKey();

    @a
    private native Object nativeGetFillTranslate();

    @a
    private native Object nativeGetFillTranslateAnchor();

    @a
    private native TransitionOptions nativeGetFillTranslateTransition();

    @a
    private native void nativeSetFillColorTransition(long j7, long j9);

    @a
    private native void nativeSetFillOpacityTransition(long j7, long j9);

    @a
    private native void nativeSetFillOutlineColorTransition(long j7, long j9);

    @a
    private native void nativeSetFillPatternTransition(long j7, long j9);

    @a
    private native void nativeSetFillTranslateTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @a
    public native void finalize() throws Throwable;

    @a
    public native void initialize(String str, String str2);
}
