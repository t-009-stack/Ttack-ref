package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements c {
    public final float P;
    public final float Q;

    public d(float f10, float f11) {
        this.P = f10;
        this.Q = f11;
    }

    @Override // u4.c
    public final float b() {
        return this.P;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Float.compare(this.P, dVar.P) == 0 && Float.compare(this.Q, dVar.Q) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.Q) + (Float.hashCode(this.P) * 31);
    }

    @Override // u4.c
    public final float j() {
        return this.Q;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.P);
        sb2.append(", fontScale=");
        return a1.a.n(sb2, this.Q, ')');
    }
}
