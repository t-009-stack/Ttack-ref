package g3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final double f3867a;

    /* renamed from: b, reason: collision with root package name */
    public final double f3868b;

    /* renamed from: c, reason: collision with root package name */
    public final double f3869c;

    /* renamed from: d, reason: collision with root package name */
    public final double f3870d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final double f3871f;

    /* renamed from: g, reason: collision with root package name */
    public final double f3872g;

    public r(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f3867a = d10;
        this.f3868b = d11;
        this.f3869c = d12;
        this.f3870d = d13;
        this.e = d14;
        this.f3871f = d15;
        this.f3872g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d10 == -2.0d || d10 == -3.0d) {
            return;
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (Double.compare(this.f3867a, rVar.f3867a) == 0 && Double.compare(this.f3868b, rVar.f3868b) == 0 && Double.compare(this.f3869c, rVar.f3869c) == 0 && Double.compare(this.f3870d, rVar.f3870d) == 0 && Double.compare(this.e, rVar.e) == 0 && Double.compare(this.f3871f, rVar.f3871f) == 0 && Double.compare(this.f3872g, rVar.f3872g) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f3872g) + ((Double.hashCode(this.f3871f) + ((Double.hashCode(this.e) + ((Double.hashCode(this.f3870d) + ((Double.hashCode(this.f3869c) + ((Double.hashCode(this.f3868b) + (Double.hashCode(this.f3867a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f3867a + ", a=" + this.f3868b + ", b=" + this.f3869c + ", c=" + this.f3870d + ", d=" + this.e + ", e=" + this.f3871f + ", f=" + this.f3872g + ')';
    }

    public /* synthetic */ r(double d10, double d11, double d12, double d13, double d14) {
        this(d10, d11, d12, d13, d14, 0.0d, 0.0d);
    }
}
