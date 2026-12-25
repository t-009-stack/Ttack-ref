package d5;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: k, reason: collision with root package name */
    public static final j f2882k;

    /* renamed from: a, reason: collision with root package name */
    public final float f2883a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2884b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2885c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2886d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2887f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f2888g;

    /* renamed from: h, reason: collision with root package name */
    public final float f2889h;

    /* renamed from: i, reason: collision with root package name */
    public final float f2890i;

    /* renamed from: j, reason: collision with root package name */
    public final float f2891j;

    static {
        float f10;
        float l10 = (float) ((b.l() * 63.66197723675813d) / 100.0d);
        float[] fArr = b.f2866c;
        float f11 = fArr[0];
        float[][] fArr2 = b.f2864a;
        float[] fArr3 = fArr2[0];
        float f12 = fArr3[0] * f11;
        float f13 = fArr[1];
        float f14 = (fArr3[1] * f13) + f12;
        float f15 = fArr[2];
        float f16 = (fArr3[2] * f15) + f14;
        float[] fArr4 = fArr2[1];
        float f17 = (fArr4[2] * f15) + (fArr4[1] * f13) + (fArr4[0] * f11);
        float[] fArr5 = fArr2[2];
        float f18 = (f15 * fArr5[2]) + (f13 * fArr5[1]) + (f11 * fArr5[0]);
        if (1.0f >= 0.9d) {
            f10 = 0.69f;
        } else {
            f10 = 0.655f;
        }
        float f19 = f10;
        float exp = (1.0f - (((float) Math.exp(((-l10) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d10 = exp;
        if (d10 > 1.0d) {
            exp = 1.0f;
        } else if (d10 < 0.0d) {
            exp = 0.0f;
        }
        float f20 = 1.0f / ((5.0f * l10) + 1.0f);
        float f21 = f20 * f20 * f20 * f20;
        float f22 = 1.0f - f21;
        float cbrt = (0.1f * f22 * f22 * ((float) Math.cbrt(l10 * 5.0d))) + (f21 * l10);
        float l11 = b.l() / fArr[1];
        double d11 = l11;
        float sqrt = ((float) Math.sqrt(d11)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d11, 0.2d));
        float[] fArr6 = {(float) Math.pow(((r2[0] * cbrt) * f16) / 100.0d, 0.42d), (float) Math.pow(((r2[1] * cbrt) * f17) / 100.0d, 0.42d), (float) Math.pow(((r2[2] * cbrt) * f18) / 100.0d, 0.42d)};
        float f23 = fArr6[0];
        float f24 = (f23 * 400.0f) / (f23 + 27.13f);
        float f25 = fArr6[1];
        float f26 = (f25 * 400.0f) / (f25 + 27.13f);
        float f27 = fArr6[2];
        float[] fArr7 = {f24, f26, (400.0f * f27) / (f27 + 27.13f)};
        f2882k = new j(l11, ((fArr7[2] * 0.05f) + (fArr7[0] * 2.0f) + fArr7[1]) * pow, pow, pow, f19, 1.0f, new float[]{(((100.0f / f16) * exp) + 1.0f) - exp, (((100.0f / f17) * exp) + 1.0f) - exp, (((100.0f / f18) * exp) + 1.0f) - exp}, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public j(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f2887f = f10;
        this.f2883a = f11;
        this.f2884b = f12;
        this.f2885c = f13;
        this.f2886d = f14;
        this.e = f15;
        this.f2888g = fArr;
        this.f2889h = f16;
        this.f2890i = f17;
        this.f2891j = f18;
    }
}
