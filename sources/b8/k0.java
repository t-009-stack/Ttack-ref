package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f949a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f950b;

    public k0(String str, boolean z3) {
        this.f949a = str;
        this.f950b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        if (s8.j.b(this.f949a, k0Var.f949a) && this.f950b == k0Var.f950b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f950b) + (this.f949a.hashCode() * 31);
    }

    public final String toString() {
        return "Token(text=" + this.f949a + ", isCJK=" + this.f950b + ")";
    }
}
