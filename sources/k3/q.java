package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5847c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5848d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5849f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5850g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5851h;

    /* renamed from: i, reason: collision with root package name */
    public final float f5852i;

    public q(float f10, float f11, float f12, boolean z3, boolean z10, float f13, float f14) {
        super(3);
        this.f5847c = f10;
        this.f5848d = f11;
        this.e = f12;
        this.f5849f = z3;
        this.f5850g = z10;
        this.f5851h = f13;
        this.f5852i = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (Float.compare(this.f5847c, qVar.f5847c) == 0 && Float.compare(this.f5848d, qVar.f5848d) == 0 && Float.compare(this.e, qVar.e) == 0 && this.f5849f == qVar.f5849f && this.f5850g == qVar.f5850g && Float.compare(this.f5851h, qVar.f5851h) == 0 && Float.compare(this.f5852i, qVar.f5852i) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5852i) + a1.a.b(this.f5851h, a1.a.f(a1.a.f(a1.a.b(this.e, a1.a.b(this.f5848d, Float.hashCode(this.f5847c) * 31, 31), 31), 31, this.f5849f), 31, this.f5850g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb2.append(this.f5847c);
        sb2.append(", verticalEllipseRadius=");
        sb2.append(this.f5848d);
        sb2.append(", theta=");
        sb2.append(this.e);
        sb2.append(", isMoreThanHalf=");
        sb2.append(this.f5849f);
        sb2.append(", isPositiveArc=");
        sb2.append(this.f5850g);
        sb2.append(", arcStartDx=");
        sb2.append(this.f5851h);
        sb2.append(", arcStartDy=");
        return a1.a.n(sb2, this.f5852i, ')');
    }
}
