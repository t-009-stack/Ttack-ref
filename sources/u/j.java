package u;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final OutputConfiguration f8626a;

    /* renamed from: b, reason: collision with root package name */
    public long f8627b = 1;

    public j(OutputConfiguration outputConfiguration) {
        this.f8626a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (!Objects.equals(this.f8626a, jVar.f8626a) || this.f8627b != jVar.f8627b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f8626a.hashCode() ^ 31;
        return Long.hashCode(this.f8627b) ^ ((hashCode << 5) - hashCode);
    }
}
