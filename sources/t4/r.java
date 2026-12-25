package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f8591a;

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            if (this.f8591a != ((r) obj).f8591a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8591a);
    }

    public final String toString() {
        int i10 = this.f8591a;
        if (i10 == 1) {
            return "Linearity.Linear";
        }
        if (i10 == 2) {
            return "Linearity.FontHinting";
        }
        if (i10 == 3) {
            return "Linearity.None";
        }
        return "Invalid";
    }
}
