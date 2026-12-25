package n3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f6816a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (this.f6816a != ((a) obj).f6816a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6816a);
    }

    public final String toString() {
        int i10 = this.f6816a;
        if (i10 == 1) {
            return "Touch";
        }
        if (i10 == 2) {
            return "Keyboard";
        }
        return "Error";
    }
}
