package r3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f7878a;

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            if (this.f7878a != ((c0) obj).f7878a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7878a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f7878a + ')';
    }
}
