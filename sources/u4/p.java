package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final long f8683a;

    public static final boolean a(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static String b(long j7) {
        if (a(j7, 0L)) {
            return "Unspecified";
        }
        if (a(j7, 4294967296L)) {
            return "Sp";
        }
        if (a(j7, 8589934592L)) {
            return "Em";
        }
        return "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            if (this.f8683a != ((p) obj).f8683a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8683a);
    }

    public final String toString() {
        return b(this.f8683a);
    }
}
