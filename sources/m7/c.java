package m7;

import a7.n;
import a7.o;
import a7.p;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f6628d = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6629a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f6630b = new StringBuilder(20);

    /* renamed from: c, reason: collision with root package name */
    public final int[] f6631c = new int[9];

    public c(boolean z3) {
        this.f6629a = z3;
    }

    public static int g(int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            int i11 = Integer.MAX_VALUE;
            for (int i12 : iArr) {
                if (i12 < i11 && i12 > i10) {
                    i11 = i12;
                }
            }
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = iArr[i16];
                if (i17 > i11) {
                    i14 |= 1 << ((length - 1) - i16);
                    i13++;
                    i15 += i17;
                }
            }
            if (i13 == 3) {
                for (int i18 = 0; i18 < length && i13 > 0; i18++) {
                    int i19 = iArr[i18];
                    if (i19 > i11) {
                        i13--;
                        if (i19 * 2 >= i15) {
                            return -1;
                        }
                    }
                }
                return i14;
            }
            if (i13 <= 3) {
                return -1;
            }
            i10 = i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v8 */
    @Override // m7.h
    public final n b(int i10, e7.a aVar, Map map) {
        int i11;
        ?? r21;
        char c10;
        int[] iArr = this.f6631c;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f6630b;
        sb2.setLength(0);
        int i12 = aVar.Q;
        int e = aVar.e(0);
        int length = iArr.length;
        boolean z3 = false;
        int i13 = 0;
        int i14 = e;
        while (e < i12) {
            boolean z10 = true;
            if (aVar.d(e) != z3) {
                iArr[i13] = iArr[i13] + 1;
            } else {
                if (i13 == length - 1) {
                    int i15 = 148;
                    if (g(iArr) == 148 && aVar.h(Math.max(0, i14 - ((e - i14) / 2)), i14)) {
                        int e10 = aVar.e(new int[]{i14, e}[1]);
                        int i16 = aVar.Q;
                        while (true) {
                            h.e(e10, aVar, iArr);
                            int g5 = g(iArr);
                            if (g5 >= 0) {
                                int i17 = 0;
                                while (true) {
                                    if (i17 < 43) {
                                        boolean z11 = z10;
                                        if (f6628d[i17] == g5) {
                                            c10 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i17);
                                            r21 = z11;
                                            break;
                                        }
                                        i17++;
                                        z10 = z11 ? 1 : 0;
                                    } else {
                                        r21 = z10;
                                        if (g5 == i15) {
                                            c10 = '*';
                                        } else {
                                            throw a7.j.a();
                                        }
                                    }
                                }
                                sb2.append(c10);
                                int i18 = e10;
                                for (int i19 : iArr) {
                                    i18 += i19;
                                }
                                int e11 = aVar.e(i18);
                                if (c10 == '*') {
                                    sb2.setLength(sb2.length() - 1);
                                    int i20 = 0;
                                    for (int i21 : iArr) {
                                        i20 += i21;
                                    }
                                    int i22 = (e11 - e10) - i20;
                                    if (e11 != i16 && i22 * 2 < i20) {
                                        throw a7.j.a();
                                    }
                                    if (this.f6629a) {
                                        int length2 = sb2.length() - 1;
                                        int i23 = 0;
                                        for (int i24 = 0; i24 < length2; i24++) {
                                            i23 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(sb2.charAt(i24));
                                        }
                                        if (sb2.charAt(length2) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i23 % 43)) {
                                            sb2.setLength(length2);
                                        } else {
                                            throw a7.c.a();
                                        }
                                    }
                                    if (sb2.length() != 0) {
                                        float f10 = i10;
                                        n nVar = new n(sb2.toString(), null, new p[]{new p((r5[r21] + r5[0]) / 2.0f, f10), new p((i20 / 2.0f) + e10, f10)}, a7.a.R);
                                        nVar.b(o.f154b0, "]A0");
                                        return nVar;
                                    }
                                    throw a7.j.a();
                                }
                                z10 = r21;
                                e10 = e11;
                                i15 = 148;
                            } else {
                                throw a7.j.a();
                            }
                        }
                    } else {
                        i11 = 1;
                        i14 += iArr[0] + iArr[1];
                        int i25 = i13 - 1;
                        System.arraycopy(iArr, 2, iArr, 0, i25);
                        iArr[i25] = 0;
                        iArr[i13] = 0;
                        i13--;
                    }
                } else {
                    i11 = 1;
                    i13++;
                }
                iArr[i13] = i11;
                z3 = !z3;
            }
            e++;
        }
        throw a7.j.a();
    }
}
