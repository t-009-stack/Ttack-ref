package r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import f0.g;
import s.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends r0 {
    public static final g R = new g("camera2.captureRequest.templateType", Integer.TYPE, null);
    public static final g S = new g("camera2.cameraCaptureSession.streamUseCase", Long.TYPE, null);
    public static final g T = new g("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);
    public static final g U = new g("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);
    public static final g V = new g("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);
    public static final g W = new g("camera2.cameraCaptureSession.physicalCameraId", String.class, null);

    public static g K(CaptureRequest.Key key) {
        return new g("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }
}
