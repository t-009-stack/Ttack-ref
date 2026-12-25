package a1;

import b1.y1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f55a;

    /* renamed from: b, reason: collision with root package name */
    public final long f56b;

    /* renamed from: c, reason: collision with root package name */
    public final y1 f57c;

    public l1(float f10, long j7, y1 y1Var) {
        this.f55a = f10;
        this.f56b = j7;
        this.f57c = y1Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l1) {
                l1 l1Var = (l1) obj;
                if (Float.compare(this.f55a, l1Var.f55a) != 0 || !f3.r0.a(this.f56b, l1Var.f56b) || !this.f57c.equals(l1Var.f57c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.f55a) * 31;
        int i10 = f3.r0.f3580c;
        return this.f57c.hashCode() + a.g(this.f56b, hashCode, 31);
    }

    public final String toString() {
        return "Scale(scale=" + this.f55a + ", transformOrigin=" + ((Object) f3.r0.d(this.f56b)) + ", animationSpec=" + this.f57c + ')';
    }
}
