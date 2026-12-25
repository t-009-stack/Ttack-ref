package u;

import android.hardware.camera2.params.InputConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final InputConfiguration f8623a;

    public f(Object obj) {
        this.f8623a = (InputConfiguration) obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        return Objects.equals(this.f8623a, ((f) obj).f8623a);
    }

    public final int hashCode() {
        return this.f8623a.hashCode();
    }

    public final String toString() {
        return this.f8623a.toString();
    }
}
