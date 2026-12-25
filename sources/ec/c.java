package ec;

import f2.h;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements b {

    /* renamed from: c, reason: collision with root package name */
    public static final boolean[] f3112c = {true, true, true, false, true, false, false, false};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f3113d = {0, 1, 2, 2, 3, 3, 3, 3};

    /* renamed from: a, reason: collision with root package name */
    public int f3114a;

    /* renamed from: b, reason: collision with root package name */
    public int f3115b;

    @Override // ec.b
    public final int a(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15 = i10 - 1;
        int i16 = (i11 + i10) - 5;
        int i17 = i10;
        while (true) {
            i12 = 0;
            if (i17 > i16) {
                break;
            }
            if ((bArr[i17] & 254) == 232) {
                int i18 = i17 - i15;
                int i19 = i18 & (-4);
                int[] iArr = f3113d;
                if (i19 != 0) {
                    this.f3115b = 0;
                } else {
                    int i20 = (this.f3115b << (i18 - 1)) & 7;
                    this.f3115b = i20;
                    if (i20 != 0 && (!f3112c[i20] || (i13 = bArr[(i17 + 4) - iArr[i20]] & 255) == 0 || i13 == 255)) {
                        this.f3115b = (i20 << 1) | 1;
                        i15 = i17;
                    }
                }
                int i21 = i17 + 4;
                int i22 = bArr[i21] & 255;
                if (i22 != 0 && i22 != 255) {
                    this.f3115b = (this.f3115b << 1) | 1;
                    i15 = i17;
                } else {
                    int i23 = i17 + 1;
                    int P = h.P(i23, bArr);
                    while (true) {
                        i14 = P - ((this.f3114a + i17) - i10);
                        int i24 = this.f3115b;
                        if (i24 != 0) {
                            int i25 = iArr[i24] * 8;
                            int i26 = ((byte) (i14 >>> (24 - i25))) & 255;
                            if (i26 != 0 && i26 != 255) {
                                break;
                            }
                            P = i14 ^ ((1 << (32 - i25)) - 1);
                        } else {
                            break;
                        }
                    }
                    h.n0(bArr, i23, (i14 << 7) >> 7);
                    i15 = i17;
                    i17 = i21;
                }
            }
            i17++;
        }
        int i27 = i17 - i15;
        if ((i27 & (-4)) == 0) {
            i12 = this.f3115b << (i27 - 1);
        }
        this.f3115b = i12;
        int i28 = i17 - i10;
        this.f3114a += i28;
        return i28;
    }
}
