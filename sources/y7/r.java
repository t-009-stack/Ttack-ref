package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {
    public static final q Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final double f10161a;

    /* renamed from: b, reason: collision with root package name */
    public final double f10162b;

    /* renamed from: c, reason: collision with root package name */
    public final double f10163c;

    /* renamed from: d, reason: collision with root package name */
    public final double f10164d;

    public r(double d10, double d11, double d12, double d13) {
        this.f10161a = d10;
        this.f10162b = d11;
        this.f10163c = d12;
        this.f10164d = d13;
    }

    public final boolean a(u uVar) {
        s8.j.f("p", uVar);
        double d10 = uVar.f10211b;
        double d11 = uVar.f10210a;
        if (d11 < this.f10162b || d11 > this.f10164d) {
            return false;
        }
        double d12 = this.f10161a;
        double d13 = this.f10163c;
        if (d12 <= d13) {
            if (d12 > d10 || d10 > d13) {
                return false;
            }
            return true;
        }
        if (d10 < d12 && d10 > d13) {
            return false;
        }
        return true;
    }

    public final u b() {
        double d10 = this.f10163c;
        double d11 = this.f10161a;
        if (d10 < d11) {
            d10 += 360;
        }
        double d12 = d10 + d11;
        double d13 = 2;
        double d14 = d12 / d13;
        double d15 = (this.f10162b + this.f10164d) / d13;
        if (d14 > 180.0d) {
            d14 -= 360;
        }
        return new u(d15, d14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (Double.compare(this.f10161a, rVar.f10161a) == 0 && Double.compare(this.f10162b, rVar.f10162b) == 0 && Double.compare(this.f10163c, rVar.f10163c) == 0 && Double.compare(this.f10164d, rVar.f10164d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f10164d) + ((Double.hashCode(this.f10163c) + ((Double.hashCode(this.f10162b) + (Double.hashCode(this.f10161a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GeoBounds(west=" + this.f10161a + ", south=" + this.f10162b + ", east=" + this.f10163c + ", north=" + this.f10164d + ")";
    }

    public /* synthetic */ r(int i10, double d10, double d11, double d12, double d13) {
        if (15 != (i10 & 15)) {
            q9.q0.f(i10, 15, p.f10129a.d());
            throw null;
        }
        this.f10161a = d10;
        this.f10162b = d11;
        this.f10163c = d12;
        this.f10164d = d13;
    }
}
