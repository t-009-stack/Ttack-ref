package a9;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class u extends t {
    public static String H(byte[] bArr) {
        return new String(bArr, b.f263a);
    }

    public static byte[] I(String str) {
        s8.j.f("<this>", str);
        byte[] bytes = str.getBytes(b.f263a);
        s8.j.e("getBytes(...)", bytes);
        return bytes;
    }

    public static boolean J(String str, String str2) {
        s8.j.f("<this>", str);
        s8.j.f("suffix", str2);
        return str.endsWith(str2);
    }

    public static boolean K(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final void L(String str) {
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    public static boolean M(int i10, int i11, int i12, String str, String str2, boolean z3) {
        s8.j.f("<this>", str);
        s8.j.f("other", str2);
        if (!z3) {
            return str.regionMatches(i10, str2, i11, i12);
        }
        return str.regionMatches(z3, i10, str2, i11, i12);
    }

    public static String N(int i10, String str) {
        if (i10 >= 0) {
            if (i10 != 0) {
                int i11 = 1;
                if (i10 != 1) {
                    int length = str.length();
                    if (length != 0) {
                        if (length != 1) {
                            StringBuilder sb2 = new StringBuilder(str.length() * i10);
                            if (1 <= i10) {
                                while (true) {
                                    sb2.append((CharSequence) str);
                                    if (i11 == i10) {
                                        break;
                                    }
                                    i11++;
                                }
                            }
                            String sb3 = sb2.toString();
                            s8.j.c(sb3);
                            return sb3;
                        }
                        char charAt = str.charAt(0);
                        char[] cArr = new char[i10];
                        for (int i12 = 0; i12 < i10; i12++) {
                            cArr[i12] = charAt;
                        }
                        return new String(cArr);
                    }
                    return BuildConfig.FLAVOR;
                }
                return str.toString();
            }
            return BuildConfig.FLAVOR;
        }
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
    }

    public static String O(String str, char c10, char c11) {
        s8.j.f("<this>", str);
        String replace = str.replace(c10, c11);
        s8.j.e("replace(...)", replace);
        return replace;
    }

    public static String P(String str, String str2, String str3) {
        s8.j.f("<this>", str);
        s8.j.f("oldValue", str2);
        s8.j.f("newValue", str3);
        int c02 = n.c0(str, str2, 0, false);
        if (c02 < 0) {
            return str;
        }
        int length = str2.length();
        int i10 = 1;
        if (length >= 1) {
            i10 = length;
        }
        int length2 = str3.length() + (str.length() - length);
        if (length2 >= 0) {
            StringBuilder sb2 = new StringBuilder(length2);
            int i11 = 0;
            do {
                sb2.append((CharSequence) str, i11, c02);
                sb2.append(str3);
                i11 = c02 + length;
                if (c02 >= str.length()) {
                    break;
                }
                c02 = n.c0(str, str2, c02 + i10, false);
            } while (c02 > 0);
            sb2.append((CharSequence) str, i11, str.length());
            String sb3 = sb2.toString();
            s8.j.e("toString(...)", sb3);
            return sb3;
        }
        throw new OutOfMemoryError();
    }

    public static boolean Q(String str, String str2, int i10, boolean z3) {
        s8.j.f("<this>", str);
        if (!z3) {
            return str.startsWith(str2, i10);
        }
        return M(i10, 0, str2.length(), str, str2, z3);
    }

    public static boolean R(String str, String str2, boolean z3) {
        s8.j.f("<this>", str);
        s8.j.f("prefix", str2);
        if (!z3) {
            return str.startsWith(str2);
        }
        return M(0, 0, str2.length(), str, str2, z3);
    }

    public static Integer S(int i10, String str) {
        boolean z3;
        int i11;
        int i12;
        s8.j.f("<this>", str);
        z.c.d(i10);
        int length = str.length();
        if (length != 0) {
            int i13 = 0;
            char charAt = str.charAt(0);
            int i14 = -2147483647;
            if (s8.j.g(charAt, 48) < 0) {
                i11 = 1;
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            i14 = Integer.MIN_VALUE;
                            z3 = true;
                        } else {
                            return null;
                        }
                    } else {
                        z3 = false;
                    }
                } else {
                    return null;
                }
            } else {
                z3 = false;
                i11 = 0;
            }
            int i15 = -59652323;
            while (i11 < length) {
                int digit = Character.digit((int) str.charAt(i11), i10);
                if (digit >= 0) {
                    if ((i13 < i15 && (i15 != -59652323 || i13 < (i15 = i14 / i10))) || (i12 = i13 * i10) < i14 + digit) {
                        return null;
                    }
                    i13 = i12 - digit;
                    i11++;
                } else {
                    return null;
                }
            }
            if (z3) {
                return Integer.valueOf(i13);
            }
            return Integer.valueOf(-i13);
        }
        return null;
    }

    public static Integer T(String str) {
        s8.j.f("<this>", str);
        return S(10, str);
    }

    public static Long U(String str) {
        boolean z3;
        s8.j.f("<this>", str);
        z.c.d(10);
        int length = str.length();
        if (length != 0) {
            int i10 = 0;
            char charAt = str.charAt(0);
            long j7 = -9223372036854775807L;
            if (s8.j.g(charAt, 48) < 0) {
                z3 = true;
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            j7 = Long.MIN_VALUE;
                            i10 = 1;
                        } else {
                            return null;
                        }
                    } else {
                        z3 = false;
                        i10 = 1;
                    }
                } else {
                    return null;
                }
            } else {
                z3 = false;
            }
            long j9 = 0;
            long j10 = -256204778801521550L;
            while (i10 < length) {
                int digit = Character.digit((int) str.charAt(i10), 10);
                if (digit >= 0) {
                    if (j9 < j10) {
                        if (j10 == -256204778801521550L) {
                            j10 = j7 / 10;
                            if (j9 < j10) {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                    long j11 = j9 * 10;
                    long j12 = digit;
                    if (j11 < j7 + j12) {
                        return null;
                    }
                    j9 = j11 - j12;
                    i10++;
                } else {
                    return null;
                }
            }
            if (z3) {
                return Long.valueOf(j9);
            }
            return Long.valueOf(-j9);
        }
        return null;
    }
}
