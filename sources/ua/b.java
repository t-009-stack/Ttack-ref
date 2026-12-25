package ua;

import a8.u0;
import f2.f;
import f2.g;
import la.d;
import m1.r;
import s.r0;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f8965a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f8966b = {1886001095, 1339575613, 1980447930, 258412557, -95215574, -959694548, 2013120334, 2047061138};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f8967c = {-1886001114, -1339575614, -1980447931, -258412558, 95215573, 959694547, -2013120335, 100422509};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f8968d = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    public static final int[] e = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f8969f = {12052516, 1174424, 4087752, 38672185, 20040971, 21899680, 55468344, 20105554, 66708015, 9981791};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f8970g = {66430571, 45040722, 4842939, 15895846, 18981244, 46308410, 4697481, 8903007, 53646190, 12474675};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f8971h = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f8972i = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f8973j = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};

    /* renamed from: k, reason: collision with root package name */
    public static final Object f8974k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public static u0[] f8975l = null;

    /* renamed from: m, reason: collision with root package name */
    public static u0[] f8976m = null;

    /* renamed from: n, reason: collision with root package name */
    public static int[] f8977n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f8978o = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f8979p = {-1424848535, -487721339, 580428573, 1745064566, -770181698, 1036971123, 461123738, -1582065343, 1268693629, -889041821, -731974758, 43769659, 0, 0, 0, 16777216};

    public static void a(byte[] bArr, int[] iArr) {
        d(8, bArr, iArr);
    }

    public static int b(int i10, byte[] bArr) {
        return ((bArr[i10 + 2] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    public static int c(int i10, byte[] bArr) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static void d(int i10, byte[] bArr, int[] iArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = c(i11 * 4, bArr);
        }
    }

    public static boolean e(byte[] bArr, boolean z3, r rVar) {
        int i10 = (bArr[31] & 128) >>> 7;
        int[] iArr = rVar.f6539b;
        boolean z10 = false;
        ta.a.g(0, 0, bArr, iArr);
        ta.a.g(16, 5, bArr, iArr);
        iArr[9] = iArr[9] & 16777215;
        int[] iArr2 = new int[10];
        int[] iArr3 = new int[10];
        ta.a.v(iArr, iArr2);
        ta.a.p(f8971h, iArr2, iArr3);
        iArr2[0] = iArr2[0] - 1;
        iArr3[0] = iArr3[0] + 1;
        int[] iArr4 = rVar.f6538a;
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        ta.a.p(iArr2, iArr3, iArr5);
        ta.a.v(iArr3, iArr6);
        ta.a.p(iArr5, iArr6, iArr5);
        ta.a.v(iArr6, iArr6);
        ta.a.p(iArr6, iArr5, iArr6);
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        ta.a.v(iArr6, iArr7);
        ta.a.p(iArr6, iArr7, iArr7);
        int[] iArr9 = new int[10];
        ta.a.v(iArr7, iArr9);
        ta.a.p(iArr6, iArr9, iArr9);
        ta.a.u(2, iArr9, iArr9);
        ta.a.p(iArr7, iArr9, iArr9);
        int[] iArr10 = new int[10];
        ta.a.u(5, iArr9, iArr10);
        ta.a.p(iArr9, iArr10, iArr10);
        int[] iArr11 = new int[10];
        ta.a.u(5, iArr10, iArr11);
        ta.a.p(iArr9, iArr11, iArr11);
        ta.a.u(10, iArr11, iArr9);
        ta.a.p(iArr10, iArr9, iArr9);
        ta.a.u(25, iArr9, iArr10);
        ta.a.p(iArr9, iArr10, iArr10);
        ta.a.u(25, iArr10, iArr11);
        ta.a.p(iArr9, iArr11, iArr11);
        ta.a.u(50, iArr11, iArr9);
        ta.a.p(iArr10, iArr9, iArr9);
        ta.a.u(125, iArr9, iArr10);
        ta.a.p(iArr9, iArr10, iArr10);
        ta.a.u(2, iArr10, iArr9);
        ta.a.p(iArr9, iArr6, iArr8);
        ta.a.p(iArr8, iArr5, iArr8);
        int[] iArr12 = new int[10];
        ta.a.v(iArr8, iArr12);
        ta.a.p(iArr12, iArr3, iArr12);
        ta.a.w(iArr12, iArr2, iArr7);
        ta.a.r(iArr7);
        if (ta.a.n(iArr7) != 0) {
            ta.a.e(0, 0, iArr8, iArr4);
        } else {
            ta.a.a(iArr12, iArr2, iArr7);
            ta.a.r(iArr7);
            if (ta.a.n(iArr7) == 0) {
                return false;
            }
            ta.a.p(iArr8, ta.a.f8615b, iArr4);
        }
        ta.a.r(iArr4);
        if (i10 == 1 && ta.a.n(iArr4) != 0) {
            return false;
        }
        if (i10 != (iArr4[0] & 1)) {
            z10 = true;
        }
        if (z3 ^ z10) {
            ta.a.q(iArr4, iArr4);
            ta.a.r(iArr4);
        }
        return true;
    }

    public static void f(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static void g(long j7, int i10, byte[] bArr) {
        f(bArr, (int) j7, i10);
        int i11 = (int) (j7 >>> 32);
        bArr[i10 + 4] = (byte) i11;
        bArr[i10 + 5] = (byte) (i11 >>> 8);
        bArr[i10 + 6] = (byte) (i11 >>> 16);
    }

    public static void h(r0 r0Var, byte[] bArr) {
        int[] iArr = (int[]) r0Var.Q;
        ta.a.j(10, 0, bArr, iArr);
        ta.a.j(15, 16, bArr, iArr);
        bArr[31] = (byte) (((((int[]) r0Var.Q)[0] & 1) << 7) | bArr[31]);
    }

    public static r0 i(byte[] bArr) {
        d dVar = new d();
        byte[] bArr2 = new byte[64];
        dVar.update(bArr, 0, 32);
        dVar.d(0, bArr2);
        byte[] bArr3 = new byte[32];
        t(bArr2, bArr3);
        cc.a aVar = new cc.a(11);
        v(bArr3, aVar);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        ta.a.m((int[]) aVar.f1402c, iArr2);
        ta.a.p(iArr2, (int[]) aVar.f1400a, iArr);
        ta.a.p(iArr2, (int[]) aVar.f1401b, iArr2);
        ta.a.r(iArr);
        ta.a.r(iArr2);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        ta.a.v(iArr, iArr4);
        ta.a.v(iArr2, iArr5);
        ta.a.p(iArr4, iArr5, iArr3);
        ta.a.w(iArr4, iArr5, iArr4);
        ta.a.p(iArr3, f8971h, iArr3);
        iArr3[0] = iArr3[0] + 1;
        ta.a.a(iArr3, iArr4, iArr3);
        ta.a.r(iArr3);
        ta.a.r(iArr5);
        if ((ta.a.n(iArr3) & (~ta.a.n(iArr5))) != 0) {
            int[] iArr6 = new int[20];
            ta.a.e(0, 0, iArr, iArr6);
            ta.a.e(0, 10, iArr2, iArr6);
            return new r0(17, iArr6);
        }
        throw new IllegalStateException();
    }

    public static void j(int i10, byte[] bArr, int[] iArr) {
        int length = iArr.length * 2;
        int[] iArr2 = new int[length];
        int i11 = iArr[iArr.length - 1] >> 31;
        int length2 = iArr.length;
        int i12 = length;
        while (true) {
            length2--;
            if (length2 < 0) {
                break;
            }
            int i13 = iArr[length2];
            iArr2[i12 - 1] = (i11 << 16) | (i13 >>> 16);
            i12 -= 2;
            iArr2[i12] = i13;
            i11 = i13;
        }
        int i14 = 32 - i10;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < length) {
            int i18 = iArr2[i15];
            while (i16 < 16) {
                int i19 = i18 >>> i16;
                if ((i19 & 1) == i17) {
                    i16++;
                } else {
                    int i20 = (i19 | 1) << i14;
                    bArr[(i15 << 4) + i16] = (byte) (i20 >> i14);
                    i16 += i10;
                    i17 = i20 >>> 31;
                }
            }
            i15++;
            i16 -= 16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x043c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean k(byte[] r61, s.r0 r62, byte r63, byte[] r64, int r65) {
        /*
            Method dump skipped, instructions count: 3105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ua.b.k(byte[], s.r0, byte, byte[], int):boolean");
    }

    public static void l(a[] aVarArr) {
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int[] iArr2;
        int i13;
        int i14;
        int i15;
        int[] iArr3;
        int i16;
        int i17;
        int i18;
        int i19;
        int length = aVarArr.length;
        int[] iArr4 = new int[length * 10];
        int[] iArr5 = new int[10];
        ta.a.e(0, 0, aVarArr[0].f8963c, iArr5);
        ta.a.e(0, 0, iArr5, iArr4);
        int i20 = 0;
        while (true) {
            int i21 = i20 + 1;
            if (i21 >= length) {
                break;
            }
            ta.a.p(iArr5, aVarArr[i21].f8963c, iArr5);
            ta.a.e(0, i21 * 10, iArr5, iArr4);
            i20 = i21;
        }
        ta.a.a(iArr5, iArr5, iArr5);
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[8];
        ta.a.e(0, 0, iArr5, iArr6);
        ta.a.r(iArr6);
        ta.a.k(0, 0, iArr6, iArr7);
        ta.a.k(5, 4, iArr6, iArr7);
        int[] iArr8 = ta.a.f8614a;
        int length2 = iArr8.length;
        int i22 = length2 << 5;
        int i23 = length2 - 1;
        int numberOfLeadingZeros = i22 - Integer.numberOfLeadingZeros(iArr8[i23]);
        int i24 = (numberOfLeadingZeros + 29) / 30;
        while (true) {
            if (i23 >= 0) {
                int i25 = iArr7[i23];
                if (i25 != 0) {
                    i10 = ((i23 * 32) + 32) - Integer.numberOfLeadingZeros(i25);
                    break;
                }
                i23--;
            } else {
                i10 = 0;
                break;
            }
        }
        int i26 = numberOfLeadingZeros - i10;
        int[] iArr9 = new int[i24];
        int[] iArr10 = new int[i24];
        int[] iArr11 = new int[i24];
        int[] iArr12 = new int[i24];
        int[] iArr13 = new int[i24];
        iArr10[0] = 1;
        g.x(numberOfLeadingZeros, iArr7, iArr12);
        g.x(numberOfLeadingZeros, iArr8, iArr13);
        System.arraycopy(iArr13, 0, iArr11, 0, i24);
        int i27 = -i26;
        int L = g.L(iArr13[0]);
        int[] iArr14 = iArr10;
        long j7 = numberOfLeadingZeros * 188898;
        if (numberOfLeadingZeros < 46) {
            i11 = 308405;
        } else {
            i11 = 181188;
        }
        int i28 = (int) ((j7 + i11) >>> 16);
        int i29 = i24;
        int i30 = i27;
        while (true) {
            int i31 = iArr12[0];
            if (i31 == 0) {
                for (int i32 = 1; i32 < i29; i32++) {
                    i31 |= iArr12[i32];
                }
                if (i31 == 0) {
                    int i33 = iArr11[i29 - 1] >> 31;
                    int i34 = iArr9[i24 - 1] >> 31;
                    if (i34 < 0) {
                        i34 = g.f(i24, iArr9, iArr13);
                    }
                    if (i33 < 0) {
                        i34 = g.O(i24, iArr9);
                        g.O(i29, iArr11);
                    }
                    int i35 = iArr11[0] ^ 1;
                    if (i35 == 0) {
                        for (int i36 = 1; i36 < i29; i36++) {
                            i35 |= iArr11[i36];
                        }
                        if (i35 == 0) {
                            if (i34 < 0) {
                                g.f(i24, iArr9, iArr13);
                            }
                            g.v(numberOfLeadingZeros, iArr9, iArr7);
                        }
                    }
                }
            }
            if (i26 >= i28) {
                break;
            }
            i26 += 30;
            int i37 = iArr11[0];
            int i38 = iArr12[0];
            int i39 = i28;
            int i40 = i37;
            int i41 = 1;
            int i42 = 1;
            int i43 = 0;
            int i44 = 0;
            int i45 = 30;
            while (true) {
                int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i38 | ((-1) << i45));
                int i46 = i30;
                int i47 = i38 >> numberOfTrailingZeros;
                iArr = iArr4;
                i12 = i42 << numberOfTrailingZeros;
                iArr2 = iArr5;
                i13 = i44 << numberOfTrailingZeros;
                i14 = i20;
                i15 = i46 - numberOfTrailingZeros;
                iArr3 = iArr7;
                int i48 = i45 - numberOfTrailingZeros;
                if (i48 <= 0) {
                    break;
                }
                int[] iArr15 = iArr13;
                int[] iArr16 = iArr9;
                int[] iArr17 = iArr14;
                if (i15 <= 0) {
                    i15 = 2 - i15;
                    int i49 = -i40;
                    int i50 = -i12;
                    int i51 = -i13;
                    if (i15 > i48) {
                        i19 = i48;
                    } else {
                        i19 = i15;
                    }
                    i17 = (((i47 * i47) - 2) * i47 * i49) & ((-1) >>> (32 - i19)) & 63;
                    i13 = i41;
                    i18 = i51;
                    int i52 = i43;
                    i43 = i50;
                    i12 = i52;
                    i40 = i47;
                    i47 = i49;
                } else {
                    if (i15 > i48) {
                        i16 = i48;
                    } else {
                        i16 = i15;
                    }
                    i17 = (((((i40 + 1) & 4) << 1) + i40) * (-i47)) & ((-1) >>> (32 - i16)) & 15;
                    i18 = i41;
                }
                int i53 = i47 + (i40 * i17);
                i43 += i12 * i17;
                i41 = i18 + (i17 * i13);
                iArr9 = iArr16;
                iArr14 = iArr17;
                iArr13 = iArr15;
                i38 = i53;
                i42 = i12;
                i30 = i15;
                i45 = i48;
                i20 = i14;
                iArr7 = iArr3;
                iArr4 = iArr;
                i44 = i13;
                iArr5 = iArr2;
            }
            int[] iArr18 = iArr14;
            int[] iArr19 = {i12, i13, i43, i41};
            int[] iArr20 = iArr13;
            int[] iArr21 = iArr9;
            g.W(i24, iArr21, iArr18, iArr19, L, iArr20);
            g.X(i29, iArr11, iArr12, iArr19);
            int i54 = i29 - 1;
            int i55 = iArr11[i54];
            int i56 = iArr12[i54];
            int i57 = i29 - 2;
            if (((i57 >> 31) | ((i55 >> 31) ^ i55) | ((i56 >> 31) ^ i56)) == 0) {
                iArr11[i57] = (i55 << 30) | iArr11[i57];
                iArr12[i57] = (i56 << 30) | iArr12[i57];
                i29--;
            }
            i30 = i15;
            iArr9 = iArr21;
            iArr14 = iArr18;
            iArr13 = iArr20;
            i20 = i14;
            i28 = i39;
            iArr7 = iArr3;
            iArr4 = iArr;
            iArr5 = iArr2;
        }
        ta.a.h(0, 0, iArr7, iArr5);
        ta.a.h(4, 5, iArr7, iArr5);
        iArr5[9] = iArr5[9] & 16777215;
        int[] iArr22 = new int[10];
        while (i20 > 0) {
            int i58 = i20 - 1;
            ta.a.e(i58 * 10, 0, iArr4, iArr22);
            ta.a.p(iArr22, iArr5, iArr22);
            ta.a.p(iArr5, aVarArr[i20].f8963c, iArr5);
            ta.a.e(0, 0, iArr22, aVarArr[i20].f8963c);
            i20 = i58;
        }
        ta.a.e(0, 0, iArr5, aVarArr[0].f8963c);
    }

    public static void m(a aVar, a aVar2, a aVar3, r rVar) {
        int[] iArr = aVar3.f8961a;
        int[] iArr2 = aVar3.f8962b;
        int[] iArr3 = rVar.f6538a;
        int[] iArr4 = rVar.f6539b;
        ta.a.b(aVar.f8962b, aVar.f8961a, iArr2, iArr);
        ta.a.b(aVar2.f8962b, aVar2.f8961a, iArr4, iArr3);
        ta.a.p(iArr, iArr3, iArr);
        ta.a.p(iArr2, iArr4, iArr2);
        ta.a.p(aVar.f8964d, aVar2.f8964d, iArr3);
        ta.a.p(iArr3, f8972i, iArr3);
        int[] iArr5 = aVar.f8963c;
        ta.a.a(iArr5, iArr5, iArr4);
        ta.a.p(iArr4, aVar2.f8963c, iArr4);
        ta.a.b(iArr2, iArr, iArr2, iArr);
        ta.a.b(iArr4, iArr3, iArr4, iArr3);
        ta.a.p(iArr, iArr2, aVar3.f8964d);
        ta.a.p(iArr3, iArr4, aVar3.f8963c);
        ta.a.p(iArr, iArr3, iArr);
        ta.a.p(iArr2, iArr4, iArr2);
    }

    public static void n(boolean z3, u0 u0Var, cc.a aVar, r rVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = (int[]) aVar.f1400a;
        int[] iArr4 = (int[]) aVar.f1402c;
        int[] iArr5 = (int[]) aVar.f1401b;
        int[] iArr6 = rVar.f6538a;
        int[] iArr7 = (int[]) aVar.f1403d;
        int[] iArr8 = (int[]) aVar.e;
        if (z3) {
            iArr2 = iArr3;
            iArr = iArr5;
        } else {
            iArr = iArr3;
            iArr2 = iArr5;
        }
        ta.a.b(iArr5, iArr3, iArr5, iArr3);
        ta.a.p(iArr, (int[]) u0Var.R, iArr);
        ta.a.p(iArr2, (int[]) u0Var.Q, iArr2);
        ta.a.p(iArr7, iArr8, iArr6);
        ta.a.p(iArr6, (int[]) u0Var.S, iArr6);
        ta.a.b(iArr5, iArr3, iArr8, iArr7);
        ta.a.b(iArr4, iArr6, iArr2, iArr);
        ta.a.p(iArr3, iArr5, iArr4);
        ta.a.p(iArr3, iArr7, iArr3);
        ta.a.p(iArr5, iArr8, iArr5);
    }

    public static void o(boolean z3, a aVar, cc.a aVar2, r rVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = (int[]) aVar2.f1400a;
        int[] iArr4 = (int[]) aVar2.f1401b;
        int[] iArr5 = rVar.f6538a;
        int[] iArr6 = (int[]) aVar2.f1402c;
        int[] iArr7 = (int[]) aVar2.f1403d;
        int[] iArr8 = (int[]) aVar2.e;
        if (z3) {
            iArr2 = iArr3;
            iArr = iArr4;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        ta.a.b(iArr4, iArr3, iArr4, iArr3);
        ta.a.p(iArr, aVar.f8961a, iArr);
        ta.a.p(iArr2, aVar.f8962b, iArr2);
        ta.a.p(iArr7, iArr8, iArr5);
        ta.a.p(iArr5, aVar.f8963c, iArr5);
        ta.a.p(iArr6, aVar.f8964d, iArr6);
        ta.a.b(iArr4, iArr3, iArr8, iArr7);
        ta.a.b(iArr6, iArr5, iArr2, iArr);
        ta.a.p(iArr3, iArr4, iArr6);
        ta.a.p(iArr3, iArr7, iArr3);
        ta.a.p(iArr4, iArr8, iArr4);
    }

    public static void p(cc.a aVar, a aVar2) {
        ta.a.e(0, 0, (int[]) aVar.f1400a, aVar2.f8961a);
        ta.a.e(0, 0, (int[]) aVar.f1401b, aVar2.f8962b);
        ta.a.e(0, 0, (int[]) aVar.f1402c, aVar2.f8963c);
        ta.a.p((int[]) aVar.f1403d, (int[]) aVar.e, aVar2.f8964d);
    }

    public static void q(cc.a aVar) {
        int[] iArr = (int[]) aVar.f1400a;
        int[] iArr2 = (int[]) aVar.f1401b;
        int[] iArr3 = (int[]) aVar.f1402c;
        int[] iArr4 = (int[]) aVar.f1403d;
        int[] iArr5 = (int[]) aVar.e;
        ta.a.a(iArr, iArr2, iArr4);
        ta.a.v(iArr, iArr);
        ta.a.v(iArr2, iArr2);
        ta.a.v(iArr3, iArr3);
        ta.a.a(iArr3, iArr3, iArr3);
        ta.a.b(iArr, iArr2, iArr5, iArr2);
        ta.a.v(iArr4, iArr4);
        ta.a.w(iArr5, iArr4, iArr4);
        ta.a.a(iArr3, iArr2, iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = i12 + (i11 >> 26);
        int i20 = i14 + (i13 >> 26);
        int i21 = i17 + (i16 >> 26);
        int i22 = iArr[9] + (i18 >> 26);
        int i23 = (i13 & 67108863) + (i19 >> 25);
        int i24 = i15 + (i20 >> 25);
        int i25 = (i18 & 67108863) + (i21 >> 25);
        int i26 = ((i22 >> 25) * 38) + i10;
        int i27 = (i11 & 67108863) + (i26 >> 26);
        int i28 = (i16 & 67108863) + (i24 >> 26);
        iArr[0] = i26 & 67108863;
        iArr[1] = i27 & 67108863;
        iArr[2] = (i19 & 33554431) + (i27 >> 26);
        iArr[3] = i23 & 67108863;
        iArr[4] = (i20 & 33554431) + (i23 >> 26);
        iArr[5] = i24 & 67108863;
        iArr[6] = i28 & 67108863;
        iArr[7] = (i21 & 33554431) + (i28 >> 26);
        iArr[8] = i25 & 67108863;
        iArr[9] = (i22 & 33554431) + (i25 >> 26);
        ta.a.p(iArr, iArr2, iArr3);
        ta.a.p(iArr, iArr4, iArr);
        ta.a.p(iArr2, iArr5, iArr2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ua.a, java.lang.Object] */
    public static void r(r rVar, a[] aVarArr, r rVar2) {
        a aVar = new a();
        int[] iArr = rVar.f6538a;
        int i10 = 0;
        ta.a.e(0, 0, iArr, aVar.f8961a);
        int[] iArr2 = rVar.f6539b;
        ta.a.e(0, 0, iArr2, aVar.f8962b);
        ta.a.s(aVar.f8963c);
        ta.a.p(iArr, iArr2, aVar.f8964d);
        a aVar2 = new a();
        m(aVar, aVar, aVar2, rVar2);
        while (true) {
            ?? obj = new Object();
            int[] iArr3 = new int[10];
            obj.f8961a = iArr3;
            int[] iArr4 = new int[10];
            obj.f8962b = iArr4;
            int[] iArr5 = new int[10];
            obj.f8963c = iArr5;
            int[] iArr6 = new int[10];
            obj.f8964d = iArr6;
            aVarArr[i10] = obj;
            ta.a.b(aVar.f8962b, aVar.f8961a, iArr4, iArr3);
            ta.a.p(aVar.f8964d, f8972i, iArr5);
            int[] iArr7 = aVar.f8963c;
            ta.a.a(iArr7, iArr7, iArr6);
            i10++;
            if (i10 == 4) {
                return;
            } else {
                m(aVar, aVar2, aVar, rVar2);
            }
        }
    }

    public static void s() {
        synchronized (f8974k) {
            try {
                if (f8977n != null) {
                    return;
                }
                a[] aVarArr = new a[96];
                r rVar = new r(2);
                int[] iArr = new int[10];
                int[] iArr2 = new int[10];
                int[] iArr3 = f8968d;
                int i10 = 0;
                ta.a.e(0, 0, iArr3, iArr);
                int[] iArr4 = e;
                ta.a.e(0, 0, iArr4, iArr2);
                a aVar = new a();
                aVarArr[0] = aVar;
                ta.a.e(0, 0, iArr, aVar.f8961a);
                ta.a.e(0, 0, iArr2, aVar.f8962b);
                ta.a.s(aVar.f8963c);
                ta.a.p(iArr, iArr2, aVar.f8964d);
                a aVar2 = new a();
                a aVar3 = aVarArr[0];
                m(aVar3, aVar3, aVar2, rVar);
                for (int i11 = 1; i11 < 16; i11++) {
                    int i12 = 0 + i11;
                    a aVar4 = aVarArr[i12 - 1];
                    a aVar5 = new a();
                    aVarArr[i12] = aVar5;
                    m(aVar4, aVar2, aVar5, rVar);
                }
                int[] iArr5 = new int[10];
                int[] iArr6 = new int[10];
                ta.a.e(0, 0, f8969f, iArr5);
                ta.a.e(0, 0, f8970g, iArr6);
                a aVar6 = new a();
                aVarArr[16] = aVar6;
                ta.a.e(0, 0, iArr5, aVar6.f8961a);
                ta.a.e(0, 0, iArr6, aVar6.f8962b);
                ta.a.s(aVar6.f8963c);
                ta.a.p(iArr5, iArr6, aVar6.f8964d);
                a aVar7 = new a();
                a aVar8 = aVarArr[16];
                m(aVar8, aVar8, aVar7, rVar);
                for (int i13 = 1; i13 < 16; i13++) {
                    int i14 = 16 + i13;
                    a aVar9 = aVarArr[i14 - 1];
                    a aVar10 = new a();
                    aVarArr[i14] = aVar10;
                    m(aVar9, aVar7, aVar10, rVar);
                }
                cc.a aVar11 = new cc.a(11);
                ta.a.e(0, 0, iArr3, (int[]) aVar11.f1400a);
                ta.a.e(0, 0, iArr4, (int[]) aVar11.f1401b);
                ta.a.s((int[]) aVar11.f1402c);
                ta.a.e(0, 0, (int[]) aVar11.f1400a, (int[]) aVar11.f1403d);
                ta.a.e(0, 0, (int[]) aVar11.f1401b, (int[]) aVar11.e);
                int i15 = 4;
                a[] aVarArr2 = new a[4];
                for (int i16 = 0; i16 < 4; i16++) {
                    aVarArr2[i16] = new a();
                }
                a aVar12 = new a();
                int i17 = 0;
                int i18 = 32;
                while (i17 < 8) {
                    int i19 = i18 + 1;
                    a aVar13 = new a();
                    aVarArr[i18] = aVar13;
                    int i20 = i10;
                    while (i20 < i15) {
                        if (i20 == 0) {
                            p(aVar11, aVar13);
                        } else {
                            p(aVar11, aVar12);
                            m(aVar13, aVar12, aVar13, rVar);
                        }
                        q(aVar11);
                        p(aVar11, aVarArr2[i20]);
                        if (i17 + i20 != 10) {
                            for (int i21 = 1; i21 < 8; i21++) {
                                q(aVar11);
                            }
                        }
                        i20++;
                        i15 = 4;
                    }
                    int[] iArr7 = aVar13.f8961a;
                    ta.a.q(iArr7, iArr7);
                    int[] iArr8 = aVar13.f8964d;
                    ta.a.q(iArr8, iArr8);
                    int i22 = i10;
                    i18 = i19;
                    while (i22 < 3) {
                        int i23 = 1 << i22;
                        int i24 = i10;
                        while (i24 < i23) {
                            a aVar14 = new a();
                            aVarArr[i18] = aVar14;
                            m(aVarArr[i18 - i23], aVarArr2[i22], aVar14, rVar);
                            i24++;
                            i18++;
                        }
                        i22++;
                        i10 = 0;
                    }
                    i17++;
                    i15 = 4;
                    i10 = 0;
                }
                l(aVarArr);
                f8975l = new u0[16];
                for (int i25 = 0; i25 < 16; i25++) {
                    a aVar15 = aVarArr[i25];
                    u0[] u0VarArr = f8975l;
                    u0 u0Var = new u0(29, (byte) 0);
                    u0VarArr[i25] = u0Var;
                    int[] iArr9 = aVar15.f8961a;
                    ta.a.p(iArr9, aVar15.f8963c, iArr9);
                    int[] iArr10 = aVar15.f8962b;
                    ta.a.p(iArr10, aVar15.f8963c, iArr10);
                    ta.a.b(aVar15.f8962b, aVar15.f8961a, (int[]) u0Var.Q, (int[]) u0Var.R);
                    ta.a.p(aVar15.f8961a, aVar15.f8962b, (int[]) u0Var.S);
                    int[] iArr11 = (int[]) u0Var.S;
                    ta.a.p(iArr11, f8973j, iArr11);
                    ta.a.r((int[]) u0Var.R);
                    ta.a.r((int[]) u0Var.Q);
                    ta.a.r((int[]) u0Var.S);
                }
                f8976m = new u0[16];
                for (int i26 = 0; i26 < 16; i26++) {
                    a aVar16 = aVarArr[16 + i26];
                    u0[] u0VarArr2 = f8976m;
                    u0 u0Var2 = new u0(29, (byte) 0);
                    u0VarArr2[i26] = u0Var2;
                    int[] iArr12 = aVar16.f8961a;
                    ta.a.p(iArr12, aVar16.f8963c, iArr12);
                    int[] iArr13 = aVar16.f8962b;
                    ta.a.p(iArr13, aVar16.f8963c, iArr13);
                    ta.a.b(aVar16.f8962b, aVar16.f8961a, (int[]) u0Var2.Q, (int[]) u0Var2.R);
                    ta.a.p(aVar16.f8961a, aVar16.f8962b, (int[]) u0Var2.S);
                    int[] iArr14 = (int[]) u0Var2.S;
                    ta.a.p(iArr14, f8973j, iArr14);
                    ta.a.r((int[]) u0Var2.R);
                    ta.a.r((int[]) u0Var2.Q);
                    ta.a.r((int[]) u0Var2.S);
                }
                f8977n = new int[1920];
                int[] iArr15 = new int[10];
                int[] iArr16 = new int[10];
                int[] iArr17 = new int[10];
                int i27 = 0;
                for (int i28 = 32; i28 < 96; i28++) {
                    a aVar17 = aVarArr[i28];
                    int[] iArr18 = aVar17.f8961a;
                    ta.a.p(iArr18, aVar17.f8963c, iArr18);
                    int[] iArr19 = aVar17.f8962b;
                    ta.a.p(iArr19, aVar17.f8963c, iArr19);
                    ta.a.b(aVar17.f8962b, aVar17.f8961a, iArr16, iArr15);
                    ta.a.p(aVar17.f8961a, aVar17.f8962b, iArr17);
                    ta.a.p(iArr17, f8973j, iArr17);
                    ta.a.r(iArr15);
                    ta.a.r(iArr16);
                    ta.a.r(iArr17);
                    ta.a.e(0, i27, iArr15, f8977n);
                    ta.a.e(0, i27 + 10, iArr16, f8977n);
                    ta.a.e(0, i27 + 20, iArr17, f8977n);
                    i27 += 30;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void t(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b10 = (byte) (bArr2[31] & Byte.MAX_VALUE);
        bArr2[31] = b10;
        bArr2[31] = (byte) (b10 | 64);
    }

    public static byte[] u(byte[] bArr) {
        long c10 = c(49, bArr);
        long j7 = c10 & 4294967295L;
        long c11 = c(56, bArr);
        long j9 = bArr[63] & 255;
        long b10 = ((b(60, bArr) << 4) & 4294967295L) + ((c11 & 4294967295L) >> 28);
        long j10 = c11 & 268435455;
        long c12 = ((c(42, bArr) & 4294967295L) - (j9 * (-6428113))) - (b10 * 5343);
        long c13 = ((c(28, bArr) & 4294967295L) - (b10 * (-50998291))) - (j10 * 19280294);
        long b11 = ((((b(32, bArr) << 4) & 4294967295L) - (j9 * (-50998291))) - (b10 * 19280294)) - (j10 * 127719000);
        long c14 = (((c(35, bArr) & 4294967295L) - (j9 * 19280294)) - (b10 * 127719000)) - (j10 * (-6428113));
        long b12 = ((((b(39, bArr) << 4) & 4294967295L) - (j9 * 127719000)) - (b10 * (-6428113))) - (j10 * 5343);
        long b13 = ((b(53, bArr) << 4) & 4294967295L) + (j7 >> 28);
        long j11 = c10 & 268435455;
        long j12 = c14 - (b13 * 5343);
        long j13 = (b11 - (b13 * (-6428113))) - (j11 * 5343);
        long b14 = (((b(46, bArr) << 4) & 4294967295L) - (j9 * 5343)) + (c12 >> 28);
        long c15 = (((c(21, bArr) & 4294967295L) - (b13 * (-50998291))) - (j11 * 19280294)) - (b14 * 127719000);
        long b15 = (((((b(25, bArr) << 4) & 4294967295L) - (j10 * (-50998291))) - (b13 * 19280294)) - (j11 * 127719000)) - (b14 * (-6428113));
        long j14 = ((c13 - (b13 * 127719000)) - (j11 * (-6428113))) - (b14 * 5343);
        long j15 = (c12 & 268435455) + (b12 >> 28);
        long c16 = ((c(14, bArr) & 4294967295L) - (b14 * (-50998291))) - (j15 * 19280294);
        long b16 = ((((b(18, bArr) << 4) & 4294967295L) - (j11 * (-50998291))) - (b14 * 19280294)) - (j15 * 127719000);
        long j16 = b15 - (j15 * 5343);
        long j17 = (b12 & 268435455) + (j12 >> 28);
        long b17 = (((b(11, bArr) << 4) & 4294967295L) - (j15 * (-50998291))) - (j17 * 19280294);
        long j18 = (c15 - (j15 * (-6428113))) - (j17 * 5343);
        long j19 = (j12 & 268435455) + (j13 >> 28);
        long b18 = ((b(4, bArr) << 4) & 4294967295L) - (j19 * (-50998291));
        long c17 = ((c(7, bArr) & 4294967295L) - (j17 * (-50998291))) - (j19 * 19280294);
        long j20 = b17 - (j19 * 127719000);
        long j21 = (c16 - (j17 * 127719000)) - (j19 * (-6428113));
        long j22 = (b16 - (j17 * (-6428113))) - (j19 * 5343);
        long j23 = j14 + (j16 >> 28);
        long j24 = j16 & 268435455;
        long j25 = (j13 & 268435455) + (j23 >> 28);
        long j26 = j23 & 268435455;
        long j27 = j26 >>> 27;
        long j28 = j25 + j27;
        long c18 = (c(0, bArr) & 4294967295L) - (j28 * (-50998291));
        long j29 = c17 - (j28 * 127719000);
        long j30 = j20 - (j28 * (-6428113));
        long j31 = j21 - (j28 * 5343);
        long j32 = (b18 - (j28 * 19280294)) + (c18 >> 28);
        long j33 = c18 & 268435455;
        long j34 = j29 + (j32 >> 28);
        long j35 = j30 + (j34 >> 28);
        long j36 = j31 + (j35 >> 28);
        long j37 = j22 + (j36 >> 28);
        long j38 = j18 + (j37 >> 28);
        long j39 = j24 + (j38 >> 28);
        long j40 = j26 + (j39 >> 28);
        long j41 = (j40 >> 28) - j27;
        long j42 = j33 + (j41 & (-50998291));
        long j43 = (j32 & 268435455) + (j41 & 19280294) + (j42 >> 28);
        long j44 = (j34 & 268435455) + (j41 & 127719000) + (j43 >> 28);
        long j45 = (j35 & 268435455) + (j41 & (-6428113)) + (j44 >> 28);
        long j46 = (j36 & 268435455) + (j41 & 5343) + (j45 >> 28);
        long j47 = (j37 & 268435455) + (j46 >> 28);
        long j48 = (j38 & 268435455) + (j47 >> 28);
        long j49 = (j39 & 268435455) + (j48 >> 28);
        long j50 = (j40 & 268435455) + (j49 >> 28);
        long j51 = j49 & 268435455;
        byte[] bArr2 = new byte[32];
        g((j42 & 268435455) | ((j43 & 268435455) << 28), 0, bArr2);
        g((j44 & 268435455) | ((j45 & 268435455) << 28), 7, bArr2);
        g(((j47 & 268435455) << 28) | (j46 & 268435455), 14, bArr2);
        g((j51 << 28) | (j48 & 268435455), 21, bArr2);
        f(bArr2, (int) j50, 28);
        return bArr2;
    }

    public static void v(byte[] bArr, cc.a aVar) {
        char c10;
        int[] iArr = (int[]) aVar.e;
        int[] iArr2 = (int[]) aVar.f1403d;
        int[] iArr3 = (int[]) aVar.f1402c;
        int[] iArr4 = (int[]) aVar.f1401b;
        int[] iArr5 = (int[]) aVar.f1400a;
        s();
        int i10 = 8;
        int[] iArr6 = new int[8];
        a(bArr, iArr6);
        int i11 = 0;
        int i12 = 1;
        long j7 = 4294967295L;
        long j9 = (-((~iArr6[0]) & 1)) & 4294967295L;
        long j10 = 0;
        int i13 = 0;
        while (i13 < 8) {
            int i14 = i12;
            long j11 = j9;
            long j12 = (iArr6[i13] & j7) + (f8978o[i13] & j11) + j10;
            iArr6[i13] = (int) j12;
            j10 = j12 >>> 32;
            i13++;
            i11 = i11;
            i12 = i14;
            j9 = j11;
            j7 = 4294967295L;
        }
        int i15 = i11;
        int i16 = 8;
        int i17 = i12;
        while (true) {
            i16--;
            if (i16 < 0) {
                break;
            }
            int i18 = iArr6[i16];
            iArr6[i16] = (i17 << 31) | (i18 >>> 1);
            i17 = i18;
        }
        int i19 = i15;
        while (true) {
            c10 = 7;
            if (i19 >= 8) {
                break;
            }
            iArr6[i19] = f.f(f.f(f.f(f.f(iArr6[i19], 11141290, 7), 52428, 14), 15728880, 4), 65280, 8);
            i19++;
        }
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int[] iArr9 = new int[10];
        int[] iArr10 = new int[10];
        for (int i20 = i15; i20 < 10; i20++) {
            iArr5[i20] = i15;
        }
        ta.a.s(iArr4);
        ta.a.s(iArr3);
        for (int i21 = i15; i21 < 10; i21++) {
            iArr2[i21] = i15;
        }
        ta.a.s(iArr);
        int i22 = 28;
        int i23 = i15;
        while (true) {
            int i24 = i15;
            while (i24 < i10) {
                int i25 = iArr6[i24] >>> i22;
                char c11 = c10;
                int i26 = (i25 >>> 3) & 1;
                int i27 = (i25 ^ (-i26)) & 7;
                int i28 = i24 * 240;
                int[] iArr11 = iArr6;
                for (int i29 = i15; i29 < 8; i29++) {
                    int i30 = ((i29 ^ i27) - 1) >> 31;
                    ta.a.c(i30, i28, f8977n, iArr7);
                    int i31 = i28;
                    ta.a.c(i30, i28 + 10, f8977n, iArr8);
                    ta.a.c(i30, i31 + 20, f8977n, iArr9);
                    i28 = i31 + 30;
                }
                int i32 = i23 ^ i26;
                ta.a.d(i32, iArr5);
                ta.a.d(i32, iArr2);
                ta.a.b(iArr4, iArr5, iArr4, iArr5);
                ta.a.p(iArr5, iArr7, iArr5);
                ta.a.p(iArr4, iArr8, iArr4);
                ta.a.p(iArr2, iArr, iArr10);
                ta.a.p(iArr10, iArr9, iArr10);
                ta.a.b(iArr4, iArr5, iArr, iArr2);
                ta.a.b(iArr3, iArr10, iArr4, iArr5);
                ta.a.p(iArr5, iArr4, iArr3);
                ta.a.p(iArr5, iArr2, iArr5);
                ta.a.p(iArr4, iArr, iArr4);
                i24++;
                i23 = i26;
                iArr6 = iArr11;
                c10 = c11;
                i10 = 8;
            }
            int[] iArr12 = iArr6;
            char c12 = c10;
            i22 -= 4;
            if (i22 < 0) {
                ta.a.d(i23, iArr5);
                ta.a.d(i23, iArr2);
                return;
            } else {
                q(aVar);
                iArr6 = iArr12;
                c10 = c12;
                i10 = 8;
            }
        }
    }
}
