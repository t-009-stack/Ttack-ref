package t;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends e {
    @Override // p7.f
    public final Set b() {
        try {
            return ((CameraManager) this.f7591a).getConcurrentCameraIds();
        } catch (CameraAccessException e) {
            throw new a(e);
        }
    }
}
