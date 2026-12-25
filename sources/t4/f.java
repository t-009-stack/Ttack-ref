package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final float f8568b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f8569c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f8570d;

    /* renamed from: a, reason: collision with root package name */
    public final float f8571a;

    static {
        a(0.0f);
        a(0.5f);
        f8568b = 0.5f;
        a(-1.0f);
        f8569c = -1.0f;
        a(1.0f);
        f8570d = 1.0f;
    }

    public static void a(float f10) {
        if ((0.0f <= f10 && f10 <= 1.0f) || f10 == -1.0f) {
            return;
        }
        o4.a.b("topRatio should be in [0..1] range or -1");
    }

    public static String b(float f10) {
        if (f10 == 0.0f) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f10 == f8568b) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f10 == f8569c) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f10 == f8570d) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            if (Float.compare(this.f8571a, ((f) obj).f8571a) != 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8571a);
    }

    public final String toString() {
        return b(this.f8571a);
    }
}
