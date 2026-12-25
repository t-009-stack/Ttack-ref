package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5839c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5840d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5841f;

    public n(float f10, float f11, float f12, float f13) {
        super(1);
        this.f5839c = f10;
        this.f5840d = f11;
        this.e = f12;
        this.f5841f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (Float.compare(this.f5839c, nVar.f5839c) == 0 && Float.compare(this.f5840d, nVar.f5840d) == 0 && Float.compare(this.e, nVar.e) == 0 && Float.compare(this.f5841f, nVar.f5841f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5841f) + a1.a.b(this.e, a1.a.b(this.f5840d, Float.hashCode(this.f5839c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("QuadTo(x1=");
        sb2.append(this.f5839c);
        sb2.append(", y1=");
        sb2.append(this.f5840d);
        sb2.append(", x2=");
        sb2.append(this.e);
        sb2.append(", y2=");
        return a1.a.n(sb2, this.f5841f, ')');
    }
}
