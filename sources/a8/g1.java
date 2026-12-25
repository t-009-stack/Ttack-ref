package a8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f203a;

    public g1(String str) {
        this.f203a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g1) {
            if (s8.j.b(this.f203a, ((g1) obj).f203a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f203a.hashCode();
    }

    public final String toString() {
        return this.f203a;
    }
}
