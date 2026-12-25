package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5814c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5815d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5816f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5817g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5818h;

    /* renamed from: i, reason: collision with root package name */
    public final float f5819i;

    public h(float f10, float f11, float f12, boolean z3, boolean z10, float f13, float f14) {
        super(3);
        this.f5814c = f10;
        this.f5815d = f11;
        this.e = f12;
        this.f5816f = z3;
        this.f5817g = z10;
        this.f5818h = f13;
        this.f5819i = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Float.compare(this.f5814c, hVar.f5814c) == 0 && Float.compare(this.f5815d, hVar.f5815d) == 0 && Float.compare(this.e, hVar.e) == 0 && this.f5816f == hVar.f5816f && this.f5817g == hVar.f5817g && Float.compare(this.f5818h, hVar.f5818h) == 0 && Float.compare(this.f5819i, hVar.f5819i) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5819i) + a1.a.b(this.f5818h, a1.a.f(a1.a.f(a1.a.b(this.e, a1.a.b(this.f5815d, Float.hashCode(this.f5814c) * 31, 31), 31), 31, this.f5816f), 31, this.f5817g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb2.append(this.f5814c);
        sb2.append(", verticalEllipseRadius=");
        sb2.append(this.f5815d);
        sb2.append(", theta=");
        sb2.append(this.e);
        sb2.append(", isMoreThanHalf=");
        sb2.append(this.f5816f);
        sb2.append(", isPositiveArc=");
        sb2.append(this.f5817g);
        sb2.append(", arcStartX=");
        sb2.append(this.f5818h);
        sb2.append(", arcStartY=");
        return a1.a.n(sb2, this.f5819i, ')');
    }
}
