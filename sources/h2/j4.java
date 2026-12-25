package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j4 {

    /* renamed from: a, reason: collision with root package name */
    public final y4.a0 f4195a = y4.a0.P;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4196b = true;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4197c = true;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof j4) {
                j4 j4Var = (j4) obj;
                if (this.f4195a != j4Var.f4195a || this.f4197c != j4Var.f4197c || this.f4196b != j4Var.f4196b) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4197c) + a1.a.f(this.f4195a.hashCode() * 31, 29791, this.f4196b);
    }
}
