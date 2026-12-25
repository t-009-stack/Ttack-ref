package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class BackgroundLayer extends Layer {
    @a
    public BackgroundLayer(long j7) {
        super(j7);
    }

    @a
    private native Object nativeGetBackgroundColor();

    @a
    private native TransitionOptions nativeGetBackgroundColorTransition();

    @a
    private native Object nativeGetBackgroundOpacity();

    @a
    private native TransitionOptions nativeGetBackgroundOpacityTransition();

    @a
    private native Object nativeGetBackgroundPattern();

    @a
    private native TransitionOptions nativeGetBackgroundPatternTransition();

    @a
    private native void nativeSetBackgroundColorTransition(long j7, long j9);

    @a
    private native void nativeSetBackgroundOpacityTransition(long j7, long j9);

    @a
    private native void nativeSetBackgroundPatternTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @a
    public native void finalize() throws Throwable;

    @a
    public native void initialize(String str);
}
