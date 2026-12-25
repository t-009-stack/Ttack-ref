package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5835c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5836d;

    public l(float f10, float f11) {
        super(3);
        this.f5835c = f10;
        this.f5836d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (Float.compare(this.f5835c, lVar.f5835c) == 0 && Float.compare(this.f5836d, lVar.f5836d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5836d) + (Float.hashCode(this.f5835c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LineTo(x=");
        sb2.append(this.f5835c);
        sb2.append(", y=");
        return a1.a.n(sb2, this.f5836d, ')');
    }
}
