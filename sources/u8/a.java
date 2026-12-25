package u8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final double f8795a = Math.log(2.0d);

    /* renamed from: b, reason: collision with root package name */
    public static final double f8796b;

    /* renamed from: c, reason: collision with root package name */
    public static final double f8797c;

    /* renamed from: d, reason: collision with root package name */
    public static final double f8798d;
    public static final double e;

    static {
        double sqrt = Math.sqrt(Math.ulp(1.0d));
        f8796b = sqrt;
        double sqrt2 = Math.sqrt(sqrt);
        f8797c = sqrt2;
        double d10 = 1;
        f8798d = d10 / sqrt;
        e = d10 / sqrt2;
    }
}
