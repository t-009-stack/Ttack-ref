package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5869c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5870d;

    public x(float f10, float f11) {
        super(1);
        this.f5869c = f10;
        this.f5870d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (Float.compare(this.f5869c, xVar.f5869c) == 0 && Float.compare(this.f5870d, xVar.f5870d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5870d) + (Float.hashCode(this.f5869c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb2.append(this.f5869c);
        sb2.append(", dy=");
        return a1.a.n(sb2, this.f5870d, ')');
    }
}
