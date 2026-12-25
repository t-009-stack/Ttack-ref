package u;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f8628a;

    public k(Object obj) {
        this.f8628a = obj;
    }

    public Object a() {
        Object obj = this.f8628a;
        f2.c.e(obj instanceof j);
        return ((j) obj).f8626a;
    }

    public final Surface b() {
        return ((OutputConfiguration) a()).getSurface();
    }

    public void c(long j7) {
        ((j) this.f8628a).f8627b = j7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        return Objects.equals(this.f8628a, ((k) obj).f8628a);
    }

    public final int hashCode() {
        return this.f8628a.hashCode();
    }

    public void d(int i10) {
    }

    public void e(long j7) {
    }
}
