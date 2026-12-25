package a8;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f188a = Pattern.compile("\\X");

    public static String a(int i10, int i11, String str) {
        if (str.length() <= i10) {
            byte[] bytes = str.getBytes(a9.b.f263a);
            s8.j.e("getBytes(...)", bytes);
            if (bytes.length <= i11) {
                return str;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (String str2 : z8.j.L(new d8.n(new d(str, (h8.c) null, 0)), i10)) {
            s8.j.c(str2);
            byte[] bytes2 = str2.getBytes(a9.b.f263a);
            s8.j.e("getBytes(...)", bytes2);
            i12 += bytes2.length;
            if (i12 > i11) {
                break;
            }
            sb2.append(str2);
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public static String b(String str, boolean z3) {
        boolean z10;
        byte type;
        StringBuilder sb2 = new StringBuilder(str.length());
        int i10 = 0;
        while (i10 < str.length()) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt == 10) {
                z10 = z3;
            } else {
                z10 = true;
                if (codePointAt != 8204 && codePointAt != 8205 && codePointAt != 65039 && ((type = (byte) Character.getType(codePointAt)) == 15 || type == 16 || type == 18 || type == 19 || type == 13 || type == 14 || (type == 0 && (126976 > codePointAt || codePointAt >= 129792)))) {
                    z10 = false;
                }
            }
            if (z10) {
                sb2.appendCodePoint(codePointAt);
            }
            i10 += Character.charCount(codePointAt);
        }
        return sb2.toString();
    }

    public static String c(String str) {
        s8.j.f("s", str);
        StringBuilder sb2 = new StringBuilder();
        z8.i x10 = f2.b.x(new d(b(str, false), (h8.c) null, 0));
        while (true) {
            boolean z3 = false;
            while (x10.hasNext()) {
                String str2 = (String) x10.next();
                if (Character.getType(str2.charAt(0)) == 12) {
                    if (sb2.length() > 0) {
                        z3 = true;
                    }
                } else {
                    if (z3) {
                        sb2.append(' ');
                        z3 = false;
                    }
                    sb2.append(str2);
                }
            }
            String sb3 = sb2.toString();
            s8.j.e("toString(...)", sb3);
            return a(32, 96, sb3);
        }
    }
}
