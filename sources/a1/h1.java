package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f46a;

    /* renamed from: b, reason: collision with root package name */
    public final float f47b;

    /* renamed from: c, reason: collision with root package name */
    public final long f48c;

    public h1(float f10, float f11, long j7) {
        this.f46a = f10;
        this.f47b = f11;
        this.f48c = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        if (Float.compare(this.f46a, h1Var.f46a) == 0 && Float.compare(this.f47b, h1Var.f47b) == 0 && this.f48c == h1Var.f48c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48c) + a.b(this.f47b, Float.hashCode(this.f46a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f46a + ", distance=" + this.f47b + ", duration=" + this.f48c + ')';
    }
}
