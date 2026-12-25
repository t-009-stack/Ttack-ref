package e3;

import ca.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f3053a;

    public /* synthetic */ e(long j7) {
        this.f3053a = j7;
    }

    public static final boolean a(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final float b(long j7) {
        return Math.min(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j7 & 2147483647L)));
    }

    public static final boolean c(long j7) {
        boolean z3;
        boolean z10;
        boolean z11 = false;
        if (j7 == 9205357640488583168L) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (Float.intBitsToFloat((int) (j7 >> 32)) <= 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = z3 | z10;
        if (Float.intBitsToFloat((int) (j7 & 4294967295L)) <= 0.0f) {
            z11 = true;
        }
        return z12 | z11;
    }

    public static String d(long j7) {
        if (j7 != 9205357640488583168L) {
            return "Size(" + k.D(Float.intBitsToFloat((int) (j7 >> 32))) + ", " + k.D(Float.intBitsToFloat((int) (j7 & 4294967295L))) + ')';
        }
        return "Size.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (this.f3053a != ((e) obj).f3053a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3053a);
    }

    public final String toString() {
        return d(this.f3053a);
    }
}
