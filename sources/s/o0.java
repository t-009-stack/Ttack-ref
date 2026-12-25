package s;

import android.hardware.camera2.CameraCaptureSession;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 extends f0.n {

    /* renamed from: a, reason: collision with root package name */
    public final CameraCaptureSession.CaptureCallback f8224a;

    public o0(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback != null) {
            this.f8224a = captureCallback;
            return;
        }
        throw new NullPointerException("captureCallback is null");
    }
}
