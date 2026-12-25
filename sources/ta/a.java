package ta;

import f2.g;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f8614a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f8615b = {-32595792, -7943725, 4688975, 3500415, 6194736, 33281959, -12573105, -1002827, 163343, 5703241};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            iArr3[i10] = iArr[i10] + iArr2[i10];
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i10 = 0; i10 < 10; i10++) {
            int i11 = iArr[i10];
            int i12 = iArr2[i10];
            iArr3[i10] = i11 + i12;
            iArr4[i10] = i11 - i12;
        }
    }

    public static void c(int i10, int i11, int[] iArr, int[] iArr2) {
        for (int i12 = 0; i12 < 10; i12++) {
            int i13 = iArr2[i12];
            iArr2[i12] = i13 ^ ((iArr[i11 + i12] ^ i13) & i10);
        }
    }

    public static void d(int i10, int[] iArr) {
        int i11 = 0 - i10;
        for (int i12 = 0; i12 < 10; i12++) {
            iArr[i12] = (iArr[i12] ^ i11) - i11;
        }
    }

    public static void e(int i10, int i11, int[] iArr, int[] iArr2) {
        for (int i12 = 0; i12 < 10; i12++) {
            iArr2[i11 + i12] = iArr[i10 + i12];
        }
    }

    public static void f(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0 - i10;
        for (int i12 = 0; i12 < 10; i12++) {
            int i13 = iArr[i12];
            int i14 = iArr2[i12];
            int i15 = (i13 ^ i14) & i11;
            iArr[i12] = i13 ^ i15;
            iArr2[i12] = i14 ^ i15;
        }
    }

    public static void g(int i10, int i11, byte[] bArr, int[] iArr) {
        int i12 = i(i10, bArr);
        int i13 = i(i10 + 4, bArr);
        int i14 = i(i10 + 8, bArr);
        int i15 = i(i10 + 12, bArr);
        iArr[i11] = i12 & 67108863;
        iArr[i11 + 1] = ((i12 >>> 26) | (i13 << 6)) & 67108863;
        iArr[i11 + 2] = ((i13 >>> 20) | (i14 << 12)) & 33554431;
        iArr[i11 + 3] = 67108863 & ((i15 << 19) | (i14 >>> 13));
        iArr[i11 + 4] = i15 >>> 7;
    }

    public static void h(int i10, int i11, int[] iArr, int[] iArr2) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        iArr2[i11] = i12 & 67108863;
        iArr2[i11 + 1] = ((i12 >>> 26) | (i13 << 6)) & 67108863;
        iArr2[i11 + 2] = ((i13 >>> 20) | (i14 << 12)) & 33554431;
        iArr2[i11 + 3] = 67108863 & ((i15 << 19) | (i14 >>> 13));
        iArr2[i11 + 4] = i15 >>> 7;
    }

    public static int i(int i10, byte[] bArr) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static void j(int i10, int i11, byte[] bArr, int[] iArr) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        l(bArr, (i13 << 26) | i12, i11);
        l(bArr, (i13 >>> 6) | (i14 << 20), i11 + 4);
        l(bArr, (i14 >>> 12) | (i15 << 13), i11 + 8);
        l(bArr, (i16 << 7) | (i15 >>> 19), i11 + 12);
    }

    public static void k(int i10, int i11, int[] iArr, int[] iArr2) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        iArr2[i11] = (i13 << 26) | i12;
        iArr2[i11 + 1] = (i13 >>> 6) | (i14 << 20);
        iArr2[i11 + 2] = (i14 >>> 12) | (i15 << 13);
        iArr2[i11 + 3] = (i16 << 7) | (i15 >>> 19);
    }

    public static void l(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static void m(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        e(0, 0, iArr, iArr3);
        r(iArr3);
        k(0, 0, iArr3, iArr4);
        k(5, 4, iArr3, iArr4);
        int[] iArr5 = f8614a;
        int length = iArr5.length;
        int i10 = 1;
        int numberOfLeadingZeros = (length << 5) - Integer.numberOfLeadingZeros(iArr5[length - 1]);
        int i11 = 30;
        int i12 = (numberOfLeadingZeros + 29) / 30;
        int[] iArr6 = new int[i12];
        int[] iArr7 = new int[i12];
        int[] iArr8 = new int[i12];
        int[] iArr9 = new int[i12];
        int[] iArr10 = new int[i12];
        iArr7[0] = 1;
        g.x(numberOfLeadingZeros, iArr4, iArr9);
        g.x(numberOfLeadingZeros, iArr5, iArr10);
        System.arraycopy(iArr10, 0, iArr8, 0, i12);
        int L = g.L(iArr10[0]);
        int i13 = 0;
        int i14 = (int) (((numberOfLeadingZeros * 150964) + 99243) >>> 16);
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16 += 30) {
            int i17 = iArr8[i13];
            int i18 = iArr9[i13];
            int i19 = L;
            int i20 = i10;
            int i21 = i13;
            int i22 = i21;
            int i23 = i22;
            int i24 = 1073741824;
            int i25 = 1073741824;
            while (i22 < i11) {
                int i26 = i11;
                int i27 = i15 >> 31;
                int i28 = i22;
                int i29 = -(i18 & 1);
                int i30 = i18 - ((i17 ^ i27) & i29);
                int i31 = i21 - ((i24 ^ i27) & i29);
                int i32 = i25 - ((i23 ^ i27) & i29);
                int i33 = i29 & (~i27);
                i15 = (i15 ^ i33) + 1;
                i17 += i30 & i33;
                i24 += i31 & i33;
                i23 += i33 & i32;
                i18 = i30 >> 1;
                i21 = i31 >> 1;
                i25 = i32 >> 1;
                i22 = i28 + 1;
                i11 = i26;
            }
            int[] iArr11 = {i24, i23, i21, i25};
            int[] iArr12 = iArr9;
            g.W(i12, iArr6, iArr7, iArr11, i19, iArr10);
            g.X(i12, iArr8, iArr12, iArr11);
            i13 = i13;
            iArr9 = iArr12;
            L = i19;
            i10 = i20;
            i14 = i14;
        }
        int i34 = i10;
        int[] iArr13 = iArr9;
        int i35 = i13;
        int i36 = i12 - 1;
        int i37 = iArr8[i36] >> 31;
        int i38 = i35;
        for (int i39 = i38; i39 < i36; i39++) {
            int i40 = ((iArr8[i39] ^ i37) - i37) + i38;
            iArr8[i39] = i40 & 1073741823;
            i38 = i40 >> 30;
        }
        iArr8[i36] = ((iArr8[i36] ^ i37) - i37) + i38;
        int i41 = iArr6[i36] >> 31;
        int i42 = i35;
        for (int i43 = i42; i43 < i36; i43++) {
            int i44 = (((iArr6[i43] + (iArr10[i43] & i41)) ^ i37) - i37) + i42;
            iArr6[i43] = i44 & 1073741823;
            i42 = i44 >> 30;
        }
        int i45 = (((iArr6[i36] + (i41 & iArr10[i36])) ^ i37) - i37) + i42;
        iArr6[i36] = i45;
        int i46 = i45 >> 31;
        int i47 = i35;
        for (int i48 = i47; i48 < i36; i48++) {
            int i49 = iArr6[i48] + (iArr10[i48] & i46) + i47;
            iArr6[i48] = i49 & 1073741823;
            i47 = i49 >> 30;
        }
        iArr6[i36] = iArr6[i36] + (i46 & iArr10[i36]) + i47;
        g.v(numberOfLeadingZeros, iArr6, iArr4);
        g.y(i12, i34, iArr8);
        g.y(i12, i35, iArr13);
        h(0, 0, iArr4, iArr2);
        h(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & 16777215;
    }

    public static int n(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 10; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void o(int[] iArr, int[] iArr2) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        long j7 = 121666;
        long j9 = i12 * j7;
        int i19 = ((int) j9) & 33554431;
        long j10 = j9 >> 25;
        long j11 = i14 * j7;
        int i20 = ((int) j11) & 33554431;
        long j12 = i17 * j7;
        long j13 = iArr[9] * j7;
        int i21 = ((int) j13) & 33554431;
        long j14 = (i10 * j7) + ((j13 >> 25) * 38);
        iArr2[0] = ((int) j14) & 67108863;
        long j15 = (i15 * j7) + (j11 >> 25);
        iArr2[5] = ((int) j15) & 67108863;
        long j16 = (i11 * j7) + (j14 >> 26);
        iArr2[1] = ((int) j16) & 67108863;
        long j17 = (i13 * j7) + j10;
        iArr2[3] = ((int) j17) & 67108863;
        long j18 = (i16 * j7) + (j15 >> 26);
        iArr2[6] = ((int) j18) & 67108863;
        long j19 = (i18 * j7) + (j12 >> 25);
        iArr2[8] = ((int) j19) & 67108863;
        iArr2[2] = ((int) (j16 >> 26)) + i19;
        iArr2[4] = i20 + ((int) (j17 >> 26));
        iArr2[7] = (((int) j12) & 33554431) + ((int) (j18 >> 26));
        iArr2[9] = i21 + ((int) (j19 >> 26));
    }

    public static void p(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = iArr[0];
        int i11 = iArr2[0];
        int i12 = iArr[1];
        int i13 = iArr2[1];
        int i14 = iArr[2];
        int i15 = iArr2[2];
        int i16 = iArr[3];
        int i17 = iArr2[3];
        int i18 = iArr[4];
        int i19 = iArr2[4];
        int i20 = iArr[5];
        int i21 = iArr2[5];
        int i22 = iArr[6];
        int i23 = iArr2[6];
        int i24 = iArr[7];
        int i25 = iArr2[7];
        int i26 = iArr[8];
        int i27 = iArr2[8];
        int i28 = iArr[9];
        int i29 = iArr2[9];
        long j7 = i10;
        long j9 = i11;
        long j10 = j7 * j9;
        long j11 = i13;
        long j12 = j7 * j11;
        long j13 = i12;
        long j14 = (j13 * j9) + j12;
        long j15 = i15;
        long j16 = (j13 * j11) + (j7 * j15);
        long j17 = i14;
        long j18 = (j17 * j9) + j16;
        long j19 = ((j17 * j11) + (j13 * j15)) << 1;
        long j20 = i17;
        long j21 = j7 * j20;
        long j22 = i16;
        long b10 = e2.a.b(j22, j9, j21, j19);
        long j23 = (j17 * j15) << 1;
        long j24 = i19;
        long j25 = i18;
        long b11 = e2.a.b(j25, j9, (j22 * j11) + (j13 * j20) + (j7 * j24), j23);
        long j26 = ((j25 * j11) + ((j22 * j15) + ((j17 * j20) + (j13 * j24)))) << 1;
        long j27 = (j22 * j20) + (((j25 * j15) + (j17 * j24)) << 1);
        long j28 = (j25 * j20) + (j22 * j24);
        long j29 = (j25 * j24) << 1;
        long j30 = i20;
        long j31 = i21;
        long j32 = j30 * j31;
        long j33 = i23;
        long j34 = j30 * j33;
        long j35 = i22;
        long j36 = (j35 * j31) + j34;
        long j37 = i25;
        long j38 = (j35 * j33) + (j30 * j37);
        long j39 = i24;
        long j40 = i27;
        long j41 = j30 * j40;
        long j42 = i26;
        long b12 = e2.a.b(j42, j31, j41, ((j39 * j33) + (j35 * j37)) << 1);
        long j43 = i29;
        long j44 = (j42 * j33) + (j35 * j40) + (j30 * j43);
        long j45 = i28;
        long b13 = e2.a.b(j45, j31, j44, (j39 * j37) << 1);
        long j46 = j10 - (((j33 * j45) + ((j42 * j37) + ((j39 * j40) + (j35 * j43)))) * 76);
        long j47 = j14 - (((j42 * j40) + (((j37 * j45) + (j39 * j43)) << 1)) * 38);
        long j48 = j18 - (((j45 * j40) + (j42 * j43)) * 38);
        long j49 = b10 - ((j43 * j45) * 76);
        long j50 = j26 - j32;
        long j51 = j27 - j36;
        long j52 = j28 - ((j39 * j31) + j38);
        long j53 = j29 - b12;
        long j54 = i10 + i20;
        long j55 = i11 + i21;
        long j56 = j54 * j55;
        long j57 = i13 + i23;
        long j58 = j54 * j57;
        long j59 = i12 + i22;
        long j60 = (j59 * j55) + j58;
        long j61 = i15 + i25;
        long j62 = i14 + i24;
        long j63 = (j62 * j55) + (j59 * j57) + (j54 * j61);
        long j64 = ((j62 * j57) + (j59 * j61)) << 1;
        long j65 = i17 + i27;
        long j66 = i16 + i26;
        long b14 = e2.a.b(j66, j55, j54 * j65, j64);
        long j67 = i19 + i29;
        long j68 = i18 + i28;
        long b15 = e2.a.b(j68, j55, (j66 * j57) + (j59 * j65) + (j54 * j67), (j62 * j61) << 1);
        long j69 = ((j57 * j68) + ((j66 * j61) + ((j62 * j65) + (j59 * j67)))) << 1;
        long j70 = (j66 * j65) + (((j61 * j68) + (j62 * j67)) << 1);
        long j71 = (j68 * j65) + (j66 * j67);
        long j72 = (j67 * j68) << 1;
        long j73 = (b14 - j49) + j53;
        int i30 = ((int) j73) & 67108863;
        long j74 = ((b15 - b11) - b13) + (j73 >> 26);
        int i31 = ((int) j74) & 33554431;
        long j75 = ((((j74 >> 25) + j69) - j50) * 38) + j46;
        iArr3[0] = ((int) j75) & 67108863;
        long j76 = ((j70 - j51) * 38) + j47 + (j75 >> 26);
        iArr3[1] = ((int) j76) & 67108863;
        long j77 = ((j71 - j52) * 38) + j48 + (j76 >> 26);
        iArr3[2] = ((int) j77) & 33554431;
        long j78 = ((j72 - j53) * 38) + j49 + (j77 >> 25);
        iArr3[3] = ((int) j78) & 67108863;
        long b16 = e2.a.b(b13, 38L, b11, j78 >> 26);
        iArr3[4] = ((int) b16) & 33554431;
        long j79 = (j56 - j46) + j50 + (b16 >> 25);
        iArr3[5] = ((int) j79) & 67108863;
        long j80 = (j60 - j47) + j51 + (j79 >> 26);
        iArr3[6] = ((int) j80) & 67108863;
        long j81 = (j63 - j48) + j52 + (j80 >> 26);
        iArr3[7] = ((int) j81) & 33554431;
        long j82 = (j81 >> 25) + i30;
        iArr3[8] = ((int) j82) & 67108863;
        iArr3[9] = i31 + ((int) (j82 >> 26));
    }

    public static void q(int[] iArr, int[] iArr2) {
        for (int i10 = 0; i10 < 10; i10++) {
            iArr2[i10] = -iArr[i10];
        }
    }

    public static void r(int[] iArr) {
        int i10 = (iArr[9] >>> 23) & 1;
        t(i10, iArr);
        t(-i10, iArr);
    }

    public static void s(int[] iArr) {
        iArr[0] = 1;
        for (int i10 = 1; i10 < 10; i10++) {
            iArr[i10] = 0;
        }
    }

    public static void t(int i10, int[] iArr) {
        int i11 = iArr[9];
        long j7 = (((i11 >> 24) + i10) * 19) + iArr[0];
        iArr[0] = ((int) j7) & 67108863;
        long j9 = (j7 >> 26) + iArr[1];
        iArr[1] = ((int) j9) & 67108863;
        long j10 = (j9 >> 26) + iArr[2];
        iArr[2] = ((int) j10) & 33554431;
        long j11 = (j10 >> 25) + iArr[3];
        iArr[3] = ((int) j11) & 67108863;
        long j12 = (j11 >> 26) + iArr[4];
        iArr[4] = ((int) j12) & 33554431;
        long j13 = (j12 >> 25) + iArr[5];
        iArr[5] = ((int) j13) & 67108863;
        long j14 = (j13 >> 26) + iArr[6];
        iArr[6] = ((int) j14) & 67108863;
        long j15 = (j14 >> 26) + iArr[7];
        iArr[7] = 33554431 & ((int) j15);
        long j16 = (j15 >> 25) + iArr[8];
        iArr[8] = 67108863 & ((int) j16);
        iArr[9] = (16777215 & i11) + ((int) (j16 >> 26));
    }

    public static void u(int i10, int[] iArr, int[] iArr2) {
        v(iArr, iArr2);
        while (true) {
            i10--;
            if (i10 > 0) {
                v(iArr2, iArr2);
            } else {
                return;
            }
        }
    }

    public static void v(int[] iArr, int[] iArr2) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        long j7 = i10;
        long j9 = j7 * j7;
        long j10 = i11 * 2;
        long j11 = j7 * j10;
        long j12 = i12 * 2;
        long j13 = j7 * j12;
        long j14 = i11;
        long j15 = (j14 * j14) + j13;
        long j16 = i13 * 2;
        long j17 = (j7 * j16) + (j10 * j12);
        long j18 = i14 * 2;
        long j19 = (j14 * j16) + (j7 * j18) + (i12 * j12);
        long j20 = (j12 * j16) + (j10 * j18);
        long j21 = j12 * j18;
        long j22 = i13;
        long j23 = (j22 * j22) + j21;
        long j24 = j22 * j18;
        long j25 = i15;
        long j26 = j25 * j25;
        long j27 = i16 * 2;
        long j28 = j25 * j27;
        long j29 = i17 * 2;
        long j30 = j25 * j29;
        long j31 = i16;
        long j32 = (j31 * j31) + j30;
        long j33 = j27 * j29;
        long j34 = i18 * 2;
        long j35 = i19 * 2;
        long j36 = (j31 * j34) + (j25 * j35) + (i17 * j29);
        long j37 = (j29 * j34) + (j27 * j35);
        long j38 = j29 * j35;
        long j39 = i18;
        long j40 = j9 - (j37 * 38);
        long j41 = j11 - (((j39 * j39) + j38) * 38);
        long j42 = j15 - ((j39 * j35) * 38);
        long j43 = j17 - ((i19 * j35) * 38);
        long j44 = j20 - j26;
        long j45 = j23 - j28;
        long j46 = j24 - j32;
        long j47 = (i14 * j18) - ((j25 * j34) + j33);
        int i20 = i11 + i16;
        int i21 = i12 + i17;
        int i22 = i13 + i18;
        int i23 = i14 + i19;
        long j48 = i10 + i15;
        long j49 = i20 * 2;
        long j50 = j48 * j49;
        long j51 = i21 * 2;
        long j52 = i20;
        long j53 = (j52 * j52) + (j48 * j51);
        long j54 = i22 * 2;
        long j55 = i23 * 2;
        long j56 = i22;
        long j57 = i23 * j55;
        long j58 = (((j48 * j54) + (j49 * j51)) - j43) + j47;
        int i24 = ((int) j58) & 67108863;
        long j59 = ((((j52 * j54) + ((j48 * j55) + (i21 * j51))) - j19) - j36) + (j58 >> 26);
        int i25 = ((int) j59) & 33554431;
        long j60 = ((((j59 >> 25) + ((j54 * j51) + (j49 * j55))) - j44) * 38) + j40;
        iArr2[0] = ((int) j60) & 67108863;
        long j61 = ((((j56 * j56) + (j51 * j55)) - j45) * 38) + j41 + (j60 >> 26);
        iArr2[1] = ((int) j61) & 67108863;
        long j62 = (((j56 * j55) - j46) * 38) + j42 + (j61 >> 26);
        iArr2[2] = ((int) j62) & 33554431;
        long j63 = ((j57 - j47) * 38) + j43 + (j62 >> 25);
        iArr2[3] = ((int) j63) & 67108863;
        long b10 = e2.a.b(j36, 38L, j19, j63 >> 26);
        iArr2[4] = ((int) b10) & 33554431;
        long j64 = ((j48 * j48) - j40) + j44 + (b10 >> 25);
        iArr2[5] = ((int) j64) & 67108863;
        long j65 = (j50 - j41) + j45 + (j64 >> 26);
        iArr2[6] = ((int) j65) & 67108863;
        long j66 = (j53 - j42) + j46 + (j65 >> 26);
        iArr2[7] = ((int) j66) & 33554431;
        long j67 = (j66 >> 25) + i24;
        iArr2[8] = ((int) j67) & 67108863;
        iArr2[9] = i25 + ((int) (j67 >> 26));
    }

    public static void w(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            iArr3[i10] = iArr[i10] - iArr2[i10];
        }
    }
}
