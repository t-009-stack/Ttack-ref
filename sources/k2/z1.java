package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z1 extends s {

    /* renamed from: d, reason: collision with root package name */
    public final s f5730d;
    public final int e;

    public z1(s sVar, int i10) {
        this.f5730d = sVar;
        this.e = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z1) {
            z1 z1Var = (z1) obj;
            if (s8.j.b(z1Var.f5730d, this.f5730d) && z1Var.e == this.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5730d.hashCode() + (this.e * 31);
    }
}
