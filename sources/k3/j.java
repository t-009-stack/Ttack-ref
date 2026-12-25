package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5826c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5827d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5828f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5829g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5830h;

    public j(float f10, float f11, float f12, float f13, float f14, float f15) {
        super(2);
        this.f5826c = f10;
        this.f5827d = f11;
        this.e = f12;
        this.f5828f = f13;
        this.f5829g = f14;
        this.f5830h = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (Float.compare(this.f5826c, jVar.f5826c) == 0 && Float.compare(this.f5827d, jVar.f5827d) == 0 && Float.compare(this.e, jVar.e) == 0 && Float.compare(this.f5828f, jVar.f5828f) == 0 && Float.compare(this.f5829g, jVar.f5829g) == 0 && Float.compare(this.f5830h, jVar.f5830h) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5830h) + a1.a.b(this.f5829g, a1.a.b(this.f5828f, a1.a.b(this.e, a1.a.b(this.f5827d, Float.hashCode(this.f5826c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CurveTo(x1=");
        sb2.append(this.f5826c);
        sb2.append(", y1=");
        sb2.append(this.f5827d);
        sb2.append(", x2=");
        sb2.append(this.e);
        sb2.append(", y2=");
        sb2.append(this.f5828f);
        sb2.append(", x3=");
        sb2.append(this.f5829g);
        sb2.append(", y3=");
        return a1.a.n(sb2, this.f5830h, ')');
    }
}
