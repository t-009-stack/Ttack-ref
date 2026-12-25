package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f3343a = c.f3334a;

    default float a(float f10, float f11, float f12) {
        f3343a.getClass();
        float f13 = f11 + f10;
        if ((f10 >= 0.0f && f13 <= f12) || (f10 < 0.0f && f13 > f12)) {
            return 0.0f;
        }
        float f14 = f13 - f12;
        if (Math.abs(f10) < Math.abs(f14)) {
            return f10;
        }
        return f14;
    }
}
