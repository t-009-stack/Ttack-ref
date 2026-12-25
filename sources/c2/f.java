package c2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final long f1216a = f2.c.C(14);

    public static final long a(long j7, long j9) {
        if (u4.o.d(j9)) {
            if (!u4.o.d(j7)) {
                long j10 = j7 & 1095216660480L;
                if (j10 == 0) {
                    float c10 = u4.o.c(j9);
                    long j11 = f1216a;
                    f2.c.g(j11);
                    return f2.c.L(u4.o.c(j11) * c10, 1095216660480L & j11);
                }
                float c11 = u4.o.c(j9);
                f2.c.g(j7);
                return f2.c.L(u4.o.c(j7) * c11, j10);
            }
            throw new IllegalStateException("Cannot convert Em to Px when style.fontSize is Em (" + ((Object) u4.o.e(j9)) + "). Please declare the style.fontSize with Sp units instead.");
        }
        throw new IllegalArgumentException("The multiplier must be in em, but was " + ((Object) u4.o.e(j9)) + '.');
    }
}
