package x8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f9518a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9519b;

    public a(float f10, float f11) {
        this.f9518a = f10;
        this.f9519b = f11;
    }

    public static boolean a(Float f10, Float f11) {
        if (f10.floatValue() <= f11.floatValue()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            float f10 = this.f9518a;
            float f11 = this.f9519b;
            if (f10 > f11) {
                a aVar = (a) obj;
                if (aVar.f9518a > aVar.f9519b) {
                    return true;
                }
            }
            a aVar2 = (a) obj;
            if (f10 == aVar2.f9518a && f11 == aVar2.f9519b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        float f10 = this.f9518a;
        float f11 = this.f9519b;
        if (f10 > f11) {
            return -1;
        }
        return Float.hashCode(f11) + (Float.hashCode(f10) * 31);
    }

    public final String toString() {
        return this.f9518a + ".." + this.f9519b;
    }
}
