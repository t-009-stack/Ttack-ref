package t7;

import a7.p;
import e7.b;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f8609a = {0, 4, 1, 5};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f8610b = {6, 2, 7, 3};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f8611c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f8612d = {7, 1, 1, 3, 1, 1, 1, 2, 1};
    public static final int[] e = {0, 180, 270, 90};

    public static int[] a(b bVar, int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (bVar.b(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        int i15 = i10;
        int i16 = 0;
        boolean z3 = false;
        while (i10 < i12) {
            if (bVar.b(i10, i11) != z3) {
                iArr2[i16] = iArr2[i16] + 1;
            } else {
                if (i16 == length - 1) {
                    if (c(iArr2, iArr) < 0.42f) {
                        return new int[]{i15, i10};
                    }
                    i15 += iArr2[0] + iArr2[1];
                    int i17 = i16 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i16] = 0;
                    i16--;
                } else {
                    i16++;
                }
                iArr2[i16] = 1;
                z3 = !z3;
            }
            i10++;
        }
        if (i16 == length - 1 && c(iArr2, iArr) < 0.42f) {
            return new int[]{i15, i10 - 1};
        }
        return null;
    }

    public static p[] b(b bVar, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        int i15;
        boolean z3;
        int[] a10;
        p[] pVarArr = new p[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i16 = i12;
        while (true) {
            if (i16 < i10) {
                int[] a11 = a(bVar, i13, i16, i11, iArr2, iArr3);
                if (a11 != null) {
                    int[] iArr4 = a11;
                    while (true) {
                        i15 = i16;
                        if (i15 <= 0 || (a10 = a(bVar, i13, i15 - 1, i11, iArr, iArr3)) == null) {
                            break;
                        }
                        iArr4 = a10;
                    }
                    float f10 = i15;
                    pVarArr[0] = new p(iArr4[0], f10);
                    pVarArr[1] = new p(iArr4[1], f10);
                    z3 = true;
                } else {
                    i16 += 5;
                    iArr2 = iArr;
                }
            } else {
                i15 = i16;
                z3 = false;
                break;
            }
        }
        int i17 = i15 + 1;
        if (z3) {
            int[] iArr5 = {(int) pVarArr[0].f156a, (int) pVarArr[1].f156a};
            int i18 = i17;
            int i19 = 0;
            while (i18 < i10) {
                int[] a12 = a(bVar, iArr5[0], i18, i11, iArr, iArr3);
                if (a12 != null && Math.abs(iArr5[0] - a12[0]) < 5 && Math.abs(iArr5[1] - a12[1]) < 5) {
                    iArr5 = a12;
                    i19 = 0;
                } else {
                    if (i19 > 25) {
                        break;
                    }
                    i19++;
                }
                i18++;
            }
            i17 = i18 - (i19 + 1);
            float f11 = i17;
            pVarArr[2] = new p(iArr5[0], f11);
            pVarArr[3] = new p(iArr5[1], f11);
        }
        if (i17 - i15 < i14) {
            Arrays.fill(pVarArr, (Object) null);
        }
        return pVarArr;
    }

    public static float c(int[] iArr, int[] iArr2) {
        float f10;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 >= i11) {
            float f11 = i10;
            float f12 = f11 / i11;
            float f13 = 0.8f * f12;
            float f14 = 0.0f;
            for (int i13 = 0; i13 < length; i13++) {
                float f15 = iArr2[i13] * f12;
                float f16 = iArr[i13];
                if (f16 > f15) {
                    f10 = f16 - f15;
                } else {
                    f10 = f15 - f16;
                }
                if (f10 > f13) {
                    return Float.POSITIVE_INFINITY;
                }
                f14 += f10;
            }
            return f14 / f11;
        }
        return Float.POSITIVE_INFINITY;
    }
}
