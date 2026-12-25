package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 implements b1.d0 {
    public final float P;
    public final float Q;

    public i1(float f10, u4.c cVar) {
        this.P = f10;
        float b10 = cVar.b();
        float f11 = j1.f53a;
        this.Q = b10 * 386.0878f * 160.0f * 0.84f;
    }

    @Override // b1.d0
    public float C(float f10, float f11, long j7) {
        float f12 = this.Q;
        return ((f11 / f12) * ((float) Math.exp((f12 * ((float) (j7 / 1000000))) / 1000.0f))) + (f10 - (f11 / f12));
    }

    public h1 a(float f10) {
        double b10 = b(f10);
        double d10 = j1.f53a;
        double d11 = d10 - 1.0d;
        return new h1(f10, (float) (Math.exp((d10 / d11) * b10) * this.P * this.Q), (long) (Math.exp(b10 / d11) * 1000.0d));
    }

    public double b(float f10) {
        float[] fArr = c.f25a;
        return Math.log((Math.abs(f10) * 0.35f) / (this.P * this.Q));
    }

    @Override // b1.d0
    public long j(float f10) {
        return ((((float) Math.log(this.P / Math.abs(f10))) * 1000.0f) / this.Q) * 1000000;
    }

    @Override // b1.d0
    public float m() {
        return this.P;
    }

    @Override // b1.d0
    public float p(float f10, float f11) {
        if (Math.abs(f11) <= this.P) {
            return f10;
        }
        double log = Math.log(Math.abs(r1 / f11));
        float f12 = this.Q;
        return ((f11 / f12) * ((float) Math.exp((f12 * ((log / f12) * 1000)) / 1000.0f))) + (f10 - (f11 / f12));
    }

    @Override // b1.d0
    public float z(float f10, long j7) {
        return f10 * ((float) Math.exp((((float) (j7 / 1000000)) / 1000.0f) * this.Q));
    }

    public i1() {
        this.P = Math.max(1.0E-7f, Math.abs(0.1f));
        this.Q = Math.max(1.0E-4f, 1.0f) * (-4.2f);
    }
}
