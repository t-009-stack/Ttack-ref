package s;

import android.hardware.camera2.CameraManager;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final String f8263a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8264b = true;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f8265c;

    public v(b0 b0Var, String str) {
        this.f8265c = b0Var;
        this.f8263a = str;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.f8263a.equals(str)) {
            this.f8264b = true;
            if (this.f8265c.A0 != 4 && this.f8265c.A0 != 5) {
                return;
            }
            this.f8265c.L(false);
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        if (!this.f8263a.equals(str)) {
            return;
        }
        this.f8264b = false;
    }
}
