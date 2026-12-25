package b1;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final float f675a;

    /* renamed from: b, reason: collision with root package name */
    public final float f676b;

    /* renamed from: c, reason: collision with root package name */
    public final float f677c;

    /* renamed from: d, reason: collision with root package name */
    public final float f678d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f679f;

    /* renamed from: g, reason: collision with root package name */
    public final float f680g;

    /* renamed from: h, reason: collision with root package name */
    public float f681h;

    /* renamed from: i, reason: collision with root package name */
    public float f682i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f683j;

    /* renamed from: k, reason: collision with root package name */
    public final float f684k;

    /* renamed from: l, reason: collision with root package name */
    public final float f685l;

    /* renamed from: m, reason: collision with root package name */
    public final float f686m;

    /* renamed from: n, reason: collision with root package name */
    public final float f687n;

    /* renamed from: o, reason: collision with root package name */
    public final float f688o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f689p;

    /* renamed from: q, reason: collision with root package name */
    public final float f690q;

    /* renamed from: r, reason: collision with root package name */
    public final float f691r;

    public t(int i10, float f10, float f11, float f12, float f13, float f14, float f15) {
        boolean z3;
        float f16;
        boolean z10;
        boolean z11;
        float f17;
        float f18;
        int i11;
        float f19;
        float f20;
        this.f675a = f10;
        this.f676b = f11;
        this.f677c = f12;
        this.f678d = f13;
        this.e = f14;
        this.f679f = f15;
        float f21 = f14 - f12;
        float f22 = f15 - f13;
        float f23 = 0.0f;
        int i12 = 1;
        if (i10 != 1 && (i10 == 4 ? f22 <= 0.0f : i10 != 5 || f22 >= 0.0f)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            f16 = -1.0f;
        } else {
            f16 = 1.0f;
        }
        this.f686m = f16;
        float f24 = 1 / (f11 - f10);
        this.f684k = f24;
        float[] fArr = new float[101];
        this.f683j = fArr;
        if (i10 == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && Math.abs(f21) >= 0.001f && Math.abs(f22) >= 0.001f) {
            this.f687n = f21 * f16;
            this.f688o = f22 * (-f16);
            if (z3) {
                f17 = f14;
            } else {
                f17 = f12;
            }
            this.f690q = f17;
            if (z3) {
                f18 = f13;
            } else {
                f18 = f15;
            }
            this.f691r = f18;
            float f25 = f14 - f12;
            float f26 = f13 - f15;
            float[] fArr2 = e.f584i;
            int i13 = 90;
            float f27 = 90;
            float f28 = f26;
            float f29 = 0.0f;
            float f30 = 0.0f;
            int i14 = 1;
            while (true) {
                i11 = i12;
                f19 = f23;
                double radians = (float) Math.toRadians((i14 * 90.0d) / i13);
                float sin = ((float) Math.sin(radians)) * f25;
                float cos = ((float) Math.cos(radians)) * f26;
                float f31 = sin - f30;
                f20 = f27;
                f29 += (float) Math.hypot(f31, cos - f28);
                fArr2[i14] = f29;
                i13 = 90;
                if (i14 == 90) {
                    break;
                }
                i14++;
                f28 = cos;
                f27 = f20;
                f23 = f19;
                f30 = sin;
                i12 = i11;
            }
            this.f680g = f29;
            int i15 = i11;
            while (true) {
                fArr2[i15] = fArr2[i15] / f29;
                if (i15 == 90) {
                    break;
                } else {
                    i15++;
                }
            }
            int length = fArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                float f32 = i16 / 100.0f;
                int binarySearch = Arrays.binarySearch(fArr2, 0, 91, f32);
                if (binarySearch >= 0) {
                    fArr[i16] = binarySearch / f20;
                } else if (binarySearch == -1) {
                    fArr[i16] = f19;
                } else {
                    int i17 = -binarySearch;
                    int i18 = i17 - 2;
                    float f33 = i18;
                    float f34 = fArr2[i18];
                    fArr[i16] = (((f32 - f34) / (fArr2[i17 - 1] - f34)) + f33) / f20;
                }
            }
            this.f685l = this.f680g * this.f684k;
            z11 = z10;
        } else {
            float hypot = (float) Math.hypot(f22, f21);
            this.f680g = hypot;
            this.f685l = hypot * f24;
            this.f690q = f21 * f24;
            this.f691r = f22 * f24;
            this.f687n = Float.NaN;
            this.f688o = Float.NaN;
            z11 = true;
        }
        this.f689p = z11;
    }

    public final float a() {
        float f10 = this.f687n * this.f682i;
        return f10 * this.f686m * (this.f685l / ((float) Math.hypot(f10, (-this.f688o) * this.f681h)));
    }

    public final float b() {
        float f10 = this.f687n * this.f682i;
        float f11 = (-this.f688o) * this.f681h;
        return f11 * this.f686m * (this.f685l / ((float) Math.hypot(f10, f11)));
    }

    public final void c(float f10) {
        float f11;
        if (this.f686m == -1.0f) {
            f11 = this.f676b - f10;
        } else {
            f11 = f10 - this.f675a;
        }
        float f12 = f11 * this.f684k;
        float f13 = 0.0f;
        if (f12 > 0.0f) {
            f13 = 1.0f;
            if (f12 < 1.0f) {
                float f14 = f12 * 100;
                int i10 = (int) f14;
                float[] fArr = this.f683j;
                float f15 = fArr[i10];
                f13 = a1.a.a(fArr[i10 + 1], f15, f14 - i10, f15);
            }
        }
        double d10 = f13 * 1.5707964f;
        this.f681h = (float) Math.sin(d10);
        this.f682i = (float) Math.cos(d10);
    }
}
