package la;

import ja.f;
import ja.h;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements h, wa.a {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f6280n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6281a;

    /* renamed from: b, reason: collision with root package name */
    public int f6282b;

    /* renamed from: c, reason: collision with root package name */
    public long f6283c;

    /* renamed from: d, reason: collision with root package name */
    public int f6284d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f6285f;

    /* renamed from: g, reason: collision with root package name */
    public int f6286g;

    /* renamed from: h, reason: collision with root package name */
    public int f6287h;

    /* renamed from: i, reason: collision with root package name */
    public int f6288i;

    /* renamed from: j, reason: collision with root package name */
    public int f6289j;

    /* renamed from: k, reason: collision with root package name */
    public int f6290k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f6291l;

    /* renamed from: m, reason: collision with root package name */
    public int f6292m;

    public b() {
        this.f6281a = new byte[4];
        this.f6282b = 0;
        this.f6291l = new int[64];
        f2.a.m(this);
        f.a();
        reset();
    }

    public static int h(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    public static int i(int i10, int i11, int i12) {
        return ((i10 ^ i11) & i12) | (i10 & i11);
    }

    public static int j(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    public static int k(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    @Override // wa.a
    public final wa.a a() {
        b bVar = new b(this);
        bVar.f6291l = new int[64];
        bVar.l(this);
        return bVar;
    }

    @Override // ja.h
    public final String b() {
        return "SHA-256";
    }

    @Override // ja.h
    public final int c() {
        return 32;
    }

    @Override // ja.h
    public final int d(int i10, byte[] bArr) {
        long j7 = this.f6283c << 3;
        byte b10 = Byte.MIN_VALUE;
        while (true) {
            f(b10);
            if (this.f6282b == 0) {
                break;
            }
            b10 = 0;
        }
        if (this.f6292m > 14) {
            m();
        }
        int[] iArr = this.f6291l;
        iArr[14] = (int) (j7 >>> 32);
        iArr[15] = (int) j7;
        m();
        f2.h.Y(bArr, this.f6284d, i10);
        f2.h.Y(bArr, this.e, i10 + 4);
        f2.h.Y(bArr, this.f6285f, i10 + 8);
        f2.h.Y(bArr, this.f6286g, i10 + 12);
        f2.h.Y(bArr, this.f6287h, i10 + 16);
        f2.h.Y(bArr, this.f6288i, i10 + 20);
        f2.h.Y(bArr, this.f6289j, i10 + 24);
        f2.h.Y(bArr, this.f6290k, i10 + 28);
        reset();
        return 32;
    }

    @Override // wa.a
    public final void e(wa.a aVar) {
        l((b) aVar);
    }

    @Override // ja.h
    public final void f(byte b10) {
        int i10 = this.f6282b;
        int i11 = i10 + 1;
        this.f6282b = i11;
        byte[] bArr = this.f6281a;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            n(0, bArr);
            this.f6282b = 0;
        }
        this.f6283c++;
    }

    @Override // ja.h
    public final int g() {
        return 64;
    }

    public final void l(b bVar) {
        byte[] bArr = bVar.f6281a;
        System.arraycopy(bArr, 0, this.f6281a, 0, bArr.length);
        this.f6282b = bVar.f6282b;
        this.f6283c = bVar.f6283c;
        this.f6284d = bVar.f6284d;
        this.e = bVar.e;
        this.f6285f = bVar.f6285f;
        this.f6286g = bVar.f6286g;
        this.f6287h = bVar.f6287h;
        this.f6288i = bVar.f6288i;
        this.f6289j = bVar.f6289j;
        this.f6290k = bVar.f6290k;
        int[] iArr = bVar.f6291l;
        System.arraycopy(iArr, 0, this.f6291l, 0, iArr.length);
        this.f6292m = bVar.f6292m;
    }

    public final void m() {
        int[] iArr = this.f6291l;
        for (int i10 = 16; i10 <= 63; i10++) {
            int i11 = iArr[i10 - 2];
            int i12 = ((i11 >>> 10) ^ (((i11 >>> 17) | (i11 << 15)) ^ ((i11 >>> 19) | (i11 << 13)))) + iArr[i10 - 7];
            int i13 = iArr[i10 - 15];
            iArr[i10] = i12 + ((i13 >>> 3) ^ (((i13 >>> 7) | (i13 << 25)) ^ ((i13 >>> 18) | (i13 << 14)))) + iArr[i10 - 16];
        }
        int i14 = this.f6284d;
        int i15 = this.e;
        int i16 = this.f6285f;
        int i17 = this.f6286g;
        int i18 = this.f6287h;
        int i19 = this.f6288i;
        int i20 = this.f6289j;
        int i21 = this.f6290k;
        int i22 = 0;
        for (int i23 = 0; i23 < 8; i23++) {
            int h6 = h(i18, i19, i20) + k(i18);
            int[] iArr2 = f6280n;
            int i24 = h6 + iArr2[i22] + iArr[i22] + i21;
            int i25 = i17 + i24;
            int i26 = i(i14, i15, i16) + j(i14) + i24;
            int i27 = i22 + 1;
            int h10 = h(i25, i18, i19) + k(i25) + iArr2[i27] + iArr[i27] + i20;
            int i28 = i16 + h10;
            int i29 = i(i26, i14, i15) + j(i26) + h10;
            int i30 = i22 + 2;
            int h11 = h(i28, i25, i18) + k(i28) + iArr2[i30] + iArr[i30] + i19;
            int i31 = i15 + h11;
            int i32 = i(i29, i26, i14) + j(i29) + h11;
            int i33 = i22 + 3;
            int h12 = h(i31, i28, i25) + k(i31) + iArr2[i33] + iArr[i33] + i18;
            int i34 = i14 + h12;
            int i35 = i(i32, i29, i26) + j(i32) + h12;
            int i36 = i22 + 4;
            int h13 = h(i34, i31, i28) + k(i34) + iArr2[i36] + iArr[i36] + i25;
            i21 = i26 + h13;
            i17 = i(i35, i32, i29) + j(i35) + h13;
            int i37 = i22 + 5;
            int h14 = h(i21, i34, i31) + k(i21) + iArr2[i37] + iArr[i37] + i28;
            i20 = i29 + h14;
            i16 = i(i17, i35, i32) + j(i17) + h14;
            int i38 = i22 + 6;
            int h15 = h(i20, i21, i34) + k(i20) + iArr2[i38] + iArr[i38] + i31;
            i19 = i32 + h15;
            i15 = i(i16, i17, i35) + j(i16) + h15;
            int i39 = i22 + 7;
            int h16 = h(i19, i20, i21) + k(i19) + iArr2[i39] + iArr[i39] + i34;
            i18 = i35 + h16;
            i14 = i(i15, i16, i17) + j(i15) + h16;
            i22 += 8;
        }
        this.f6284d += i14;
        this.e += i15;
        this.f6285f += i16;
        this.f6286g += i17;
        this.f6287h += i18;
        this.f6288i += i19;
        this.f6289j += i20;
        this.f6290k += i21;
        this.f6292m = 0;
        for (int i40 = 0; i40 < 16; i40++) {
            iArr[i40] = 0;
        }
    }

    public final void n(int i10, byte[] bArr) {
        this.f6291l[this.f6292m] = f2.h.F(i10, bArr);
        int i11 = this.f6292m + 1;
        this.f6292m = i11;
        if (i11 == 16) {
            m();
        }
    }

    @Override // ja.h
    public final void reset() {
        this.f6283c = 0L;
        this.f6282b = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f6281a;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        this.f6284d = 1779033703;
        this.e = -1150833019;
        this.f6285f = 1013904242;
        this.f6286g = -1521486534;
        this.f6287h = 1359893119;
        this.f6288i = -1694144372;
        this.f6289j = 528734635;
        this.f6290k = 1541459225;
        this.f6292m = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f6291l;
            if (i11 != iArr.length) {
                iArr[i11] = 0;
                i11++;
            } else {
                return;
            }
        }
    }

    @Override // ja.h
    public final void update(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        int max = Math.max(0, i11);
        int i13 = this.f6282b;
        byte[] bArr2 = this.f6281a;
        if (i13 != 0) {
            int i14 = 0;
            while (true) {
                if (i14 < max) {
                    int i15 = this.f6282b;
                    int i16 = i15 + 1;
                    this.f6282b = i16;
                    int i17 = i14 + 1;
                    bArr2[i15] = bArr[i14 + i10];
                    if (i16 == 4) {
                        n(0, bArr2);
                        this.f6282b = 0;
                        i12 = i17;
                        break;
                    }
                    i14 = i17;
                } else {
                    i12 = i14;
                    break;
                }
            }
        }
        int i18 = max - 3;
        while (i12 < i18) {
            n(i10 + i12, bArr);
            i12 += 4;
        }
        while (i12 < max) {
            int i19 = this.f6282b;
            this.f6282b = i19 + 1;
            bArr2[i19] = bArr[i12 + i10];
            i12++;
        }
        this.f6283c += max;
    }

    public b(b bVar) {
        byte[] bArr = new byte[4];
        this.f6281a = bArr;
        byte[] bArr2 = bVar.f6281a;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        this.f6282b = bVar.f6282b;
        this.f6283c = bVar.f6283c;
    }
}
