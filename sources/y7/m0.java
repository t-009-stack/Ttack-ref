package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public int f10097a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f10098b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f10099c;

    public m0(int i10) {
        int[] iArr = new int[i10];
        d8.l.c0(-1, iArr);
        this.f10098b = iArr;
        this.f10099c = new int[i10];
    }

    public static void a(m0 m0Var, ya.a aVar) {
        int length = m0Var.f10099c.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            m0Var.f10099c[i11] = i10;
            ya.d.f(m0Var.f10097a, m0Var.f10098b, i10, aVar);
            i10 += 1080;
        }
    }

    public int b(int i10, int i11) {
        int d10 = d(i10);
        if (this.f10098b[d10] == i10) {
            return this.f10099c[d10];
        }
        return i11;
    }

    public void c(int i10, int i11) {
        int d10 = d(i10);
        int[] iArr = this.f10098b;
        if (iArr[d10] == i10) {
            this.f10099c[d10] = i11;
            return;
        }
        iArr[d10] = i10;
        int[] iArr2 = this.f10099c;
        iArr2[d10] = i11;
        int i12 = this.f10097a + 1;
        this.f10097a = i12;
        if (i12 * 2 > iArr.length) {
            int[] iArr3 = new int[iArr.length * 2];
            d8.l.c0(-1, iArr3);
            this.f10098b = iArr3;
            this.f10099c = new int[iArr.length * 2];
            int length = iArr.length;
            for (int i13 = 0; i13 < length; i13++) {
                int i14 = iArr[i13];
                if (i14 != -1) {
                    int d11 = d(i14);
                    this.f10098b[d11] = iArr[i13];
                    this.f10099c[d11] = iArr2[i13];
                }
            }
        }
    }

    public int d(int i10) {
        int i11;
        int length = this.f10098b.length - 1;
        int i12 = (-1640531527) * i10;
        int i13 = i12 ^ (i12 >>> 15);
        while (true) {
            i11 = i13 & length;
            int i14 = this.f10098b[i11];
            if (i14 == -1 || i14 == i10) {
                break;
            }
            i13 = i11 + 1;
        }
        return i11;
    }
}
