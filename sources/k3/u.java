package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5861c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5862d;

    public u(float f10, float f11) {
        super(3);
        this.f5861c = f10;
        this.f5862d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (Float.compare(this.f5861c, uVar.f5861c) == 0 && Float.compare(this.f5862d, uVar.f5862d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5862d) + (Float.hashCode(this.f5861c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeMoveTo(dx=");
        sb2.append(this.f5861c);
        sb2.append(", dy=");
        return a1.a.n(sb2, this.f5862d, ')');
    }
}
