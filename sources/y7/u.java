package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {
    public static final t Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final double f10210a;

    /* renamed from: b, reason: collision with root package name */
    public final double f10211b;

    public u(double d10, double d11) {
        this.f10210a = d10;
        this.f10211b = d11;
    }

    public final double a(u uVar) {
        s8.j.f("to", uVar);
        double d10 = 180;
        double d11 = (this.f10210a * 3.141592653589793d) / d10;
        double d12 = (uVar.f10210a * 3.141592653589793d) / d10;
        double d13 = ((uVar.f10211b - this.f10211b) * 3.141592653589793d) / d10;
        double atan2 = (Math.atan2(Math.cos(d12) * Math.sin(d13), (Math.sin(d12) * Math.cos(d11)) - (Math.cos(d13) * (Math.cos(d12) * Math.sin(d11)))) * d10) / 3.141592653589793d;
        if (atan2 < 0.0d) {
            return atan2 + 360;
        }
        return atan2;
    }

    public final double b(u uVar) {
        s8.j.f("to", uVar);
        double d10 = 180;
        double d11 = (this.f10210a * 3.141592653589793d) / d10;
        double d12 = (uVar.f10210a * 3.141592653589793d) / d10;
        double d13 = ((uVar.f10211b - this.f10211b) * 3.141592653589793d) / d10;
        double d14 = 2;
        double d15 = (d12 - d11) / d14;
        double d16 = d13 / d14;
        return Math.asin(Math.min(1.0d, Math.sqrt((Math.sin(d16) * Math.sin(d16) * Math.cos(d12) * Math.cos(d11)) + (Math.sin(d15) * Math.sin(d15))))) * d14 * 6371008.8d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (Double.compare(this.f10210a, uVar.f10210a) == 0 && Double.compare(this.f10211b, uVar.f10211b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f10211b) + (Double.hashCode(this.f10210a) * 31);
    }

    public final String toString() {
        return "GeoPoint(lat=" + this.f10210a + ", lon=" + this.f10211b + ")";
    }

    public /* synthetic */ u(double d10, double d11, int i10) {
        if (3 != (i10 & 3)) {
            q9.q0.f(i10, 3, s.f10166a.d());
            throw null;
        }
        this.f10210a = d10;
        this.f10211b = d11;
    }
}
