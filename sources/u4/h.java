package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f8672a;

    public static final float a(long j7) {
        return Float.intBitsToFloat((int) (j7 & 4294967295L));
    }

    public static final float b(long j7) {
        return Float.intBitsToFloat((int) (j7 >> 32));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (this.f8672a != ((h) obj).f8672a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8672a);
    }

    public final String toString() {
        long j7 = this.f8672a;
        if (j7 != 9205357640488583168L) {
            return ((Object) f.c(b(j7))) + " x " + ((Object) f.c(a(j7)));
        }
        return "DpSize.Unspecified";
    }
}
