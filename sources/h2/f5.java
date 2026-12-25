package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f5 {

    /* renamed from: a, reason: collision with root package name */
    public final long f4128a = f3.s.f3586g;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f5) {
                if (!f3.s.c(this.f4128a, ((f5) obj).f4128a)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f4128a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) f3.s.i(this.f4128a)) + ", rippleAlpha=null)";
    }
}
