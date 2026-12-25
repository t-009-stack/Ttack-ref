package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5842c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5843d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5844f;

    public o(float f10, float f11, float f12, float f13) {
        super(2);
        this.f5842c = f10;
        this.f5843d = f11;
        this.e = f12;
        this.f5844f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (Float.compare(this.f5842c, oVar.f5842c) == 0 && Float.compare(this.f5843d, oVar.f5843d) == 0 && Float.compare(this.e, oVar.e) == 0 && Float.compare(this.f5844f, oVar.f5844f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5844f) + a1.a.b(this.e, a1.a.b(this.f5843d, Float.hashCode(this.f5842c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReflectiveCurveTo(x1=");
        sb2.append(this.f5842c);
        sb2.append(", y1=");
        sb2.append(this.f5843d);
        sb2.append(", x2=");
        sb2.append(this.e);
        sb2.append(", y2=");
        return a1.a.n(sb2, this.f5844f, ')');
    }
}
