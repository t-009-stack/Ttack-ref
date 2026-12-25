package z2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f10582a;

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (this.f10582a != ((d) obj).f10582a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10582a);
    }

    public final String toString() {
        return "AndroidContentDataType(androidAutofillType=" + this.f10582a + ')';
    }
}
