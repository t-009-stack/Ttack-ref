package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public float f704a;

    /* renamed from: b, reason: collision with root package name */
    public double f705b;

    /* renamed from: c, reason: collision with root package name */
    public float f706c;

    public final long a(float f10, float f11, long j7) {
        double sin;
        double cos;
        double exp;
        double exp2;
        float f12 = f10 - this.f704a;
        double d10 = j7 / 1000.0d;
        float f13 = this.f706c;
        double d11 = f13 * f13;
        double d12 = this.f705b;
        double d13 = (-f13) * d12;
        if (f13 > 1.0f) {
            double sqrt = Math.sqrt(d11 - 1) * d12;
            double d14 = d13 + sqrt;
            double d15 = d13 - sqrt;
            double d16 = f12;
            double d17 = ((d15 * d16) - f11) / (d15 - d14);
            double d18 = d16 - d17;
            double d19 = d15 * d10;
            double d20 = d10 * d14;
            sin = (Math.exp(d20) * d17) + (Math.exp(d19) * d18);
            exp = Math.exp(d19) * d18 * d15;
            exp2 = Math.exp(d20) * d17 * d14;
        } else if (f13 == 1.0f) {
            double d21 = f12;
            double d22 = (d12 * d21) + f11;
            double d23 = (-d12) * d10;
            double d24 = (d10 * d22) + d21;
            sin = Math.exp(d23) * d24;
            exp = Math.exp(d23) * d24 * (-this.f705b);
            exp2 = Math.exp(d23) * d22;
        } else {
            double d25 = 1;
            double sqrt2 = Math.sqrt(d25 - d11) * d12;
            double d26 = f12;
            double d27 = (((-d13) * d26) + f11) * (d25 / sqrt2);
            double d28 = sqrt2 * d10;
            double d29 = d10 * d13;
            sin = ((Math.sin(d28) * d27) + (Math.cos(d28) * d26)) * Math.exp(d29);
            cos = (((Math.cos(d28) * sqrt2 * d27) + (Math.sin(d28) * (-sqrt2) * d26)) * Math.exp(d29)) + (d13 * sin);
            return (Float.floatToRawIntBits((float) cos) & 4294967295L) | (Float.floatToRawIntBits((float) (sin + this.f704a)) << 32);
        }
        cos = exp2 + exp;
        return (Float.floatToRawIntBits((float) cos) & 4294967295L) | (Float.floatToRawIntBits((float) (sin + this.f704a)) << 32);
    }
}
