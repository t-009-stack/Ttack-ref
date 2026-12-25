package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final p f8585c = new p(1.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f8586a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8587b;

    public p(float f10, float f11) {
        this.f8586a = f10;
        this.f8587b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f8586a == pVar.f8586a && this.f8587b == pVar.f8587b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8587b) + (Float.hashCode(this.f8586a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f8586a);
        sb2.append(", skewX=");
        return a1.a.n(sb2, this.f8587b, ')');
    }
}
