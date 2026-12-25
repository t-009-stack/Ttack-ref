package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f8561a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (Float.compare(this.f8561a, ((a) obj).f8561a) != 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8561a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f8561a + ')';
    }
}
