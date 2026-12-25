package a9;

import com.github.luben.zstd.BuildConfig;
import d8.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s.y;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class n extends u {
    public static CharSequence A0(String str) {
        int length = str.length() - 1;
        if (length < 0) {
            return BuildConfig.FLAVOR;
        }
        while (true) {
            int i10 = length - 1;
            if (!z.c.G(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i10 >= 0) {
                length = i10;
            } else {
                return BuildConfig.FLAVOR;
            }
        }
    }

    public static String B0(String str, char... cArr) {
        CharSequence charSequence;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!d8.l.P(cArr, str.charAt(length))) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
        }
        charSequence = BuildConfig.FLAVOR;
        return charSequence.toString();
    }

    public static String C0(String str, char... cArr) {
        CharSequence charSequence;
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                if (!d8.l.P(cArr, str.charAt(i10))) {
                    charSequence = str.subSequence(i10, str.length());
                    break;
                }
                i10++;
            } else {
                charSequence = BuildConfig.FLAVOR;
                break;
            }
        }
        return charSequence.toString();
    }

    public static boolean V(CharSequence charSequence, CharSequence charSequence2, boolean z3) {
        s8.j.f("<this>", charSequence);
        s8.j.f("other", charSequence2);
        if (charSequence2 instanceof String) {
            if (f0(charSequence, (String) charSequence2, 0, z3, 2) >= 0) {
                return true;
            }
        } else if (d0(charSequence, charSequence2, 0, charSequence.length(), z3, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean W(CharSequence charSequence, char c10) {
        s8.j.f("<this>", charSequence);
        if (e0(charSequence, c10, 0, 2) < 0) {
            return false;
        }
        return true;
    }

    public static String X(int i10, String str) {
        s8.j.f("<this>", str);
        if (i10 >= 0) {
            int length = str.length();
            if (i10 > length) {
                i10 = length;
            }
            String substring = str.substring(i10);
            s8.j.e("substring(...)", substring);
            return substring;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Requested character count ", " is less than zero.").toString());
    }

    public static String Y(int i10, String str) {
        if (i10 >= 0) {
            int length = str.length() - i10;
            if (length < 0) {
                length = 0;
            }
            return x0(length, str);
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Requested character count ", " is less than zero.").toString());
    }

    public static boolean Z(CharSequence charSequence, String str) {
        s8.j.f("<this>", charSequence);
        if (charSequence instanceof String) {
            return u.J((String) charSequence, str);
        }
        return l0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static int a0(CharSequence charSequence) {
        s8.j.f("<this>", charSequence);
        return charSequence.length() - 1;
    }

    public static final boolean b0(int i10, String str) {
        s8.j.f("<this>", str);
        if (i10 >= 0 && i10 <= str.length() - 2 && Character.isHighSurrogate(str.charAt(i10)) && Character.isLowSurrogate(str.charAt(i10 + 1))) {
            return true;
        }
        return false;
    }

    public static final int c0(CharSequence charSequence, String str, int i10, boolean z3) {
        s8.j.f("<this>", charSequence);
        s8.j.f("string", str);
        if (!z3 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i10);
        }
        return d0(charSequence, str, i10, charSequence.length(), z3, false);
    }

    public static final int d0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z3, boolean z10) {
        x8.b bVar;
        if (!z10) {
            if (i10 < 0) {
                i10 = 0;
            }
            int length = charSequence.length();
            if (i11 > length) {
                i11 = length;
            }
            bVar = new x8.b(i10, i11, 1);
        } else {
            int a02 = a0(charSequence);
            if (i10 > a02) {
                i10 = a02;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            bVar = new x8.b(i10, i11, -1);
        }
        boolean z11 = charSequence instanceof String;
        int i12 = bVar.R;
        int i13 = bVar.Q;
        int i14 = bVar.P;
        if (z11 && (charSequence2 instanceof String)) {
            if ((i12 > 0 && i14 <= i13) || (i12 < 0 && i13 <= i14)) {
                int i15 = i14;
                while (true) {
                    String str = (String) charSequence2;
                    boolean z12 = z3;
                    if (u.M(0, i15, str.length(), str, (String) charSequence, z12)) {
                        return i15;
                    }
                    if (i15 == i13) {
                        break;
                    }
                    i15 += i12;
                    z3 = z12;
                }
            }
        } else {
            boolean z13 = z3;
            if ((i12 > 0 && i14 <= i13) || (i12 < 0 && i13 <= i14)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z14 = z13;
                    z13 = z14;
                    if (l0(charSequence4, 0, charSequence3, i14, charSequence2.length(), z14)) {
                        return i14;
                    }
                    if (i14 == i13) {
                        break;
                    }
                    i14 += i12;
                    charSequence2 = charSequence4;
                    charSequence = charSequence3;
                }
            }
        }
        return -1;
    }

    public static int e0(CharSequence charSequence, char c10, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        s8.j.f("<this>", charSequence);
        if (!(charSequence instanceof String)) {
            return g0(charSequence, new char[]{c10}, i10, false);
        }
        return ((String) charSequence).indexOf(c10, i10);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, String str, int i10, boolean z3, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z3 = false;
        }
        return c0(charSequence, str, i10, z3);
    }

    public static final int g0(CharSequence charSequence, char[] cArr, int i10, boolean z3) {
        s8.j.f("<this>", charSequence);
        s8.j.f("chars", cArr);
        if (!z3 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(d8.l.m0(cArr), i10);
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int a02 = a0(charSequence);
        if (i10 > a02) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i10);
            for (char c10 : cArr) {
                if (z.c.f(c10, charAt, z3)) {
                    return i10;
                }
            }
            if (i10 != a02) {
                i10++;
            } else {
                return -1;
            }
        }
    }

    public static boolean h0(CharSequence charSequence) {
        s8.j.f("<this>", charSequence);
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!z.c.G(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static int i0(int i10, String str, String str2) {
        int i11;
        if ((i10 & 2) != 0) {
            i11 = a0(str);
        } else {
            i11 = 0;
        }
        s8.j.f("<this>", str);
        s8.j.f("string", str2);
        return str.lastIndexOf(str2, i11);
    }

    public static int j0(CharSequence charSequence, char c10, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = a0(charSequence);
        }
        s8.j.f("<this>", charSequence);
        if (!(charSequence instanceof String)) {
            char[] cArr = {c10};
            if (charSequence instanceof String) {
                return ((String) charSequence).lastIndexOf(d8.l.m0(cArr), i10);
            }
            int a02 = a0(charSequence);
            if (i10 > a02) {
                i10 = a02;
            }
            while (-1 < i10) {
                if (z.c.f(cArr[0], charSequence.charAt(i10), false)) {
                    return i10;
                }
                i10--;
            }
            return -1;
        }
        return ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static String k0(int i10, String str) {
        CharSequence charSequence;
        s8.j.f("<this>", str);
        if (i10 >= 0) {
            if (i10 <= str.length()) {
                charSequence = str.subSequence(0, str.length());
            } else {
                StringBuilder sb2 = new StringBuilder(i10);
                int length = i10 - str.length();
                int i11 = 1;
                if (1 <= length) {
                    while (true) {
                        sb2.append('0');
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                    }
                }
                sb2.append((CharSequence) str);
                charSequence = sb2;
            }
            return charSequence.toString();
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Desired length ", " is less than zero."));
    }

    public static final boolean l0(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12, boolean z3) {
        s8.j.f("<this>", charSequence);
        s8.j.f("other", charSequence2);
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > charSequence2.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!z.c.f(charSequence.charAt(i10 + i13), charSequence2.charAt(i11 + i13), z3)) {
                return false;
            }
        }
        return true;
    }

    public static String m0(String str, String str2) {
        s8.j.f("prefix", str2);
        if (u.R(str, str2, false)) {
            String substring = str.substring(str2.length());
            s8.j.e("substring(...)", substring);
            return substring;
        }
        return str;
    }

    public static String n0(String str, String str2) {
        s8.j.f("<this>", str);
        if (Z(str, str2)) {
            String substring = str.substring(0, str.length() - str2.length());
            s8.j.e("substring(...)", substring);
            return substring;
        }
        return str;
    }

    public static final void o0(int i10) {
        if (i10 >= 0) {
        } else {
            throw new IllegalArgumentException(y.c(i10, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List p0(int i10, CharSequence charSequence, String str) {
        boolean z3;
        o0(i10);
        int c02 = c0(charSequence, str, 0, false);
        if (c02 != -1 && i10 != 1) {
            if (i10 > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i11 = 10;
            if (z3 && i10 <= 10) {
                i11 = i10;
            }
            ArrayList arrayList = new ArrayList(i11);
            int i12 = 0;
            do {
                arrayList.add(charSequence.subSequence(i12, c02).toString());
                i12 = str.length() + c02;
                if (z3 && arrayList.size() == i10 - 1) {
                    break;
                }
                c02 = c0(charSequence, str, i12, false);
            } while (c02 != -1);
            arrayList.add(charSequence.subSequence(i12, charSequence.length()).toString());
            return arrayList;
        }
        return z.c.J(charSequence.toString());
    }

    public static List q0(CharSequence charSequence, char[] cArr, int i10) {
        int i11;
        if ((i10 & 4) != 0) {
            i11 = 0;
        } else {
            i11 = 2;
        }
        s8.j.f("<this>", charSequence);
        s8.j.f("delimiters", cArr);
        if (cArr.length == 1) {
            return p0(i11, charSequence, String.valueOf(cArr[0]));
        }
        o0(i11);
        a0 a0Var = new a0(2, new d(charSequence, i11, new v(0, cArr)));
        ArrayList arrayList = new ArrayList(d8.p.T(a0Var, 10));
        Iterator it = a0Var.iterator();
        while (true) {
            c cVar = (c) it;
            if (cVar.hasNext()) {
                x8.d dVar = (x8.d) cVar.next();
                s8.j.f("range", dVar);
                arrayList.add(charSequence.subSequence(dVar.P, dVar.Q + 1).toString());
            } else {
                return arrayList;
            }
        }
    }

    public static List r0(String str, String[] strArr) {
        s8.j.f("<this>", str);
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return p0(0, str, str2);
            }
        }
        o0(0);
        int i10 = 2;
        a0 a0Var = new a0(i10, new d(str, 0, new v(1, d8.l.M(strArr))));
        ArrayList arrayList = new ArrayList(d8.p.T(a0Var, 10));
        Iterator it = a0Var.iterator();
        while (true) {
            c cVar = (c) it;
            if (cVar.hasNext()) {
                x8.d dVar = (x8.d) cVar.next();
                s8.j.f("range", dVar);
                arrayList.add(str.subSequence(dVar.P, dVar.Q + 1).toString());
            } else {
                return arrayList;
            }
        }
    }

    public static String s0(String str, char c10, String str2) {
        s8.j.f("<this>", str);
        int e02 = e0(str, c10, 0, 6);
        if (e02 == -1) {
            return str2;
        }
        String substring = str.substring(e02 + 1, str.length());
        s8.j.e("substring(...)", substring);
        return substring;
    }

    public static String t0(String str, String str2) {
        s8.j.f("<this>", str);
        s8.j.f("delimiter", str2);
        s8.j.f("missingDelimiterValue", str);
        int f02 = f0(str, str2, 0, false, 6);
        if (f02 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + f02, str.length());
        s8.j.e("substring(...)", substring);
        return substring;
    }

    public static String u0(String str, char c10, String str2) {
        s8.j.f("<this>", str);
        s8.j.f("missingDelimiterValue", str2);
        int j02 = j0(str, c10, 0, 6);
        if (j02 == -1) {
            return str2;
        }
        String substring = str.substring(j02 + 1, str.length());
        s8.j.e("substring(...)", substring);
        return substring;
    }

    public static String v0(String str, char c10) {
        s8.j.f("<this>", str);
        s8.j.f("missingDelimiterValue", str);
        int e02 = e0(str, c10, 0, 6);
        if (e02 == -1) {
            return str;
        }
        String substring = str.substring(0, e02);
        s8.j.e("substring(...)", substring);
        return substring;
    }

    public static String w0(String str, char c10, String str2) {
        s8.j.f("<this>", str);
        s8.j.f("missingDelimiterValue", str2);
        int j02 = j0(str, c10, 0, 6);
        if (j02 == -1) {
            return str2;
        }
        String substring = str.substring(0, j02);
        s8.j.e("substring(...)", substring);
        return substring;
    }

    public static String x0(int i10, String str) {
        s8.j.f("<this>", str);
        if (i10 >= 0) {
            int length = str.length();
            if (i10 > length) {
                i10 = length;
            }
            String substring = str.substring(0, i10);
            s8.j.e("substring(...)", substring);
            return substring;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Requested character count ", " is less than zero.").toString());
    }

    public static CharSequence y0(CharSequence charSequence) {
        int i10;
        s8.j.f("<this>", charSequence);
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z3 = false;
        while (i11 <= length) {
            if (!z3) {
                i10 = i11;
            } else {
                i10 = length;
            }
            boolean G = z.c.G(charSequence.charAt(i10));
            if (!z3) {
                if (!G) {
                    z3 = true;
                } else {
                    i11++;
                }
            } else {
                if (!G) {
                    break;
                }
                length--;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    public static String z0(String str, char... cArr) {
        int i10;
        int length = str.length() - 1;
        int i11 = 0;
        boolean z3 = false;
        while (i11 <= length) {
            if (!z3) {
                i10 = i11;
            } else {
                i10 = length;
            }
            boolean P = d8.l.P(cArr, str.charAt(i10));
            if (!z3) {
                if (!P) {
                    z3 = true;
                } else {
                    i11++;
                }
            } else {
                if (!P) {
                    break;
                }
                length--;
            }
        }
        return str.subSequence(i11, length + 1).toString();
    }
}
