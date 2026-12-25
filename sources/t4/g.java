package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f8572a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (this.f8572a != ((g) obj).f8572a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8572a);
    }

    public final String toString() {
        int i10 = this.f8572a;
        if (i10 == 0) {
            return "LineHeightStyle.Mode.Fixed";
        }
        if (i10 == 1) {
            return "LineHeightStyle.Mode.Minimum";
        }
        if (i10 == 2) {
            return "LineHeightStyle.Mode.Tight";
        }
        return "Invalid";
    }
}
