package z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 {

    /* renamed from: d, reason: collision with root package name */
    public static final f1 f10468d = new f1(false, 0, false);
    public static final f1 e = new f1(true, 500, false);

    /* renamed from: f, reason: collision with root package name */
    public static final f1 f10469f;

    /* renamed from: a, reason: collision with root package name */
    public final long f10470a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10471b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10472c;

    static {
        new f1(true, 100L, false);
        f10469f = new f1(false, 0L, true);
    }

    public f1(boolean z3, long j7, boolean z10) {
        this.f10471b = z3;
        this.f10470a = j7;
        if (z10) {
            f2.c.d("shouldRetry must be false when completeWithoutFailure is set to true", !z3);
        }
        this.f10472c = z10;
    }
}
