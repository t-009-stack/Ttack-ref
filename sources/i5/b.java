package i5;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f4817a;

    /* renamed from: b, reason: collision with root package name */
    public String f4818b;

    /* renamed from: c, reason: collision with root package name */
    public List f4819c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Objects.equals(this.f4817a, bVar.f4817a) && Objects.equals(this.f4818b, bVar.f4818b) && Objects.equals(this.f4819c, bVar.f4819c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f4817a, this.f4818b, this.f4819c);
    }
}
