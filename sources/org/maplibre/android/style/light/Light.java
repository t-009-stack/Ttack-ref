package org.maplibre.android.style.light;

import f2.d;
import h.a;
import org.maplibre.android.style.layers.TransitionOptions;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class Light {

    @a
    private long nativePtr;

    @a
    public Light(long j7) {
        d.i("Mbgl-Light");
        this.nativePtr = j7;
    }

    @a
    private native String nativeGetAnchor();

    @a
    private native String nativeGetColor();

    @a
    private native TransitionOptions nativeGetColorTransition();

    @a
    private native float nativeGetIntensity();

    @a
    private native TransitionOptions nativeGetIntensityTransition();

    @a
    private native Position nativeGetPosition();

    @a
    private native TransitionOptions nativeGetPositionTransition();

    @a
    private native void nativeSetAnchor(String str);

    @a
    private native void nativeSetColor(String str);

    @a
    private native void nativeSetColorTransition(long j7, long j9);

    @a
    private native void nativeSetIntensity(float f10);

    @a
    private native void nativeSetIntensityTransition(long j7, long j9);

    @a
    private native void nativeSetPosition(Position position);

    @a
    private native void nativeSetPositionTransition(long j7, long j9);
}
