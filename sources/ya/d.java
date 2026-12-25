package ya;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f10363a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 0, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8, 12, 16, 12, 12, 20, 12, 16, 24, 28, 12, 12, 32, 12, 36, 12, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 32, 32, 24, 40, 28, 12, 12, 48, 52, 52, 52, 48, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 24, 12, 28, 12, 12, 12, 56, 60, 60, 60, 56, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 24, 12, 28, 12, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 
    40, 40, 40, 40, 40, 40, 40, 40, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 56, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 18, 18, 18, 18, 19, 19, 19, 19, 20, 20, 20, 20, 21, 21, 21, 21, 22, 22, 22, 22, 23, 23, 23, 23, 24, 24, 24, 24, 25, 25, 25, 25, 26, 26, 26, 26, 27, 27, 27, 27, 28, 28, 28, 28, 29, 29, 29, 29, 30, 30, 30, 30, 31, 31, 31, 31, 32, 32, 32, 32, 33, 33, 33, 33, 34, 34, 34, 34, 35, 35, 35, 35, 36, 36, 36, 36, 37, 37, 37, 37, 38, 38, 38, 38, 39, 39, 39, 39, 40, 40, 40, 40, 41, 41, 41, 41, 42, 42, 42, 42, 43, 43, 43, 43, 44, 44, 44, 44, 45, 45, 45, 45, 46, 46, 46, 46, 47, 47, 47, 47, 48, 48, 48, 48, 49, 49, 49, 49, 50, 50, 50, 50, 51, 51, 51, 51, 52, 52, 52, 52, 53, 53, 53, 53, 54, 54, 54, 54, 55, 55, 55, 55, 56, 56, 56, 56, 57, 57, 57, 57, 58, 58, 58, 58, 59, 59, 59, 59, 60, 60, 60, 60, 61, 61, 61, 61, 62, 62, 62, 62, 63, 63, 63, 63, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f10364b = {1024, 1536, 1280, 1536, 0, 256, 768, 512};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f10365c = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f10366d = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    public static final int[] e = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f10367f = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f10368g = {0, 0, 0, 0, 0, 4096, 9216, 21504, 35840, 44032, 53248, 63488, 74752, 87040, 93696, 100864, 104704, 106752, 108928, 113536, 115968, 118528, 119872, 121280, 122016};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f10369h = {0, 0, 0, 0, 10, 10, 11, 11, 10, 10, 10, 10, 10, 9, 9, 8, 7, 7, 8, 7, 7, 6, 6, 5, 5};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f10370i = {1, 5, 9, 13, 17, 25, 33, 41, 49, 65, 81, 97, 113, 145, 177, 209, 241, 305, 369, 497, 753, 1265, 2289, 4337, 8433, 16625};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f10371j = {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 7, 8, 9, 10, 11, 12, 13, 24};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f10372k = {0, 1, 2, 3, 4, 5, 6, 8, 10, 14, 18, 26, 34, 50, 66, 98, 130, 194, 322, 578, 1090, 2114, 6210, 22594};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f10373l = {0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 12, 14, 24};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f10374m = {2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 14, 18, 22, 30, 38, 54, 70, 102, 134, 198, 326, 582, 1094, 2118};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f10375n = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 24};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f10376o = {0, 0, 8, 8, 0, 16, 8, 16, 16};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f10377p = {0, 8, 0, 8, 16, 0, 16, 8, 16};

    /* renamed from: q, reason: collision with root package name */
    public static final byte[] f10378q = new byte[1024];

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f10379r = new int[1024];

    public static void a(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        int i13;
        int i14;
        int i15;
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i16 = 0;
        for (int i17 = 0; i17 < i12; i17++) {
            int i18 = iArr2[i17];
            iArr4[i18] = iArr4[i18] + 1;
        }
        iArr5[1] = 0;
        int i19 = 1;
        while (i19 < 15) {
            int i20 = i19 + 1;
            iArr5[i20] = iArr5[i19] + iArr4[i19];
            i19 = i20;
        }
        for (int i21 = 0; i21 < i12; i21++) {
            int i22 = iArr2[i21];
            if (i22 != 0) {
                int i23 = iArr5[i22];
                iArr5[i22] = i23 + 1;
                iArr3[i23] = i21;
            }
        }
        int i24 = 1 << i11;
        if (iArr5[15] == 1) {
            for (int i25 = 0; i25 < i24; i25++) {
                iArr[i10 + i25] = iArr3[0];
            }
            return;
        }
        int i26 = 2;
        int i27 = 2;
        int i28 = 0;
        int i29 = 1;
        while (i29 <= i11) {
            while (iArr4[i29] > 0) {
                int i30 = i10 + i16;
                int i31 = i28 + 1;
                int i32 = (i29 << 16) | iArr3[i28];
                int i33 = i24;
                do {
                    i33 -= i27;
                    iArr[i30 + i33] = i32;
                } while (i33 > 0);
                int i34 = 1 << (i29 - 1);
                while ((i16 & i34) != 0) {
                    i34 >>= 1;
                }
                i16 = (i16 & (i34 - 1)) + i34;
                iArr4[i29] = iArr4[i29] - 1;
                i28 = i31;
            }
            i29++;
            i27 <<= 1;
        }
        int i35 = i24 - 1;
        int i36 = i11 + 1;
        int i37 = -1;
        int i38 = i10;
        while (i36 <= 15) {
            while (iArr4[i36] > 0) {
                int i39 = i16 & i35;
                if (i39 != i37) {
                    int i40 = i38 + i24;
                    int i41 = 1 << (i36 - i11);
                    int i42 = i36;
                    while (i42 < 15) {
                        int i43 = i41 - iArr4[i42];
                        if (i43 <= 0) {
                            break;
                        }
                        i42++;
                        i41 = i43 << 1;
                    }
                    int i44 = i42 - i11;
                    iArr[i10 + i39] = ((i44 + i11) << 16) | ((i40 - i10) - i39);
                    i13 = i39;
                    i15 = i40;
                    i14 = 1 << i44;
                } else {
                    i13 = i37;
                    i14 = i24;
                    i15 = i38;
                }
                int i45 = i15 + (i16 >> i11);
                int i46 = i28 + 1;
                int i47 = ((i36 - i11) << 16) | iArr3[i28];
                int i48 = i14;
                do {
                    i48 -= i26;
                    iArr[i45 + i48] = i47;
                } while (i48 > 0);
                int i49 = 1 << (i36 - 1);
                while ((i16 & i49) != 0) {
                    i49 >>= 1;
                }
                i16 = (i16 & (i49 - 1)) + i49;
                iArr4[i36] = iArr4[i36] - 1;
                i24 = i14;
                i38 = i15;
                i37 = i13;
                i28 = i46;
            }
            i36++;
            i26 <<= 1;
        }
    }

    public static void b(f fVar, int i10) {
        int i11;
        a aVar = fVar.f10383c;
        int[] iArr = fVar.f10395p;
        int i12 = i10 * 2;
        a.b(aVar);
        int i13 = i10 * 1080;
        int g5 = g(fVar.e, i13, aVar);
        int[] iArr2 = fVar.f10393n;
        int[] iArr3 = fVar.f10385f;
        a.b(aVar);
        int g10 = g(iArr3, i13, aVar);
        iArr2[i10] = a.d(aVar, f10371j[g10]) + f10370i[g10];
        if (g5 == 1) {
            i11 = iArr[i12 + 1] + 1;
        } else if (g5 == 0) {
            i11 = iArr[i12];
        } else {
            i11 = g5 - 2;
        }
        int i14 = fVar.f10394o[i10];
        if (i11 >= i14) {
            i11 -= i14;
        }
        int i15 = i12 + 1;
        iArr[i12] = iArr[i15];
        iArr[i15] = i11;
    }

    public static int c(int i10, byte[] bArr, a aVar) {
        int i11;
        int i12;
        a.e(aVar);
        if (a.d(aVar, 1) != 0) {
            int d10 = a.d(aVar, 3);
            if (d10 == 0) {
                i11 = 1;
            } else {
                i11 = a.d(aVar, d10) + (1 << d10);
            }
        } else {
            i11 = 0;
        }
        int i13 = i11 + 1;
        if (i13 == 1) {
            int i14 = 0;
            while (i14 < i10) {
                int min = Math.min(i14 + 1024, i10) - i14;
                System.arraycopy(f10378q, 0, bArr, i14, min);
                i14 += min;
            }
        } else {
            if (a.d(aVar, 1) == 1) {
                i12 = a.d(aVar, 4) + 1;
            } else {
                i12 = 0;
            }
            int[] iArr = new int[1080];
            f(i13 + i12, iArr, 0, aVar);
            int i15 = 0;
            while (i15 < i10) {
                a.e(aVar);
                a.b(aVar);
                int g5 = g(iArr, 0, aVar);
                if (g5 == 0) {
                    bArr[i15] = 0;
                } else if (g5 <= i12) {
                    for (int d11 = a.d(aVar, g5) + (1 << g5); d11 != 0; d11--) {
                        if (i15 < i10) {
                            bArr[i15] = 0;
                            i15++;
                        } else {
                            throw new RuntimeException("Corrupted context map");
                        }
                    }
                } else {
                    bArr[i15] = (byte) (g5 - i12);
                }
                i15++;
            }
            if (a.d(aVar, 1) == 1) {
                int[] iArr2 = new int[256];
                for (int i16 = 0; i16 < 256; i16++) {
                    iArr2[i16] = i16;
                }
                for (int i17 = 0; i17 < i10; i17++) {
                    int i18 = bArr[i17] & 255;
                    int i19 = iArr2[i18];
                    bArr[i17] = (byte) i19;
                    if (i18 != 0) {
                        while (i18 > 0) {
                            iArr2[i18] = iArr2[i18 - 1];
                            i18--;
                        }
                        iArr2[0] = i19;
                    }
                }
            }
        }
        return i13;
    }

    public static void d(f fVar) {
        b(fVar, 0);
        int i10 = fVar.f10395p[1];
        int i11 = i10 << 6;
        fVar.A = i11;
        fVar.f10401v = fVar.f10390k.f10099c[fVar.f10405z[i11] & 255];
        byte b10 = fVar.f10404y[i10];
        int[] iArr = f10364b;
        fVar.C = iArr[b10];
        fVar.D = iArr[b10 + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0154, code lost:
    
        throw new java.lang.RuntimeException("Invalid backward reference");
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0039. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0609 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0442 A[LOOP:7: B:108:0x0442->B:115:0x0489, LOOP_START, PHI: r11
      0x0442: PHI (r11v65 char) = (r11v40 char), (r11v67 char) binds: [B:107:0x0440, B:115:0x0489] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0611  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(ya.f r30) {
        /*
            Method dump skipped, instructions count: 2152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ya.d.e(ya.f):void");
    }

    public static void f(int i10, int[] iArr, int i11, a aVar) {
        int i12;
        int i13;
        int i14;
        boolean z3;
        int i15;
        int i16;
        a.e(aVar);
        int[] iArr2 = new int[i10];
        int d10 = a.d(aVar, 2);
        char c10 = 3;
        boolean z10 = false;
        boolean z11 = true;
        if (d10 == 1) {
            int i17 = i10 - 1;
            int[] iArr3 = new int[4];
            int d11 = a.d(aVar, 2) + 1;
            int i18 = 0;
            while (i17 != 0) {
                i17 >>= 1;
                i18++;
            }
            for (int i19 = 0; i19 < d11; i19++) {
                int d12 = a.d(aVar, i18) % i10;
                iArr3[i19] = d12;
                iArr2[d12] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (d11 != 1) {
                if (d11 != 2) {
                    if (d11 != 3) {
                        int i20 = iArr3[0];
                        int i21 = iArr3[1];
                        if (i20 != i21 && i20 != (i15 = iArr3[2]) && i20 != (i16 = iArr3[3]) && i21 != i15 && i21 != i16 && i15 != i16) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (a.d(aVar, 1) == 1) {
                            iArr2[iArr3[2]] = 3;
                            iArr2[iArr3[3]] = 3;
                        } else {
                            iArr2[iArr3[0]] = 2;
                        }
                        z11 = z3;
                    } else {
                        int i22 = iArr3[0];
                        int i23 = iArr3[1];
                        if (i22 != i23 && i22 != (i14 = iArr3[2]) && i23 != i14) {
                            z10 = true;
                        }
                    }
                } else {
                    int i24 = iArr3[0];
                    int i25 = iArr3[1];
                    if (i24 != i25) {
                        z10 = true;
                    }
                    iArr2[i25] = 1;
                }
                z11 = z10;
            }
        } else {
            int[] iArr4 = new int[18];
            int i26 = 0;
            int i27 = 32;
            while (d10 < 18 && i27 > 0) {
                int i28 = f10365c[d10];
                a.b(aVar);
                long j7 = aVar.f10359f;
                char c11 = c10;
                int i29 = aVar.f10360g;
                int i30 = f10367f[((int) (j7 >>> i29)) & 15];
                aVar.f10360g = i29 + (i30 >> 16);
                int i31 = i30 & 65535;
                iArr4[i28] = i31;
                if (i31 != 0) {
                    i27 -= 32 >> i31;
                    i26++;
                }
                d10++;
                c10 = c11;
            }
            if (i26 != 1 && i27 != 0) {
                z11 = false;
            }
            int[] iArr5 = new int[32];
            a(0, 5, 18, iArr5, iArr4);
            int i32 = 8;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int i36 = 32768;
            while (i33 < i10 && i36 > 0) {
                a.e(aVar);
                a.b(aVar);
                long j9 = aVar.f10359f;
                int i37 = aVar.f10360g;
                int i38 = iArr5[((int) (j9 >>> i37)) & 31];
                aVar.f10360g = i37 + (i38 >> 16);
                int i39 = i38 & 65535;
                if (i39 < 16) {
                    int i40 = i33 + 1;
                    iArr2[i33] = i39;
                    if (i39 != 0) {
                        i36 -= 32768 >> i39;
                        i32 = i39;
                    }
                    i33 = i40;
                    i35 = 0;
                } else {
                    int i41 = i39 - 14;
                    if (i39 == 16) {
                        i12 = i32;
                    } else {
                        i12 = 0;
                    }
                    if (i34 != i12) {
                        i34 = i12;
                        i35 = 0;
                    }
                    if (i35 > 0) {
                        i13 = (i35 - 2) << i41;
                    } else {
                        i13 = i35;
                    }
                    int d13 = a.d(aVar, i41) + 3 + i13;
                    int i42 = d13 - i35;
                    if (i33 + i42 <= i10) {
                        int i43 = 0;
                        while (i43 < i42) {
                            iArr2[i33] = i34;
                            i43++;
                            i33++;
                        }
                        if (i34 != 0) {
                            i36 -= i42 << (15 - i34);
                        }
                        i35 = d13;
                    } else {
                        throw new RuntimeException("symbol + repeatDelta > numSymbols");
                    }
                }
            }
            if (i36 == 0) {
                int i44 = i10 - i33;
                int i45 = 0;
                while (i45 < i44) {
                    int min = Math.min(i45 + 1024, i44) - i45;
                    System.arraycopy(f10379r, 0, iArr2, i33 + i45, min);
                    i45 += min;
                }
            } else {
                throw new RuntimeException("Unused space");
            }
        }
        if (z11) {
            a(i11, 8, i10, iArr, iArr2);
            return;
        }
        throw new RuntimeException("Can't readHuffmanCode");
    }

    public static int g(int[] iArr, int i10, a aVar) {
        long j7 = aVar.f10359f;
        int i11 = aVar.f10360g;
        int i12 = (int) (j7 >>> i11);
        int i13 = i10 + (i12 & 255);
        int i14 = iArr[i13];
        int i15 = i14 >> 16;
        int i16 = i14 & 65535;
        if (i15 <= 8) {
            aVar.f10360g = i11 + i15;
            return i16;
        }
        int i17 = iArr[i13 + i16 + ((i12 & ((1 << i15) - 1)) >>> 8)];
        aVar.f10360g = (i17 >> 16) + 8 + i11;
        return i17 & 65535;
    }
}
