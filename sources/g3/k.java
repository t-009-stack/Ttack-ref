package g3;

import f3.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i10, int i11, long j7, String str) {
        super(j7, i10, str);
        this.f3849d = i11;
    }

    @Override // g3.c
    public final float a(int i10) {
        switch (this.f3849d) {
            case 0:
                if (i10 == 0) {
                    return 100.0f;
                }
                return 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // g3.c
    public final float b(int i10) {
        switch (this.f3849d) {
            case 0:
                if (i10 == 0) {
                    return 0.0f;
                }
                return -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // g3.c
    public final long d(float f10, float f11, float f12) {
        float f13;
        float f14;
        long j7;
        long j9;
        switch (this.f3849d) {
            case 0:
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                if (f10 > 100.0f) {
                    f10 = 100.0f;
                }
                if (f11 < -128.0f) {
                    f11 = -128.0f;
                }
                if (f11 > 128.0f) {
                    f11 = 128.0f;
                }
                float f15 = (f10 + 16.0f) / 116.0f;
                float f16 = (f11 * 0.002f) + f15;
                if (f16 > 0.20689656f) {
                    f13 = f16 * f16 * f16;
                } else {
                    f13 = (f16 - 0.13793103f) * 0.12841855f;
                }
                if (f15 > 0.20689656f) {
                    f14 = f15 * f15 * f15;
                } else {
                    f14 = (f15 - 0.13793103f) * 0.12841855f;
                }
                float[] fArr = j.e;
                float f17 = f13 * fArr[0];
                float f18 = f14 * fArr[1];
                long floatToRawIntBits = Float.floatToRawIntBits(f17);
                long floatToRawIntBits2 = Float.floatToRawIntBits(f18);
                j7 = floatToRawIntBits << 32;
                j9 = 4294967295L & floatToRawIntBits2;
                break;
            default:
                if (f10 < -2.0f) {
                    f10 = -2.0f;
                }
                float f19 = 2.0f;
                if (f10 > 2.0f) {
                    f10 = 2.0f;
                }
                if (f11 < -2.0f) {
                    f11 = -2.0f;
                }
                if (f11 <= 2.0f) {
                    f19 = f11;
                }
                j7 = Float.floatToRawIntBits(f10) << 32;
                j9 = Float.floatToRawIntBits(f19) & 4294967295L;
                break;
        }
        return j7 | j9;
    }

    @Override // g3.c
    public final float e(float f10, float f11, float f12) {
        float f13;
        switch (this.f3849d) {
            case 0:
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                if (f10 > 100.0f) {
                    f10 = 100.0f;
                }
                if (f12 < -128.0f) {
                    f12 = -128.0f;
                }
                if (f12 > 128.0f) {
                    f12 = 128.0f;
                }
                float f14 = ((f10 + 16.0f) / 116.0f) - (f12 * 0.005f);
                if (f14 > 0.20689656f) {
                    f13 = f14 * f14 * f14;
                } else {
                    f13 = 0.12841855f * (f14 - 0.13793103f);
                }
                return f13 * j.e[2];
            default:
                if (f12 < -2.0f) {
                    f12 = -2.0f;
                }
                if (f12 > 2.0f) {
                    return 2.0f;
                }
                return f12;
        }
    }

    @Override // g3.c
    public final long f(float f10, float f11, float f12, float f13, c cVar) {
        float f14;
        float f15;
        float f16;
        switch (this.f3849d) {
            case 0:
                float[] fArr = j.e;
                float f17 = f10 / fArr[0];
                float f18 = f11 / fArr[1];
                float f19 = f12 / fArr[2];
                if (f17 > 0.008856452f) {
                    f14 = (float) Math.cbrt(f17);
                } else {
                    f14 = (f17 * 7.787037f) + 0.13793103f;
                }
                if (f18 > 0.008856452f) {
                    f15 = (float) Math.cbrt(f18);
                } else {
                    f15 = (f18 * 7.787037f) + 0.13793103f;
                }
                if (f19 > 0.008856452f) {
                    f16 = (float) Math.cbrt(f19);
                } else {
                    f16 = (f19 * 7.787037f) + 0.13793103f;
                }
                float f20 = (116.0f * f15) - 16.0f;
                float f21 = (f14 - f15) * 500.0f;
                float f22 = (f15 - f16) * 200.0f;
                if (f20 < 0.0f) {
                    f20 = 0.0f;
                }
                if (f20 > 100.0f) {
                    f20 = 100.0f;
                }
                if (f21 < -128.0f) {
                    f21 = -128.0f;
                }
                float f23 = 128.0f;
                if (f21 > 128.0f) {
                    f21 = 128.0f;
                }
                if (f22 < -128.0f) {
                    f22 = -128.0f;
                }
                if (f22 <= 128.0f) {
                    f23 = f22;
                }
                return y.b(f20, f21, f23, f13, cVar);
            default:
                if (f10 < -2.0f) {
                    f10 = -2.0f;
                }
                float f24 = 2.0f;
                if (f10 > 2.0f) {
                    f10 = 2.0f;
                }
                if (f11 < -2.0f) {
                    f11 = -2.0f;
                }
                if (f11 > 2.0f) {
                    f11 = 2.0f;
                }
                if (f12 < -2.0f) {
                    f12 = -2.0f;
                }
                if (f12 <= 2.0f) {
                    f24 = f12;
                }
                return y.b(f10, f11, f24, f13, cVar);
        }
    }
}
