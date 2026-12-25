package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5837c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5838d;

    public m(float f10, float f11) {
        super(3);
        this.f5837c = f10;
        this.f5838d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (Float.compare(this.f5837c, mVar.f5837c) == 0 && Float.compare(this.f5838d, mVar.f5838d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5838d) + (Float.hashCode(this.f5837c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MoveTo(x=");
        sb2.append(this.f5837c);
        sb2.append(", y=");
        return a1.a.n(sb2, this.f5838d, ')');
    }
}
