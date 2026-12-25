package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5866c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5867d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5868f;

    public w(float f10, float f11, float f12, float f13) {
        super(2);
        this.f5866c = f10;
        this.f5867d = f11;
        this.e = f12;
        this.f5868f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (Float.compare(this.f5866c, wVar.f5866c) == 0 && Float.compare(this.f5867d, wVar.f5867d) == 0 && Float.compare(this.e, wVar.e) == 0 && Float.compare(this.f5868f, wVar.f5868f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5868f) + a1.a.b(this.e, a1.a.b(this.f5867d, Float.hashCode(this.f5866c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb2.append(this.f5866c);
        sb2.append(", dy1=");
        sb2.append(this.f5867d);
        sb2.append(", dx2=");
        sb2.append(this.e);
        sb2.append(", dy2=");
        return a1.a.n(sb2, this.f5868f, ')');
    }
}
