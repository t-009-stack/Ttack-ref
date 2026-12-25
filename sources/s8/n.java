package s8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Class f8509a;

    public n(Class cls) {
        this.f8509a = cls;
    }

    @Override // s8.d
    public final Class a() {
        return this.f8509a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            if (j.b(this.f8509a, ((n) obj).f8509a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8509a.hashCode();
    }

    public final String toString() {
        return this.f8509a.toString() + " (Kotlin reflection is not available)";
    }
}
