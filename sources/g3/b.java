package g3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f3807a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f3808b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f3809c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f3810d;
    public static final /* synthetic */ int e = 0;

    static {
        long j7 = 3;
        long j9 = j7 << 32;
        f3807a = (0 & 4294967295L) | j9;
        f3808b = (1 & 4294967295L) | j9;
        f3809c = j9 | (2 & 4294967295L);
        f3810d = (j7 & 4294967295L) | (4 << 32);
    }

    public static final boolean a(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static String b(long j7) {
        if (a(j7, f3807a)) {
            return "Rgb";
        }
        if (a(j7, f3808b)) {
            return "Xyz";
        }
        if (a(j7, f3809c)) {
            return "Lab";
        }
        if (a(j7, f3810d)) {
            return "Cmyk";
        }
        return "Unknown";
    }
}
