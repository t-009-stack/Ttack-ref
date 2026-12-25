package y2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements e {

    /* renamed from: a, reason: collision with root package name */
    public final float f9655a;

    public g(float f10) {
        this.f9655a = f10;
    }

    @Override // y2.e
    public final long a(long j7, long j9, u4.m mVar) {
        long j10 = ((((int) (j9 >> 32)) - ((int) (j7 >> 32))) << 32) | ((((int) (j9 & 4294967295L)) - ((int) (j7 & 4294967295L))) & 4294967295L);
        float f10 = 1;
        int round = Math.round((this.f9655a + f10) * (((int) (j10 >> 32)) / 2.0f));
        return (Math.round((f10 - 1.0f) * (((int) (j10 & 4294967295L)) / 2.0f)) & 4294967295L) | (round << 32);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof g) || Float.compare(this.f9655a, ((g) obj).f9655a) != 0 || Float.compare(-1.0f, -1.0f) != 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f9655a) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f9655a + ", verticalBias=-1.0)";
    }
}
