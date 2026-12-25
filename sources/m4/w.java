package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final int f6597a;

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            if (this.f6597a != ((w) obj).f6597a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6597a);
    }

    public final String toString() {
        int i10 = this.f6597a;
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "Weight";
        }
        if (i10 == 2) {
            return "Style";
        }
        if (i10 == 65535) {
            return "All";
        }
        return "Invalid";
    }
}
