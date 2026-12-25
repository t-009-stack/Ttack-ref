package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class FillExtrusionLayer extends Layer {
    @a
    public FillExtrusionLayer(long j7) {
        super(j7);
    }

    @a
    private native Object nativeGetFillExtrusionBase();

    @a
    private native TransitionOptions nativeGetFillExtrusionBaseTransition();

    @a
    private native Object nativeGetFillExtrusionColor();

    @a
    private native TransitionOptions nativeGetFillExtrusionColorTransition();

    @a
    private native Object nativeGetFillExtrusionHeight();

    @a
    private native TransitionOptions nativeGetFillExtrusionHeightTransition();

    @a
    private native Object nativeGetFillExtrusionOpacity();

    @a
    private native TransitionOptions nativeGetFillExtrusionOpacityTransition();

    @a
    private native Object nativeGetFillExtrusionPattern();

    @a
    private native TransitionOptions nativeGetFillExtrusionPatternTransition();

    @a
    private native Object nativeGetFillExtrusionRoundedCornerDistance();

    @a
    private native Object nativeGetFillExtrusionTranslate();

    @a
    private native Object nativeGetFillExtrusionTranslateAnchor();

    @a
    private native TransitionOptions nativeGetFillExtrusionTranslateTransition();

    @a
    private native Object nativeGetFillExtrusionVerticalGradient();

    @a
    private native void nativeSetFillExtrusionBaseTransition(long j7, long j9);

    @a
    private native void nativeSetFillExtrusionColorTransition(long j7, long j9);

    @a
    private native void nativeSetFillExtrusionHeightTransition(long j7, long j9);

    @a
    private native void nativeSetFillExtrusionOpacityTransition(long j7, long j9);

    @a
    private native void nativeSetFillExtrusionPatternTransition(long j7, long j9);

    @a
    private native void nativeSetFillExtrusionTranslateTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @a
    public native void finalize() throws Throwable;

    @a
    public native void initialize(String str, String str2);
}
