package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements c {
    public final float P;
    public final float Q;
    public final v4.a R;

    public e(float f10, float f11, v4.a aVar) {
        this.P = f10;
        this.Q = f11;
        this.R = aVar;
    }

    @Override // u4.c
    public final float J(long j7) {
        if (p.a(o.b(j7), 4294967296L)) {
            return this.R.b(o.c(j7));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // u4.c
    public final float b() {
        return this.P;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Float.compare(this.P, eVar.P) == 0 && Float.compare(this.Q, eVar.Q) == 0 && s8.j.b(this.R, eVar.R)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode() + a1.a.b(this.Q, Float.hashCode(this.P) * 31, 31);
    }

    @Override // u4.c
    public final float j() {
        return this.Q;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.P + ", fontScale=" + this.Q + ", converter=" + this.R + ')';
    }

    @Override // u4.c
    public final long v(float f10) {
        return f2.c.L(this.R.a(f10), 4294967296L);
    }
}
