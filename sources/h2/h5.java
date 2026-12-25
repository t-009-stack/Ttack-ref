package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h5 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.c0 f4164a = new k2.c0(new f.c(15));

    /* renamed from: b, reason: collision with root package name */
    public static final i5 f4165b;

    /* renamed from: c, reason: collision with root package name */
    public static final i5 f4166c;

    static {
        long j7 = f3.s.f3586g;
        f4165b = new i5(true, Float.NaN, j7);
        f4166c = new i5(false, Float.NaN, j7);
    }

    public static i5 a(float f10, int i10, boolean z3) {
        if ((i10 & 1) != 0) {
            z3 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.NaN;
        }
        long j7 = f3.s.f3586g;
        if (u4.f.b(f10, Float.NaN) && f3.s.c(j7, j7)) {
            if (z3) {
                return f4165b;
            }
            return f4166c;
        }
        return new i5(z3, f10, j7);
    }
}
