package f3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f3515a;

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            if (this.f3515a != ((a0) obj).f3515a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3515a);
    }

    public final String toString() {
        int i10 = this.f3515a;
        if (i10 == 0) {
            return "Argb8888";
        }
        if (i10 == 1) {
            return "Alpha8";
        }
        if (i10 == 2) {
            return "Rgb565";
        }
        if (i10 == 3) {
            return "F16";
        }
        if (i10 == 4) {
            return "Gpu";
        }
        return "Unknown";
    }
}
