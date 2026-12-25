package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f25a;

    static {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float[] fArr = new float[101];
        f25a = fArr;
        float[] fArr2 = new float[101];
        float f19 = 0.0f;
        int i10 = 0;
        float f20 = 0.0f;
        while (true) {
            float f21 = 1.0f;
            if (i10 < 100) {
                float f22 = i10 / 100;
                float f23 = 1.0f;
                while (true) {
                    f10 = ((f23 - f19) / 2.0f) + f19;
                    f11 = f21 - f10;
                    f12 = f10 * 3.0f * f11;
                    f13 = f10 * f10 * f10;
                    float f24 = (((f10 * 0.35000002f) + (f11 * 0.175f)) * f12) + f13;
                    f14 = f21;
                    if (Math.abs(f24 - f22) < 1.0E-5d) {
                        break;
                    }
                    if (f24 > f22) {
                        f23 = f10;
                    } else {
                        f19 = f10;
                    }
                    f21 = f14;
                }
                float f25 = 0.5f;
                fArr[i10] = (((f11 * 0.5f) + f10) * f12) + f13;
                float f26 = f14;
                while (true) {
                    f15 = ((f26 - f20) / 2.0f) + f20;
                    f16 = f14 - f15;
                    f17 = f15 * 3.0f * f16;
                    f18 = f15 * f15 * f15;
                    float f27 = (((f16 * f25) + f15) * f17) + f18;
                    float f28 = f26;
                    if (Math.abs(f27 - f22) >= 1.0E-5d) {
                        if (f27 > f22) {
                            f26 = f15;
                        } else {
                            f20 = f15;
                            f26 = f28;
                        }
                        f25 = 0.5f;
                    }
                }
                fArr2[i10] = (((f15 * 0.35000002f) + (f16 * 0.175f)) * f17) + f18;
                i10++;
            } else {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
        }
    }

    public static b a(float f10) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        float k10 = f2.e.k(f10, 0.0f, 1.0f);
        float f13 = 100;
        int i10 = (int) (f13 * k10);
        if (i10 < 100) {
            float f14 = i10 / f13;
            int i11 = i10 + 1;
            float f15 = i11 / f13;
            float[] fArr = f25a;
            float f16 = fArr[i10];
            float f17 = (fArr[i11] - f16) / (f15 - f14);
            float a10 = a.a(k10, f14, f17, f16);
            f11 = f17;
            f12 = a10;
        }
        return new b(f12, f11);
    }
}
