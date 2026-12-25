package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final a9.l f1549a = new a9.l("\\d+(?:[.,]\\d+)*");

    /* renamed from: b, reason: collision with root package name */
    public static final a9.l f1550b = new a9.l("\\d{1,3}(?:,\\d{3})+|[1-9]\\d{0,2}(?:\\.\\d{3})+");

    /* renamed from: c, reason: collision with root package name */
    public static final a9.l f1551c = new a9.l("\\s*Your library doesn.t cover this\\W*$");

    public static String a(String str) {
        Object obj;
        s8.j.f("answer", str);
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (Character.isLetter(charAt)) {
                sb2.append(charAt);
            }
        }
        String lowerCase = sb2.toString().toLowerCase(Locale.ROOT);
        s8.j.e("toLowerCase(...)", lowerCase);
        Iterator it = z.c.K("Your library doesn't cover this", e9.F1("Your library doesn't cover this", new Object[0], null, null, 28)).iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                String str2 = (String) obj;
                StringBuilder sb3 = new StringBuilder();
                int length2 = str2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    char charAt2 = str2.charAt(i11);
                    if (Character.isLetter(charAt2)) {
                        sb3.append(charAt2);
                    }
                }
                String lowerCase2 = sb3.toString().toLowerCase(Locale.ROOT);
                s8.j.e("toLowerCase(...)", lowerCase2);
                String str3 = lowerCase;
                while (a9.u.R(str3, lowerCase2, false)) {
                    str3 = a9.n.X(lowerCase2.length(), str3);
                }
                if (str3.length() < lowerCase.length() && a9.u.R(lowerCase2, str3, false)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        String str4 = (String) obj;
        if (str4 == null) {
            return null;
        }
        return str4.concat(".");
    }

    public static List b(String str) {
        s8.j.f("s", str);
        Pattern compile = Pattern.compile("\\[\\d+(?:,\\s*\\d+)*]");
        s8.j.e("compile(...)", compile);
        String replaceAll = compile.matcher(str).replaceAll(BuildConfig.FLAVOR);
        s8.j.e("replaceAll(...)", replaceAll);
        Pattern compile2 = Pattern.compile("(?m)^\\s*\\d+[.)]\\s");
        s8.j.e("compile(...)", compile2);
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll(BuildConfig.FLAVOR);
        s8.j.e("replaceAll(...)", replaceAll2);
        return z8.j.M(z8.j.J(a9.l.b(f1549a, replaceAll2), new b9.f(2)));
    }

    public static final String c(String str) {
        a9.l lVar = f1550b;
        lVar.getClass();
        s8.j.f("input", str);
        if (((Pattern) lVar.Q).matcher(str).matches()) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str.charAt(i10);
                if (Character.isDigit(charAt)) {
                    sb2.append(charAt);
                }
            }
            return sb2.toString();
        }
        return a9.u.O(str, ',', '.');
    }
}
