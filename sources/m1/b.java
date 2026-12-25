package m1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f6462a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (this.f6462a != ((b) obj).f6462a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6462a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.f6462a + ')';
    }
}
