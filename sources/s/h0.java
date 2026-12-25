package s;

import android.hardware.camera2.CameraManager;
import android.util.Log;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d6.a f8147a;

    public h0(d6.a aVar) {
        this.f8147a = aVar;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        Log.d("Camera2PresenceSrc", "System onCameraAccessPrioritiesChanged.");
        f2.a.o(new i0.e((z4.l) this.f8147a.f(), 1));
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        s8.j.f("cameraId", str);
        Log.d("Camera2PresenceSrc", "System onCameraAvailable: ".concat(str));
        f2.a.o(new i0.e((z4.l) this.f8147a.f(), 1));
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        s8.j.f("cameraId", str);
        Log.d("Camera2PresenceSrc", "System onCameraUnavailable: ".concat(str));
        f2.a.o(new i0.e((z4.l) this.f8147a.f(), 1));
    }
}
