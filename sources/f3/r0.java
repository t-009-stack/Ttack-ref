package f3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 {

    /* renamed from: b, reason: collision with root package name */
    public static final long f3579b = y.h(0.5f, 0.5f);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3580c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f3581a;

    public static final boolean a(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final float b(long j7) {
        return Float.intBitsToFloat((int) (j7 >> 32));
    }

    public static final float c(long j7) {
        return Float.intBitsToFloat((int) (j7 & 4294967295L));
    }

    public static String d(long j7) {
        return "TransformOrigin(packedValue=" + j7 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r0) {
            if (this.f3581a != ((r0) obj).f3581a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3581a);
    }

    public final String toString() {
        return d(this.f3581a);
    }
}
