package s;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final CaptureRequest f8110a;

    /* renamed from: b, reason: collision with root package name */
    public final j f8111b;

    public d1(CaptureRequest captureRequest, j jVar) {
        s8.j.f("forwardedRequest", captureRequest);
        this.f8110a = captureRequest;
        this.f8111b = jVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j7) {
        s8.j.f("session", cameraCaptureSession);
        s8.j.f("request", captureRequest);
        s8.j.f("target", surface);
        this.f8111b.onCaptureBufferLost(cameraCaptureSession, this.f8110a, surface, j7);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        s8.j.f("session", cameraCaptureSession);
        s8.j.f("request", captureRequest);
        s8.j.f("result", totalCaptureResult);
        this.f8111b.onCaptureCompleted(cameraCaptureSession, this.f8110a, totalCaptureResult);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        s8.j.f("session", cameraCaptureSession);
        s8.j.f("request", captureRequest);
        s8.j.f("failure", captureFailure);
        this.f8111b.onCaptureFailed(cameraCaptureSession, this.f8110a, captureFailure);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        s8.j.f("session", cameraCaptureSession);
        s8.j.f("request", captureRequest);
        s8.j.f("partialResult", captureResult);
        this.f8111b.onCaptureProgressed(cameraCaptureSession, this.f8110a, captureResult);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
        s8.j.f("session", cameraCaptureSession);
        this.f8111b.onCaptureSequenceAborted(cameraCaptureSession, i10);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j7) {
        s8.j.f("session", cameraCaptureSession);
        this.f8111b.onCaptureSequenceCompleted(cameraCaptureSession, i10, j7);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j7, long j9) {
        s8.j.f("session", cameraCaptureSession);
        s8.j.f("request", captureRequest);
        this.f8111b.onCaptureStarted(cameraCaptureSession, this.f8110a, j7, j9);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onReadoutStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j7, long j9) {
        s8.j.f("session", cameraCaptureSession);
        s8.j.f("request", captureRequest);
        this.f8111b.onReadoutStarted(cameraCaptureSession, this.f8110a, j7, j9);
    }
}
