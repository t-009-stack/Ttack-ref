package e3;

import ca.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f3041a;

    public static long a(float f10, int i10, long j7) {
        float f11;
        if ((i10 & 1) != 0) {
            f11 = Float.intBitsToFloat((int) (j7 >> 32));
        } else {
            f11 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        }
        return (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
    }

    public static final long b(float f10, long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) / f10;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) / f10;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final boolean c(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final float d(long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        return (float) Math.sqrt((intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat));
    }

    public static final long e(long j7, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) - Float.intBitsToFloat((int) (j9 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) - Float.intBitsToFloat((int) (j9 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static final long f(long j7, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32)) + Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L)) + Float.intBitsToFloat((int) (j7 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final long g(float f10, long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) * f10;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) * f10;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static String h(long j7) {
        if ((9223372034707292159L & j7) != 9205357640488583168L) {
            return "Offset(" + k.D(Float.intBitsToFloat((int) (j7 >> 32))) + ", " + k.D(Float.intBitsToFloat((int) (j7 & 4294967295L))) + ')';
        }
        return "Offset.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (this.f3041a != ((b) obj).f3041a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3041a);
    }

    public final String toString() {
        return h(this.f3041a);
    }
}
