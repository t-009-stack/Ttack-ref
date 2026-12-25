package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f8671a;

    public static String a(long j7) {
        if (j7 != 9205357640488583168L) {
            return "(" + ((Object) f.c(Float.intBitsToFloat((int) (j7 >> 32)))) + ", " + ((Object) f.c(Float.intBitsToFloat((int) (j7 & 4294967295L)))) + ')';
        }
        return "DpOffset.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (this.f8671a != ((g) obj).f8671a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8671a);
    }

    public final String toString() {
        return a(this.f8671a);
    }
}
