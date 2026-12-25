package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final float f9354a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9355b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9356c;

    /* renamed from: d, reason: collision with root package name */
    public final float f9357d;

    public m(float f10, float f11, float f12, float f13) {
        this.f9354a = f10;
        this.f9355b = f11;
        this.f9356c = f12;
        this.f9357d = f13;
        if (f10 < 0.0f) {
            u3.a.a("Left must be non-negative");
        }
        if (f11 < 0.0f) {
            u3.a.a("Top must be non-negative");
        }
        if (f12 < 0.0f) {
            u3.a.a("Right must be non-negative");
        }
        if (f13 >= 0.0f) {
            return;
        }
        u3.a.a("Bottom must be non-negative");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (u4.f.b(this.f9354a, mVar.f9354a) && u4.f.b(this.f9355b, mVar.f9355b) && u4.f.b(this.f9356c, mVar.f9356c) && u4.f.b(this.f9357d, mVar.f9357d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + a1.a.b(this.f9357d, a1.a.b(this.f9356c, a1.a.b(this.f9355b, Float.hashCode(this.f9354a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) u4.f.c(this.f9354a)) + ", top=" + ((Object) u4.f.c(this.f9355b)) + ", end=" + ((Object) u4.f.c(this.f9356c)) + ", bottom=" + ((Object) u4.f.c(this.f9357d)) + ", isLayoutDirectionAware=true)";
    }
}
