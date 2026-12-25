package y2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j implements e {

    /* renamed from: a, reason: collision with root package name */
    public final float f9658a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9659b;

    public j(float f10, float f11) {
        this.f9658a = f10;
        this.f9659b = f11;
    }

    @Override // y2.e
    public final long a(long j7, long j9, u4.m mVar) {
        float f10 = (((int) (j9 >> 32)) - ((int) (j7 >> 32))) / 2.0f;
        float f11 = (((int) (j9 & 4294967295L)) - ((int) (j7 & 4294967295L))) / 2.0f;
        u4.m mVar2 = u4.m.P;
        float f12 = this.f9658a;
        if (mVar != mVar2) {
            f12 *= -1;
        }
        float f13 = 1;
        float f14 = (f12 + f13) * f10;
        float f15 = (f13 + this.f9659b) * f11;
        int round = Math.round(f14);
        return (Math.round(f15) & 4294967295L) | (round << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (Float.compare(this.f9658a, jVar.f9658a) == 0 && Float.compare(this.f9659b, jVar.f9659b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9659b) + (Float.hashCode(this.f9658a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f9658a);
        sb2.append(", verticalBias=");
        return a1.a.n(sb2, this.f9659b, ')');
    }
}
