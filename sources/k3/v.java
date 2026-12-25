package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5863c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5864d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5865f;

    public v(float f10, float f11, float f12, float f13) {
        super(1);
        this.f5863c = f10;
        this.f5864d = f11;
        this.e = f12;
        this.f5865f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (Float.compare(this.f5863c, vVar.f5863c) == 0 && Float.compare(this.f5864d, vVar.f5864d) == 0 && Float.compare(this.e, vVar.e) == 0 && Float.compare(this.f5865f, vVar.f5865f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5865f) + a1.a.b(this.e, a1.a.b(this.f5864d, Float.hashCode(this.f5863c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeQuadTo(dx1=");
        sb2.append(this.f5863c);
        sb2.append(", dy1=");
        sb2.append(this.f5864d);
        sb2.append(", dx2=");
        sb2.append(this.e);
        sb2.append(", dy2=");
        return a1.a.n(sb2, this.f5865f, ')');
    }
}
