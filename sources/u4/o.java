package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static final p[] f8680b = {new p(0), new p(4294967296L), new p(8589934592L)};

    /* renamed from: c, reason: collision with root package name */
    public static final long f8681c = f2.c.L(Float.NaN, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f8682a;

    public /* synthetic */ o(long j7) {
        this.f8682a = j7;
    }

    public static final boolean a(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final long b(long j7) {
        return f8680b[(int) ((j7 & 1095216660480L) >>> 32)].f8683a;
    }

    public static final float c(long j7) {
        return Float.intBitsToFloat((int) (j7 & 4294967295L));
    }

    public static final boolean d(long j7) {
        if ((j7 & 1095216660480L) == 8589934592L) {
            return true;
        }
        return false;
    }

    public static String e(long j7) {
        long b10 = b(j7);
        if (p.a(b10, 0L)) {
            return "Unspecified";
        }
        if (p.a(b10, 4294967296L)) {
            return c(j7) + ".sp";
        }
        if (p.a(b10, 8589934592L)) {
            return c(j7) + ".em";
        }
        return "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            if (this.f8682a != ((o) obj).f8682a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8682a);
    }

    public final String toString() {
        return e(this.f8682a);
    }
}
