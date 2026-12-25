package a8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s0 {
    public static final r0 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final double f249a;

    /* renamed from: b, reason: collision with root package name */
    public final double f250b;

    public s0(double d10, double d11) {
        this.f249a = d10;
        this.f250b = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        if (Double.compare(this.f249a, s0Var.f249a) == 0 && Double.compare(this.f250b, s0Var.f250b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f250b) + (Double.hashCode(this.f249a) * 31);
    }

    public final String toString() {
        return "Place(lat=" + this.f249a + ", lon=" + this.f250b + ")";
    }

    public /* synthetic */ s0(double d10, double d11, int i10) {
        if (3 != (i10 & 3)) {
            q9.q0.f(i10, 3, q0.f248a.d());
            throw null;
        }
        this.f249a = d10;
        this.f250b = d11;
    }
}
