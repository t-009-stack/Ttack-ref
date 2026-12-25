package d5;

import android.graphics.Color;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f2859a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2860b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2861c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2862d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2863f;

    public a(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f2859a = f10;
        this.f2860b = f11;
        this.f2861c = f12;
        this.f2862d = f13;
        this.e = f14;
        this.f2863f = f15;
    }

    public static a a(int i10) {
        float f10;
        j jVar = j.f2882k;
        float e = b.e(Color.red(i10));
        float e10 = b.e(Color.green(i10));
        float e11 = b.e(Color.blue(i10));
        float[][] fArr = b.f2867d;
        float[] fArr2 = fArr[0];
        float f11 = (fArr2[2] * e11) + (fArr2[1] * e10) + (fArr2[0] * e);
        float[] fArr3 = fArr[1];
        float f12 = (fArr3[2] * e11) + (fArr3[1] * e10) + (fArr3[0] * e);
        float[] fArr4 = fArr[2];
        float f13 = (e11 * fArr4[2]) + (e10 * fArr4[1]) + (e * fArr4[0]);
        float[][] fArr5 = b.f2864a;
        float[] fArr6 = fArr5[0];
        float f14 = (fArr6[2] * f13) + (fArr6[1] * f12) + (fArr6[0] * f11);
        float[] fArr7 = fArr5[1];
        float f15 = (fArr7[2] * f13) + (fArr7[1] * f12) + (fArr7[0] * f11);
        float[] fArr8 = fArr5[2];
        float f16 = (f13 * fArr8[2]) + (f12 * fArr8[1]) + (f11 * fArr8[0]);
        float[] fArr9 = jVar.f2888g;
        float f17 = jVar.f2890i;
        float f18 = jVar.f2886d;
        float f19 = jVar.f2883a;
        float f20 = fArr9[0] * f14;
        float f21 = fArr9[1] * f15;
        float f22 = fArr9[2] * f16;
        float f23 = jVar.f2889h;
        float pow = (float) Math.pow((Math.abs(f20) * f23) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f21) * f23) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f22) * f23) / 100.0d, 0.42d);
        float signum = ((Math.signum(f20) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f21) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f22) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d10 = signum3;
        float f24 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d10)) / 11.0f;
        float f25 = ((float) ((signum + signum2) - (d10 * 2.0d))) / 9.0f;
        float f26 = signum2 * 20.0f;
        float f27 = ((21.0f * signum3) + ((signum * 20.0f) + f26)) / 20.0f;
        float f28 = (((signum * 40.0f) + f26) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f25, f24)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f29 = (3.1415927f * atan2) / 180.0f;
        float pow4 = ((float) Math.pow((f28 * jVar.f2884b) / f19, jVar.f2891j * f18)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f30 = f19 + 4.0f;
        if (atan2 < 20.14d) {
            f10 = 360.0f + atan2;
        } else {
            f10 = atan2;
        }
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, jVar.f2887f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((f10 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * jVar.e) * jVar.f2885c) * ((float) Math.sqrt((f25 * f25) + (f24 * f24)))) / (f27 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        Math.sqrt((r0 * f18) / f30);
        float f31 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((f17 * pow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d11 = f29;
        return new a(atan2, pow5, pow4, f31, log * ((float) Math.cos(d11)), log * ((float) Math.sin(d11)));
    }

    public static a b(float f10, float f11, float f12) {
        j jVar = j.f2882k;
        float f13 = jVar.f2886d;
        Math.sqrt(f10 / 100.0d);
        float f14 = jVar.f2883a + 4.0f;
        float f15 = jVar.f2890i * f11;
        Math.sqrt(((f11 / ((float) Math.sqrt(r1))) * jVar.f2886d) / f14);
        float f16 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float log = ((float) Math.log((f15 * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, f16, log * ((float) Math.cos(d10)), log * ((float) Math.sin(d10)));
    }

    public final int c(j jVar) {
        float f10;
        float f11 = this.f2860b;
        double d10 = f11;
        float f12 = this.f2861c;
        if (d10 != 0.0d) {
            double d11 = f12;
            if (d11 != 0.0d) {
                f10 = f11 / ((float) Math.sqrt(d11 / 100.0d));
                float f13 = jVar.f2887f;
                float f14 = jVar.f2889h;
                float pow = (float) Math.pow(f10 / Math.pow(1.64d - Math.pow(0.29d, f13), 0.73d), 1.1111111111111112d);
                double d12 = (this.f2859a * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d12) + 3.8d)) * 0.25f;
                float pow2 = jVar.f2883a * ((float) Math.pow(f12 / 100.0d, (1.0d / jVar.f2886d) / jVar.f2891j));
                float f15 = cos * 3846.1538f * jVar.e * jVar.f2885c;
                float f16 = pow2 / jVar.f2884b;
                float sin = (float) Math.sin(d12);
                float cos2 = (float) Math.cos(d12);
                float f17 = (((0.305f + f16) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (f15 * 23.0f)));
                float f18 = cos2 * f17;
                float f19 = f17 * sin;
                float f20 = f16 * 460.0f;
                float f21 = ((288.0f * f19) + ((451.0f * f18) + f20)) / 1403.0f;
                float f22 = ((f20 - (891.0f * f18)) - (261.0f * f19)) / 1403.0f;
                float f23 = ((f20 - (f18 * 220.0f)) - (f19 * 6300.0f)) / 1403.0f;
                float f24 = 100.0f / f14;
                float signum = Math.signum(f21) * f24 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f21) * 27.13d) / (400.0d - Math.abs(f21))), 2.380952380952381d));
                float signum2 = Math.signum(f22) * f24 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f22) * 27.13d) / (400.0d - Math.abs(f22))), 2.380952380952381d));
                float signum3 = Math.signum(f23) * f24 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f23) * 27.13d) / (400.0d - Math.abs(f23))), 2.380952380952381d));
                float[] fArr = jVar.f2888g;
                float f25 = signum / fArr[0];
                float f26 = signum2 / fArr[1];
                float f27 = signum3 / fArr[2];
                float[][] fArr2 = b.f2865b;
                float[] fArr3 = fArr2[0];
                float f28 = (fArr3[2] * f27) + (fArr3[1] * f26) + (fArr3[0] * f25);
                float[] fArr4 = fArr2[1];
                float f29 = (fArr4[2] * f27) + (fArr4[1] * f26) + (fArr4[0] * f25);
                float[] fArr5 = fArr2[2];
                return e5.a.a(f28, f29, (f27 * fArr5[2]) + (f26 * fArr5[1]) + (f25 * fArr5[0]));
            }
        }
        f10 = 0.0f;
        float f132 = jVar.f2887f;
        float f142 = jVar.f2889h;
        float pow3 = (float) Math.pow(f10 / Math.pow(1.64d - Math.pow(0.29d, f132), 0.73d), 1.1111111111111112d);
        double d122 = (this.f2859a * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d122) + 3.8d)) * 0.25f;
        float pow22 = jVar.f2883a * ((float) Math.pow(f12 / 100.0d, (1.0d / jVar.f2886d) / jVar.f2891j));
        float f152 = cos3 * 3846.1538f * jVar.e * jVar.f2885c;
        float f162 = pow22 / jVar.f2884b;
        float sin2 = (float) Math.sin(d122);
        float cos22 = (float) Math.cos(d122);
        float f172 = (((0.305f + f162) * 23.0f) * pow3) / (((pow3 * 108.0f) * sin2) + (((11.0f * pow3) * cos22) + (f152 * 23.0f)));
        float f182 = cos22 * f172;
        float f192 = f172 * sin2;
        float f202 = f162 * 460.0f;
        float f212 = ((288.0f * f192) + ((451.0f * f182) + f202)) / 1403.0f;
        float f222 = ((f202 - (891.0f * f182)) - (261.0f * f192)) / 1403.0f;
        float f232 = ((f202 - (f182 * 220.0f)) - (f192 * 6300.0f)) / 1403.0f;
        float f242 = 100.0f / f142;
        float signum4 = Math.signum(f212) * f242 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f212) * 27.13d) / (400.0d - Math.abs(f212))), 2.380952380952381d));
        float signum22 = Math.signum(f222) * f242 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f222) * 27.13d) / (400.0d - Math.abs(f222))), 2.380952380952381d));
        float signum32 = Math.signum(f232) * f242 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f232) * 27.13d) / (400.0d - Math.abs(f232))), 2.380952380952381d));
        float[] fArr6 = jVar.f2888g;
        float f252 = signum4 / fArr6[0];
        float f262 = signum22 / fArr6[1];
        float f272 = signum32 / fArr6[2];
        float[][] fArr22 = b.f2865b;
        float[] fArr32 = fArr22[0];
        float f282 = (fArr32[2] * f272) + (fArr32[1] * f262) + (fArr32[0] * f252);
        float[] fArr42 = fArr22[1];
        float f292 = (fArr42[2] * f272) + (fArr42[1] * f262) + (fArr42[0] * f252);
        float[] fArr52 = fArr22[2];
        return e5.a.a(f282, f292, (f272 * fArr52[2]) + (f262 * fArr52[1]) + (f252 * fArr52[0]));
    }
}
