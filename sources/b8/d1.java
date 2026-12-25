package b8;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile r8.e f890a = new b0(2);

    public static final int a(int i10, byte[] bArr) {
        return (bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8);
    }

    public static final String b(String str, String... strArr) {
        return (String) f890a.e(str, d8.l.M(strArr));
    }

    public static final byte[] c(long j7) {
        if (j7 <= 2147483639) {
            try {
                return new byte[(int) j7];
            } catch (OutOfMemoryError e) {
                throw new a1("not enough memory", e);
            }
        }
        throw new a1("too large for memory", (Throwable) null);
    }

    public static final int e(byte[] bArr, byte[] bArr2) {
        int length;
        int length2;
        s8.j.f("a", bArr);
        int min = Math.min(bArr.length, bArr2.length);
        int i10 = 0;
        while (true) {
            if (i10 < min) {
                byte b10 = bArr[i10];
                byte b11 = bArr2[i10];
                if (b10 != b11) {
                    length = b10 & 255;
                    length2 = b11 & 255;
                    break;
                }
                i10++;
            } else {
                length = bArr.length;
                length2 = bArr2.length;
                break;
            }
        }
        return length - length2;
    }

    public static final String f(String str) {
        s8.j.f("<this>", str);
        if (i(str)) {
            return str;
        }
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        s8.j.e("normalize(...)", normalize);
        return normalize;
    }

    public static final String g(byte[] bArr, int i10, int i11) {
        s8.j.f("bytes", bArr);
        int i12 = i10;
        while (i12 < i11) {
            int p5 = p(bArr, i12, i11);
            if (p5 <= 0) {
                break;
            }
            i12 += p5;
        }
        if (i12 == i11) {
            return new String(bArr, i10, i11 - i10, a9.b.f263a);
        }
        StringBuilder sb2 = new StringBuilder(i11 - i10);
        sb2.append(new String(bArr, i10, i12 - i10, a9.b.f263a));
        while (i12 < i11) {
            int p8 = p(bArr, i12, i11);
            if (p8 > 0) {
                int i13 = bArr[i12];
                int i14 = 127;
                if (p8 != 1) {
                    i14 = 127 >> p8;
                }
                int i15 = i13 & i14;
                for (int i16 = 1; i16 < p8; i16++) {
                    i15 = (i15 << 6) | (bArr[i12 + i16] & 63);
                }
                sb2.appendCodePoint(i15);
                i12 += p8;
            } else {
                sb2.append((char) 65533);
                i12 -= p8;
            }
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public static final boolean i(String str) {
        s8.j.f("<this>", str);
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) >= 128) {
                return false;
            }
        }
        return true;
    }

    public static final boolean j(int i10) {
        if ((9 > i10 || i10 >= 14) && i10 != 32 && i10 != 133 && i10 != 160 && i10 != 5760) {
            if ((8192 > i10 || i10 >= 8203) && i10 != 8232 && i10 != 8233 && i10 != 8239 && i10 != 8287 && i10 != 12288) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final long l(byte[] bArr, int i10, int i11, int i12) {
        s8.j.f("<this>", bArr);
        if (i10 < 0 || i10 > i12 - i11) {
            return -1L;
        }
        long j7 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            j7 |= (bArr[i10 + i13] & 255) << (i13 * 8);
        }
        if (j7 < 0) {
            return -1L;
        }
        return j7;
    }

    public static final String m(String str) {
        s8.j.f("<this>", str);
        if (i(str)) {
            Locale locale = Locale.ROOT;
            s8.j.e("ROOT", locale);
            String lowerCase = str.toLowerCase(locale);
            s8.j.e("toLowerCase(...)", lowerCase);
            return lowerCase;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        int i10 = 0;
        while (i10 < str.length()) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt == 304) {
                sb2.append("i̇");
            } else {
                sb2.appendCodePoint(Character.toLowerCase(codePointAt));
            }
            i10 += Character.charCount(codePointAt);
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public static long n(int i10, byte[] bArr) {
        if (i10 < bArr.length) {
            int i11 = bArr[i10] & 255;
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 ^ 255);
            int i12 = numberOfLeadingZeros - 24;
            if (i12 <= 6 && bArr.length - i10 == numberOfLeadingZeros - 22) {
                long j7 = i11 & (127 >> i12);
                for (int i13 = i10 + 1; i13 < bArr.length; i13++) {
                    j7 = (j7 << 8) | (bArr[i13] & 255);
                }
                return j7;
            }
            return -1L;
        }
        return -1L;
    }

    public static final byte[] o(int i10, byte[] bArr) {
        s8.j.f("<this>", bArr);
        byte[] c10 = c(i10);
        System.arraycopy(bArr, 0, c10, 0, Math.min(bArr.length, i10));
        return c10;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int p(byte[] r11, int r12, int r13) {
        /*
            r0 = r11[r12]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
            r2 = 128(0x80, float:1.8E-43)
            if (r0 >= r2) goto La
            return r1
        La:
            r3 = 194(0xc2, float:2.72E-43)
            r4 = 240(0xf0, float:3.36E-43)
            r5 = 224(0xe0, float:3.14E-43)
            if (r3 > r0) goto L16
            if (r0 >= r5) goto L16
            r3 = 2
            goto L23
        L16:
            if (r5 > r0) goto L1c
            if (r0 >= r4) goto L1c
            r3 = 3
            goto L23
        L1c:
            if (r4 > r0) goto L5b
            r3 = 245(0xf5, float:3.43E-43)
            if (r0 >= r3) goto L5b
            r3 = 4
        L23:
            r6 = r1
        L24:
            if (r6 >= r3) goto L5a
            int r7 = r12 + r6
            if (r7 < r13) goto L2c
            int r11 = -r6
            return r11
        L2c:
            r7 = r11[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            if (r6 <= r1) goto L34
        L32:
            r8 = r2
            goto L3e
        L34:
            if (r0 == r5) goto L3c
            if (r0 == r4) goto L39
            goto L32
        L39:
            r8 = 144(0x90, float:2.02E-43)
            goto L3e
        L3c:
            r8 = 160(0xa0, float:2.24E-43)
        L3e:
            r9 = 191(0xbf, float:2.68E-43)
            if (r6 <= r1) goto L43
            goto L51
        L43:
            r10 = 237(0xed, float:3.32E-43)
            if (r0 == r10) goto L4f
            r10 = 244(0xf4, float:3.42E-43)
            if (r0 == r10) goto L4c
            goto L51
        L4c:
            r9 = 143(0x8f, float:2.0E-43)
            goto L51
        L4f:
            r9 = 159(0x9f, float:2.23E-43)
        L51:
            if (r8 > r7) goto L58
            if (r7 > r9) goto L58
            int r6 = r6 + 1
            goto L24
        L58:
            int r11 = -r6
            return r11
        L5a:
            return r3
        L5b:
            r11 = -1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.d1.p(byte[], int, int):int");
    }

    public static byte[] q(long j7) {
        int i10 = 0;
        while (i10 < 6 && (j7 >> ((i10 * 7) + 15)) != 0) {
            i10++;
        }
        int i11 = i10 + 2;
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) (j7 >> (((i10 + 1) - i12) * 8));
        }
        bArr[0] = (byte) (bArr[0] | (65280 >> i10));
        return bArr;
    }

    public static final boolean r(byte[] bArr, byte[] bArr2) {
        s8.j.f("<this>", bArr);
        s8.j.f("prefix", bArr2);
        if (bArr.length < bArr2.length) {
            return false;
        }
        int length = bArr2.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static final int[] s(String str) {
        s8.j.f("<this>", str);
        int i10 = 0;
        int[] iArr = new int[str.codePointCount(0, str.length())];
        int i11 = 0;
        while (i10 < str.length()) {
            int codePointAt = str.codePointAt(i10);
            iArr[i11] = codePointAt;
            i10 += Character.charCount(codePointAt);
            i11++;
        }
        return iArr;
    }

    public static final String t(String str) {
        int i10;
        boolean z3;
        int length = str.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            if (!z10) {
                i10 = i11;
            } else {
                i10 = length;
            }
            char charAt = str.charAt(i10);
            if (!j(charAt) && charAt != 8203) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z10) {
                if (!z3) {
                    z10 = true;
                } else {
                    i11++;
                }
            } else {
                if (!z3) {
                    break;
                }
                length--;
            }
        }
        return str.subSequence(i11, length + 1).toString();
    }

    public static final String u(String str) {
        int i10;
        boolean z3;
        s8.j.f("<this>", str);
        int length = str.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            if (!z10) {
                i10 = i11;
            } else {
                i10 = length;
            }
            char charAt = str.charAt(i10);
            if (charAt != '\t' && charAt != 8203 && (!j(charAt) || (('\t' <= charAt && charAt < 14) || charAt == 133 || (8232 <= charAt && charAt < 8234)))) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z10) {
                if (!z3) {
                    z10 = true;
                } else {
                    i11++;
                }
            } else {
                if (!z3) {
                    break;
                }
                length--;
            }
        }
        return str.subSequence(i11, length + 1).toString();
    }

    public static final byte[] v(String str) {
        s8.j.f("<this>", str);
        byte[] bytes = str.getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        return bytes;
    }

    public static final ArrayList w(String str) {
        s8.j.f("<this>", str);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = -1;
        while (i10 < str.length()) {
            if (j(str.charAt(i10))) {
                if (i11 >= 0) {
                    String substring = str.substring(i11, i10);
                    s8.j.e("substring(...)", substring);
                    arrayList.add(substring);
                }
                i11 = -1;
            } else if (i11 < 0) {
                i11 = i10;
            }
            i10 = r.d(i10, str);
        }
        if (i11 >= 0) {
            String substring2 = str.substring(i11);
            s8.j.e("substring(...)", substring2);
            arrayList.add(substring2);
        }
        return arrayList;
    }

    public byte[] d(long j7, int i10) {
        if (j7 >= 0 && i10 >= 0 && j7 <= h() && i10 <= h() - j7) {
            return k(j7, i10);
        }
        throw new a1("offset outside the index", (Exception) null);
    }

    public abstract long h();

    public abstract byte[] k(long j7, int i10);
}
