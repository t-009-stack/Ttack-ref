package org.maplibre.android.maps.renderer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@h.a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
class MapRendererRunnable implements Runnable {
    private final long nativePtr;

    public MapRendererRunnable(long j7) {
        this.nativePtr = j7;
    }

    private native void nativeInitialize();

    public native void finalize() throws Throwable;

    @Override // java.lang.Runnable
    public native void run();
}
