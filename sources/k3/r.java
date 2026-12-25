package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5853c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5854d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5855f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5856g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5857h;

    public r(float f10, float f11, float f12, float f13, float f14, float f15) {
        super(2);
        this.f5853c = f10;
        this.f5854d = f11;
        this.e = f12;
        this.f5855f = f13;
        this.f5856g = f14;
        this.f5857h = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (Float.compare(this.f5853c, rVar.f5853c) == 0 && Float.compare(this.f5854d, rVar.f5854d) == 0 && Float.compare(this.e, rVar.e) == 0 && Float.compare(this.f5855f, rVar.f5855f) == 0 && Float.compare(this.f5856g, rVar.f5856g) == 0 && Float.compare(this.f5857h, rVar.f5857h) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5857h) + a1.a.b(this.f5856g, a1.a.b(this.f5855f, a1.a.b(this.e, a1.a.b(this.f5854d, Float.hashCode(this.f5853c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeCurveTo(dx1=");
        sb2.append(this.f5853c);
        sb2.append(", dy1=");
        sb2.append(this.f5854d);
        sb2.append(", dx2=");
        sb2.append(this.e);
        sb2.append(", dy2=");
        sb2.append(this.f5855f);
        sb2.append(", dx3=");
        sb2.append(this.f5856g);
        sb2.append(", dy3=");
        return a1.a.n(sb2, this.f5857h, ')');
    }
}
