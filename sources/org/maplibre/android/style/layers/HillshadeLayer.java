package org.maplibre.android.style.layers;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class HillshadeLayer extends Layer {
    @a
    public HillshadeLayer(long j7) {
        super(j7);
    }

    @a
    private native Object nativeGetHillshadeAccentColor();

    @a
    private native TransitionOptions nativeGetHillshadeAccentColorTransition();

    @a
    private native Object nativeGetHillshadeExaggeration();

    @a
    private native TransitionOptions nativeGetHillshadeExaggerationTransition();

    @a
    private native Object nativeGetHillshadeHighlightColor();

    @a
    private native TransitionOptions nativeGetHillshadeHighlightColorTransition();

    @a
    private native Object nativeGetHillshadeIlluminationAltitude();

    @a
    private native Object nativeGetHillshadeIlluminationAnchor();

    @a
    private native Object nativeGetHillshadeIlluminationDirection();

    @a
    private native Object nativeGetHillshadeMethod();

    @a
    private native Object nativeGetHillshadeShadowColor();

    @a
    private native TransitionOptions nativeGetHillshadeShadowColorTransition();

    @a
    private native void nativeSetHillshadeAccentColorTransition(long j7, long j9);

    @a
    private native void nativeSetHillshadeExaggerationTransition(long j7, long j9);

    @a
    private native void nativeSetHillshadeHighlightColorTransition(long j7, long j9);

    @a
    private native void nativeSetHillshadeShadowColorTransition(long j7, long j9);

    @Override // org.maplibre.android.style.layers.Layer
    @a
    public native void finalize() throws Throwable;

    @a
    public native void initialize(String str, String str2);
}
