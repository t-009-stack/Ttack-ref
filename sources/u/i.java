package u;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final k f8625a;

    public i(int i10, Surface surface) {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f8625a = new k(new OutputConfiguration(i10, surface));
        } else {
            this.f8625a = new k(new j(new OutputConfiguration(i10, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f8625a.equals(((i) obj).f8625a);
    }

    public final int hashCode() {
        return this.f8625a.f8628a.hashCode();
    }

    public i(k kVar) {
        this.f8625a = kVar;
    }
}
