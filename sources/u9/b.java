package u9;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f8830a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final b f8831b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final b f8832c = new Object();

    public static final g a(b bVar, String str) {
        g gVar = new g(str);
        g.f8851d.put(str, gVar);
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [ha.f] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v2, types: [ha.f, java.lang.Object] */
    public static String b(String str, int i10, int i11, String str2, int i12) {
        int i13;
        int i14;
        boolean z3;
        boolean z10;
        boolean z11;
        String str3;
        boolean z12 = false;
        if ((i12 & 1) != 0) {
            i13 = 0;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i14 = str.length();
        } else {
            i14 = i11;
        }
        if ((i12 & 8) != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((i12 & 16) != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if ((i12 & 32) != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if ((i12 & 64) == 0) {
            z12 = true;
        }
        s8.j.f("<this>", str);
        int i15 = i13;
        while (i15 < i14) {
            int codePointAt = str.codePointAt(i15);
            int i16 = 128;
            int i17 = 32;
            if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || z12) && !a9.n.W(str2, (char) codePointAt) && ((codePointAt != 37 || (z3 && (!z10 || d(i15, i14, str)))) && (codePointAt != 43 || !z11)))) {
                i15 += Character.charCount(codePointAt);
            } else {
                ?? obj = new Object();
                obj.G(i13, i15, str);
                ?? r22 = 0;
                while (i15 < i14) {
                    int codePointAt2 = str.codePointAt(i15);
                    if (!z3 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z11) {
                            if (z3) {
                                str3 = "+";
                            } else {
                                str3 = "%2B";
                            }
                            obj.I(str3);
                        } else if (codePointAt2 >= i17 && codePointAt2 != 127 && ((codePointAt2 < i16 || z12) && !a9.n.W(str2, (char) codePointAt2) && (codePointAt2 != 37 || (z3 && (!z10 || d(i15, i14, str)))))) {
                            obj.J(codePointAt2);
                        } else {
                            if (r22 == 0) {
                                r22 = new Object();
                            }
                            r22.J(codePointAt2);
                            while (!r22.e()) {
                                byte readByte = r22.readByte();
                                obj.z(37);
                                char[] cArr = m.f8896j;
                                obj.z(cArr[((readByte & 255) >> 4) & 15]);
                                obj.z(cArr[readByte & 15]);
                            }
                        }
                    }
                    i15 += Character.charCount(codePointAt2);
                    i16 = 128;
                    i17 = 32;
                    r22 = r22;
                }
                return obj.n();
            }
        }
        String substring = str.substring(i13, i14);
        s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    public static boolean d(int i10, int i11, String str) {
        int i12 = i10 + 2;
        if (i12 < i11 && str.charAt(i10) == '%' && v9.b.q(str.charAt(i10 + 1)) != -1 && v9.b.q(str.charAt(i12)) != -1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ha.f, java.lang.Object] */
    public static String e(int i10, int i11, int i12, String str) {
        int i13;
        boolean z3 = false;
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) == 0) {
            z3 = true;
        }
        s8.j.f("<this>", str);
        int i14 = i10;
        while (i14 < i11) {
            char charAt = str.charAt(i14);
            if (charAt != '%' && (charAt != '+' || !z3)) {
                i14++;
            } else {
                ?? obj = new Object();
                obj.G(i10, i14, str);
                while (i14 < i11) {
                    int codePointAt = str.codePointAt(i14);
                    if (codePointAt == 37 && (i13 = i14 + 2) < i11) {
                        int q8 = v9.b.q(str.charAt(i14 + 1));
                        int q10 = v9.b.q(str.charAt(i13));
                        if (q8 != -1 && q10 != -1) {
                            obj.z((q8 << 4) + q10);
                            i14 = Character.charCount(codePointAt) + i13;
                        }
                        obj.J(codePointAt);
                        i14 += Character.charCount(codePointAt);
                    } else {
                        if (codePointAt == 43 && z3) {
                            obj.z(32);
                            i14++;
                        }
                        obj.J(codePointAt);
                        i14 += Character.charCount(codePointAt);
                    }
                }
                return obj.n();
            }
        }
        String substring = str.substring(i10, i11);
        s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    public static ArrayList f(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 <= str.length()) {
            int e02 = a9.n.e0(str, '&', i10, 4);
            if (e02 == -1) {
                e02 = str.length();
            }
            int e03 = a9.n.e0(str, '=', i10, 4);
            if (e03 != -1 && e03 <= e02) {
                String substring = str.substring(i10, e03);
                s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
                arrayList.add(substring);
                String substring2 = str.substring(e03 + 1, e02);
                s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring2);
                arrayList.add(substring2);
            } else {
                String substring3 = str.substring(i10, e02);
                s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring3);
                arrayList.add(substring3);
                arrayList.add(null);
            }
            i10 = e02 + 1;
        }
        return arrayList;
    }

    public synchronized g c(String str) {
        g gVar;
        String str2;
        try {
            s8.j.f("javaName", str);
            LinkedHashMap linkedHashMap = g.f8851d;
            gVar = (g) linkedHashMap.get(str);
            if (gVar == null) {
                if (a9.u.R(str, "TLS_", false)) {
                    String substring = str.substring(4);
                    s8.j.e("this as java.lang.String).substring(startIndex)", substring);
                    str2 = "SSL_".concat(substring);
                } else if (a9.u.R(str, "SSL_", false)) {
                    String substring2 = str.substring(4);
                    s8.j.e("this as java.lang.String).substring(startIndex)", substring2);
                    str2 = "TLS_".concat(substring2);
                } else {
                    str2 = str;
                }
                gVar = (g) linkedHashMap.get(str2);
                if (gVar == null) {
                    gVar = new g(str);
                }
                linkedHashMap.put(str, gVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return gVar;
    }
}
