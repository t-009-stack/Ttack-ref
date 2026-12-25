package g3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final float f3873a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3874b;

    public s(float f10, float f11) {
        this.f3873a = f10;
        this.f3874b = f11;
    }

    public final float[] a() {
        float f10 = this.f3873a;
        float f11 = this.f3874b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (Float.compare(this.f3873a, sVar.f3873a) == 0 && Float.compare(this.f3874b, sVar.f3874b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3874b) + (Float.hashCode(this.f3873a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f3873a);
        sb2.append(", y=");
        return a1.a.n(sb2, this.f3874b, ')');
    }
}
