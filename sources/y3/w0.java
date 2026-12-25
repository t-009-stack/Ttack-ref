package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9850a;

    public final boolean equals(Object obj) {
        if (obj instanceof w0) {
            if (this.f9850a != ((w0) obj).f9850a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9850a);
    }

    public final String toString() {
        return "AutoClearFocusBehavior(value=" + this.f9850a + ')';
    }
}
