package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f4745a;

    public final boolean equals(Object obj) {
        if (obj instanceof i0) {
            if (!s8.j.b(this.f4745a, ((i0) obj).f4745a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4745a.hashCode();
    }

    public final String toString() {
        return "StringAnnotation(value=" + this.f4745a + ')';
    }
}
