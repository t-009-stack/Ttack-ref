package w7;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final e7.b f9198a;

    /* renamed from: c, reason: collision with root package name */
    public final int f9200c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9201d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9202f;

    /* renamed from: g, reason: collision with root package name */
    public final float f9203g;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9199b = new ArrayList(5);

    /* renamed from: h, reason: collision with root package name */
    public final int[] f9204h = new int[3];

    public b(e7.b bVar, int i10, int i11, int i12, int i13, float f10) {
        this.f9198a = bVar;
        this.f9200c = i10;
        this.f9201d = i11;
        this.e = i12;
        this.f9202f = i13;
        this.f9203g = f10;
    }

    public final boolean a(int[] iArr) {
        float f10 = this.f9203g;
        float f11 = f10 / 2.0f;
        for (int i10 = 0; i10 < 3; i10++) {
            if (Math.abs(f10 - iArr[i10]) >= f11) {
                return false;
            }
        }
        return true;
    }

    public final a b(int i10, int i11, int[] iArr) {
        int i12 = 0;
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = i13 + i14 + iArr[2];
        float f10 = (i11 - r5) - (i14 / 2.0f);
        int i16 = (int) f10;
        int i17 = i14 * 2;
        e7.b bVar = this.f9198a;
        int i18 = bVar.Q;
        int[] iArr2 = this.f9204h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        int i19 = i10;
        while (i19 >= 0 && bVar.b(i16, i19)) {
            int i20 = iArr2[1];
            if (i20 > i17) {
                break;
            }
            iArr2[1] = i20 + 1;
            i19--;
        }
        float f11 = Float.NaN;
        if (i19 >= 0 && iArr2[1] <= i17) {
            while (i19 >= 0 && !bVar.b(i16, i19)) {
                int i21 = iArr2[0];
                if (i21 > i17) {
                    break;
                }
                iArr2[0] = i21 + 1;
                i19--;
            }
            if (iArr2[0] <= i17) {
                int i22 = i10 + 1;
                while (i22 < i18 && bVar.b(i16, i22)) {
                    int i23 = iArr2[1];
                    if (i23 > i17) {
                        break;
                    }
                    iArr2[1] = i23 + 1;
                    i22++;
                }
                if (i22 != i18 && iArr2[1] <= i17) {
                    while (i22 < i18 && !bVar.b(i16, i22)) {
                        int i24 = iArr2[2];
                        if (i24 > i17) {
                            break;
                        }
                        iArr2[2] = i24 + 1;
                        i22++;
                    }
                    int i25 = iArr2[2];
                    if (i25 <= i17 && Math.abs(((iArr2[0] + iArr2[1]) + i25) - i15) * 5 < i15 * 2 && a(iArr2)) {
                        f11 = (i22 - iArr2[2]) - (iArr2[1] / 2.0f);
                    }
                }
            }
        }
        if (!Float.isNaN(f11)) {
            float f12 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
            ArrayList arrayList = this.f9199b;
            int size = arrayList.size();
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                a aVar = (a) obj;
                float f13 = aVar.f9197c;
                float f14 = aVar.f156a;
                float f15 = aVar.f157b;
                if (Math.abs(f11 - f15) <= f12 && Math.abs(f10 - f14) <= f12) {
                    float abs = Math.abs(f12 - f13);
                    if (abs <= 1.0f || abs <= f13) {
                        return new a((f14 + f10) / 2.0f, (f15 + f11) / 2.0f, (aVar.f9197c + f12) / 2.0f);
                    }
                }
            }
            arrayList.add(new a(f10, f11, f12));
            return null;
        }
        return null;
    }
}
