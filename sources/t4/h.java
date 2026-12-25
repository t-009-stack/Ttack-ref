package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f8573a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (this.f8573a != ((h) obj).f8573a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8573a);
    }

    public final String toString() {
        int i10 = this.f8573a;
        if (i10 == 1) {
            return "LineHeightStyle.Trim.FirstLineTop";
        }
        if (i10 == 16) {
            return "LineHeightStyle.Trim.LastLineBottom";
        }
        if (i10 == 17) {
            return "LineHeightStyle.Trim.Both";
        }
        if (i10 == 0) {
            return "LineHeightStyle.Trim.None";
        }
        return "Invalid";
    }
}
