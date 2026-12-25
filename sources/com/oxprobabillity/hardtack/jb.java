package com.oxprobabillity.hardtack;

import android.app.LocaleManager;
import android.os.Build;
import android.provider.Settings;
import android.text.format.DateFormat;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class jb {

    /* renamed from: a, reason: collision with root package name */
    public static final List f1817a = z.c.K(new eb("en", "English", "English"), new eb("ar", "العربية", "Arabic"), new eb("de", "Deutsch", "German"), new eb("es", "Español", "Spanish"), new eb("fr", "Français", "French"), new eb("hi", "हिन्दी", "Hindi"), new eb("it", "Italiano", "Italian"), new eb("ja", "日本語", "Japanese"), new eb("nl", "Nederlands", "Dutch"), new eb("pl", "Polski", "Polish"), new eb("pt-BR", "Português (Brasil)", "Portuguese"), new eb("ru", "Русский", "Russian"), new eb("tr", "Türkçe", "Turkish"), new eb("zh-Hant", "繁體中文", "Traditional Chinese"));

    /* renamed from: b, reason: collision with root package name */
    public static final c8.o f1818b = z.c.I(new g9(13));

    /* renamed from: c, reason: collision with root package name */
    public static final a9.l f1819c;

    /* renamed from: d, reason: collision with root package name */
    public static final a9.l f1820d;
    public static final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final k2.j1 f1821f;

    static {
        new HashSet();
        f1819c = new a9.l("\\{(\\d+)\\}");
        f1820d = new a9.l("\\d{1,3}(?:[.,\\s  ]\\d{3})+");
        Locale forLanguageTag = Locale.forLanguageTag("en");
        s8.j.e("forLanguageTag(...)", forLanguageTag);
        e = k2.s.x(new gb("en", forLanguageTag, new s4(27)));
        f1821f = k2.s.x(Boolean.FALSE);
    }

    public static String a() {
        c8.o oVar = kb.f1870a;
        String a10 = kb.a(a9.n.x0(2, f().f1657a));
        p1 p1Var = p1.f2026a;
        List e10 = p1.e();
        if (!e10.isEmpty()) {
            Iterator it = e10.iterator();
            while (it.hasNext()) {
                if (s8.j.b(((c8.j) it.next()).P, a10)) {
                    s8.j.c(a10);
                    return a10;
                }
            }
            return "eng";
        }
        return "eng";
    }

    public static boolean b() {
        String string = Settings.System.getString(h7.g().getContentResolver(), "time_12_24");
        if (!s8.j.b(string, "24")) {
            if (!s8.j.b(string, "12")) {
                String bestDateTimePattern = DateFormat.getBestDateTimePattern((Locale) d8.o.h0(j()), "j");
                s8.j.e("getBestDateTimePattern(...)", bestDateTimePattern);
                for (int i10 = 0; i10 < bestDateTimePattern.length(); i10++) {
                    char charAt = bestDateTimePattern.charAt(i10);
                    if (charAt == 'H' || charAt == 'k') {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static String c() {
        if (!f().f1657a.equals("ja") && !f().f1657a.equals("zh-Hant")) {
            return " ";
        }
        return BuildConfig.FLAVOR;
    }

    public static LocaleManager d() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.b.a(h7.g().getSystemService(b.b.q()));
        }
        return null;
    }

    public static String e() {
        Object obj;
        Iterator it = f1817a.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((eb) obj).f1584a.equals(f().f1657a)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        eb ebVar = (eb) obj;
        if (ebVar != null) {
            return ebVar.f1585b;
        }
        return f().f1657a;
    }

    public static gb f() {
        return (gb) e.getValue();
    }

    public static String g() {
        List j7 = j();
        ArrayList arrayList = new ArrayList(d8.p.T(j7, 10));
        Iterator it = j7.iterator();
        while (it.hasNext()) {
            arrayList.add(((Locale) it.next()).toLanguageTag());
        }
        return o(arrayList);
    }

    public static String h() {
        Object obj;
        String country;
        Iterator it = j().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((Locale) obj).getCountry().length() == 2) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Locale locale = (Locale) obj;
        if (locale != null && (country = locale.getCountry()) != null) {
            return country;
        }
        return "US";
    }

    public static String i() {
        String str = f().f1657a;
        int hashCode = str.hashCode();
        if (hashCode != -372468770) {
            if (hashCode != 3329) {
                if (hashCode != 3383 || !str.equals("ja")) {
                    return ".";
                }
                return "。";
            }
            if (str.equals("hi")) {
                return "।";
            }
            return ".";
        }
        if (!str.equals("zh-Hant")) {
            return ".";
        }
        return "。";
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r0 = r0.getSystemLocales();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037 A[LOOP:0: B:8:0x0035->B:9:0x0037, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List j() {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L1c
            android.app.LocaleManager r0 = d()
            if (r0 == 0) goto L12
            android.os.LocaleList r0 = b.b.C(r0)
            if (r0 != 0) goto L2b
        L12:
            android.os.LocaleList r0 = android.os.LocaleList.getDefault()
            java.lang.String r1 = "getDefault(...)"
        L18:
            s8.j.e(r1, r0)
            goto L2b
        L1c:
            android.content.res.Resources r0 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            android.os.LocaleList r0 = r0.getLocales()
            java.lang.String r1 = "getLocales(...)"
            goto L18
        L2b:
            int r1 = r0.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            r3 = 0
        L35:
            if (r3 >= r1) goto L41
            java.util.Locale r4 = r0.get(r3)
            r2.add(r4)
            int r3 = r3 + 1
            goto L35
        L41:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L4e
            java.util.Locale r0 = java.util.Locale.US
            java.util.List r0 = z.c.J(r0)
            return r0
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.jb.j():java.util.List");
    }

    public static String k(String str) {
        Character ch;
        s8.j.f("name", str);
        if (!f().f1657a.equals("de")) {
            if (1 < str.length()) {
                ch = Character.valueOf(str.charAt(1));
            } else {
                ch = null;
            }
            if (ch == null || !Character.isUpperCase(ch.charValue())) {
                String lowerCase = a9.n.x0(1, str).toLowerCase(f().f1658b);
                s8.j.e("toLowerCase(...)", lowerCase);
                return lowerCase.concat(a9.n.X(1, str));
            }
            return str;
        }
        return str;
    }

    public static Double l(String str) {
        String O;
        s8.j.f("s", str);
        if (str.length() != 0) {
            if (Character.isDigit(str.charAt(0)) || a9.n.W("-−+±", str.charAt(0))) {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    if (Character.isLetter(str.charAt(i10))) {
                        return null;
                    }
                }
                a9.l lVar = f1820d;
                lVar.getClass();
                if (((Pattern) lVar.Q).matcher(str).matches()) {
                    StringBuilder sb2 = new StringBuilder();
                    int length = str.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        char charAt = str.charAt(i11);
                        if (Character.isDigit(charAt)) {
                            sb2.append(charAt);
                        }
                    }
                    O = sb2.toString();
                } else {
                    O = a9.u.O(a9.u.O(str, ',', '.'), (char) 8722, '-');
                }
                return a9.t.G(O);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        if (r0.equals("ru") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        return r4.concat(" %");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r0.equals("fr") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        if (r0.equals("es") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r0.equals("de") == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m(java.lang.String r4) {
        /*
            com.oxprobabillity.hardtack.gb r0 = f()
            java.lang.String r0 = r0.f1657a
            int r1 = r0.hashCode()
            r2 = 3201(0xc81, float:4.486E-42)
            java.lang.String r3 = "%"
            if (r1 == r2) goto L4a
            r2 = 3246(0xcae, float:4.549E-42)
            if (r1 == r2) goto L41
            r2 = 3276(0xccc, float:4.59E-42)
            if (r1 == r2) goto L38
            r2 = 3651(0xe43, float:5.116E-42)
            if (r1 == r2) goto L2f
            r2 = 3710(0xe7e, float:5.199E-42)
            if (r1 == r2) goto L21
            goto L52
        L21:
            java.lang.String r1 = "tr"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2a
            goto L52
        L2a:
            java.lang.String r4 = r3.concat(r4)
            return r4
        L2f:
            java.lang.String r1 = "ru"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L57
            goto L52
        L38:
            java.lang.String r1 = "fr"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L57
            goto L52
        L41:
            java.lang.String r1 = "es"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L57
            goto L52
        L4a:
            java.lang.String r1 = "de"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L57
        L52:
            java.lang.String r4 = r4.concat(r3)
            return r4
        L57:
            java.lang.String r0 = " %"
            java.lang.String r4 = r4.concat(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.jb.m(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r6 = r6.getApplicationLocales();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void n(java.util.List r6, int r7) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.jb.n(java.util.List, int):void");
    }

    public static String o(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String language = Locale.forLanguageTag((String) it.next()).getLanguage();
            s8.j.b(language, "xa");
            if (s8.j.b(language, "zh")) {
                return "zh-Hant";
            }
            if (s8.j.b(language, "pt")) {
                return "pt-BR";
            }
            List list2 = f1817a;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((eb) it2.next()).f1584a.equals(language)) {
                        s8.j.c(language);
                        return language;
                    }
                }
            }
        }
        return "en";
    }
}
