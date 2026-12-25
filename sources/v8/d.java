package v8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {
    public static final c P = new Object();
    public static final a Q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [v8.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [v8.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        ?? r02;
        Integer num = n8.a.f6914a;
        if (num != null && num.intValue() < 34) {
            r02 = new b();
        } else {
            r02 = new Object();
        }
        Q = r02;
    }

    public abstract int a(int i10);

    public abstract int b();

    public abstract long c();

    public long d(long j7) {
        return e(j7);
    }

    public long e(long j7) {
        long c10;
        long j9;
        int b10;
        if (j7 > 0) {
            if (j7 > 0) {
                if (((-j7) & j7) == j7) {
                    int i10 = (int) j7;
                    int i11 = (int) (j7 >>> 32);
                    if (i10 != 0) {
                        b10 = a(31 - Integer.numberOfLeadingZeros(i10));
                    } else if (i11 == 1) {
                        b10 = b();
                    } else {
                        return (a(31 - Integer.numberOfLeadingZeros(i11)) << 32) + (b() & 4294967295L);
                    }
                    return b10 & 4294967295L;
                }
                do {
                    c10 = c() >>> 1;
                    j9 = c10 % j7;
                } while ((j7 - 1) + (c10 - j9) < 0);
                return j9;
            }
            while (true) {
                long c11 = c();
                if (0 <= c11 && c11 < j7) {
                    return c11;
                }
            }
        } else {
            throw new IllegalArgumentException(("Random range is empty: [" + ((Object) 0L) + ", " + Long.valueOf(j7) + ").").toString());
        }
    }
}
