package org.maplibre.android.net;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class NativeConnectivityListener implements a {

    @h.a
    private boolean invalidated;

    @h.a
    private long nativePtr;

    static {
        za.a.a();
    }

    @h.a
    public NativeConnectivityListener(long j7) {
        this.nativePtr = j7;
    }

    @h.a
    public native void finalize() throws Throwable;

    @h.a
    public native void initialize();

    @h.a
    public native void nativeOnConnectivityStateChanged(boolean z3);
}
