package m7;

import a7.n;
import a7.o;
import a7.p;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f6622d = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: f, reason: collision with root package name */
    public static final char[] f6623f = {'A', 'B', 'C', 'D'};

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f6624a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public int[] f6625b = new int[80];

    /* renamed from: c, reason: collision with root package name */
    public int f6626c = 0;

    public static boolean g(char[] cArr, char c10) {
        if (cArr != null) {
            for (char c11 : cArr) {
                if (c11 == c10) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // m7.h
    public final n b(int i10, e7.a aVar, Map map) {
        int i11;
        int[] iArr;
        int i12;
        Arrays.fill(this.f6625b, 0);
        this.f6626c = 0;
        int f10 = aVar.f(0);
        int i13 = aVar.Q;
        if (f10 < i13) {
            int i14 = 1;
            int i15 = 0;
            boolean z3 = true;
            while (f10 < i13) {
                if (aVar.d(f10) != z3) {
                    i15++;
                } else {
                    int[] iArr2 = this.f6625b;
                    int i16 = this.f6626c;
                    iArr2[i16] = i15;
                    int i17 = i16 + 1;
                    this.f6626c = i17;
                    if (i17 >= iArr2.length) {
                        int[] iArr3 = new int[i17 * 2];
                        System.arraycopy(iArr2, 0, iArr3, 0, i17);
                        this.f6625b = iArr3;
                    }
                    z3 = !z3;
                    i15 = 1;
                }
                f10++;
            }
            int[] iArr4 = this.f6625b;
            int i18 = this.f6626c;
            iArr4[i18] = i15;
            int i19 = i18 + 1;
            this.f6626c = i19;
            if (i19 >= iArr4.length) {
                int[] iArr5 = new int[i19 * 2];
                System.arraycopy(iArr4, 0, iArr5, 0, i19);
                this.f6625b = iArr5;
            }
            int i20 = 1;
            while (i20 < this.f6626c) {
                int h6 = h(i20);
                if (h6 != -1) {
                    char[] cArr = f6622d;
                    char c10 = cArr[h6];
                    char[] cArr2 = f6623f;
                    if (g(cArr2, c10)) {
                        int i21 = 0;
                        for (int i22 = i20; i22 < i20 + 7; i22++) {
                            i21 += this.f6625b[i22];
                        }
                        if (i20 == i14 || this.f6625b[i20 - 1] >= i21 / 2) {
                            StringBuilder sb2 = this.f6624a;
                            sb2.setLength(0);
                            int i23 = i20;
                            while (true) {
                                int h10 = h(i23);
                                if (h10 != -1) {
                                    sb2.append((char) h10);
                                    i11 = i23 + 8;
                                    if ((sb2.length() <= i14 || !g(cArr2, cArr[h10])) && i11 < this.f6626c) {
                                        i23 = i11;
                                        i14 = i14;
                                    }
                                } else {
                                    throw a7.j.a();
                                }
                            }
                            int i24 = i23 + 7;
                            int i25 = this.f6625b[i24];
                            int i26 = 0;
                            for (int i27 = -8; i27 < -1; i27++) {
                                i26 += this.f6625b[i11 + i27];
                            }
                            int i28 = 2;
                            if (i11 < this.f6626c && i25 < i26 / 2) {
                                throw a7.j.a();
                            }
                            int[] iArr6 = new int[4];
                            iArr6[0] = 0;
                            iArr6[i14] = 0;
                            iArr6[2] = 0;
                            iArr6[3] = 0;
                            int[] iArr7 = new int[4];
                            iArr7[0] = 0;
                            iArr7[i14] = 0;
                            iArr7[2] = 0;
                            iArr7[3] = 0;
                            int length = sb2.length() - i14;
                            int i29 = i20;
                            int i30 = 0;
                            while (true) {
                                int i31 = 6;
                                iArr = e;
                                if (i30 > length) {
                                    break;
                                }
                                int i32 = iArr[sb2.charAt(i30)];
                                while (i31 >= 0) {
                                    int i33 = ((i32 & 1) * 2) + (i31 & 1);
                                    iArr6[i33] = iArr6[i33] + this.f6625b[i29 + i31];
                                    iArr7[i33] = iArr7[i33] + 1;
                                    i32 >>= 1;
                                    i31--;
                                    i14 = i14;
                                }
                                i29 += 8;
                                i30++;
                            }
                            float[] fArr = new float[4];
                            float[] fArr2 = new float[4];
                            int i34 = 0;
                            while (i34 < i28) {
                                fArr2[i34] = 0.0f;
                                int i35 = i34 + 2;
                                int i36 = i28;
                                float f11 = iArr6[i35];
                                float f12 = iArr7[i35];
                                float f13 = ((f11 / f12) + (iArr6[i34] / iArr7[i34])) / 2.0f;
                                fArr2[i35] = f13;
                                fArr[i34] = f13;
                                fArr[i35] = ((f11 * 2.0f) + 1.5f) / f12;
                                i34++;
                                i28 = i36;
                            }
                            int i37 = i20;
                            for (int i38 = 0; i38 <= length; i38++) {
                                int i39 = iArr[sb2.charAt(i38)];
                                for (int i40 = 6; i40 >= 0; i40--) {
                                    int i41 = ((i39 & 1) * 2) + (i40 & 1);
                                    float f14 = this.f6625b[i37 + i40];
                                    if (f14 >= fArr2[i41] && f14 <= fArr[i41]) {
                                        i39 >>= 1;
                                    } else {
                                        throw a7.j.a();
                                    }
                                }
                                i37 += 8;
                            }
                            for (int i42 = 0; i42 < sb2.length(); i42++) {
                                sb2.setCharAt(i42, cArr[sb2.charAt(i42)]);
                            }
                            if (g(cArr2, sb2.charAt(0))) {
                                if (g(cArr2, sb2.charAt(sb2.length() - 1))) {
                                    if (sb2.length() > 3) {
                                        if (map != null && map.containsKey(a7.d.W)) {
                                            i12 = 0;
                                        } else {
                                            sb2.deleteCharAt(sb2.length() - 1);
                                            i12 = 0;
                                            sb2.deleteCharAt(0);
                                        }
                                        int i43 = i12;
                                        while (i12 < i20) {
                                            i43 += this.f6625b[i12];
                                            i12++;
                                        }
                                        float f15 = i43;
                                        while (i20 < i24) {
                                            i43 += this.f6625b[i20];
                                            i20++;
                                        }
                                        float f16 = i10;
                                        n nVar = new n(sb2.toString(), null, new p[]{new p(f15, f16), new p(i43, f16)}, a7.a.Q);
                                        nVar.b(o.f154b0, "]F0");
                                        return nVar;
                                    }
                                    throw a7.j.a();
                                }
                                throw a7.j.a();
                            }
                            throw a7.j.a();
                        }
                    }
                }
                i20 += 2;
                i14 = i14;
            }
            throw a7.j.a();
        }
        throw a7.j.a();
    }

    public final int h(int i10) {
        int i11;
        int i12 = i10 + 7;
        if (i12 >= this.f6626c) {
            return -1;
        }
        int[] iArr = this.f6625b;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        int i15 = Integer.MAX_VALUE;
        int i16 = 0;
        for (int i17 = i10; i17 < i12; i17 += 2) {
            int i18 = iArr[i17];
            if (i18 < i15) {
                i15 = i18;
            }
            if (i18 > i16) {
                i16 = i18;
            }
        }
        int i19 = (i15 + i16) / 2;
        int i20 = 0;
        for (int i21 = i10 + 1; i21 < i12; i21 += 2) {
            int i22 = iArr[i21];
            if (i22 < i13) {
                i13 = i22;
            }
            if (i22 > i20) {
                i20 = i22;
            }
        }
        int i23 = (i13 + i20) / 2;
        int i24 = 128;
        int i25 = 0;
        for (int i26 = 0; i26 < 7; i26++) {
            if ((i26 & 1) == 0) {
                i11 = i19;
            } else {
                i11 = i23;
            }
            i24 >>= 1;
            if (iArr[i10 + i26] > i11) {
                i25 |= i24;
            }
        }
        while (true) {
            int[] iArr2 = e;
            if (i14 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i14] == i25) {
                return i14;
            }
            i14++;
        }
    }
}
