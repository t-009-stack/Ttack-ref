package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f44a;

    /* renamed from: b, reason: collision with root package name */
    public final b1.b0 f45b;

    public g1(float f10, b1.b0 b0Var) {
        this.f44a = f10;
        this.f45b = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        if (Float.compare(this.f44a, g1Var.f44a) == 0 && s8.j.b(this.f45b, g1Var.f45b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f45b.hashCode() + (Float.hashCode(this.f44a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f44a + ", animationSpec=" + this.f45b + ')';
    }
}
