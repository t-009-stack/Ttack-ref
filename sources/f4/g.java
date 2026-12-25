package f4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f3616a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (this.f3616a != ((g) obj).f3616a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3616a);
    }

    public final String toString() {
        int i10 = this.f3616a;
        if (i10 == 0) {
            return "Polite";
        }
        if (i10 == 1) {
            return "Assertive";
        }
        return "Unknown";
    }
}
