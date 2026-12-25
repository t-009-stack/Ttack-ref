package com.oxprobabillity.hardtack;

import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class wo {

    /* renamed from: a, reason: collision with root package name */
    public static final List f2350a = z.c.K("en", "es", "fr", "de", "it", "pt", "nl", "pl", "cs", "sk", "ro", "hu", "el", "sv", "da", "nb", "fi", "uk", "ru", "bg", "sr", "hr", "lt", "lv", "et", "tr", "ar", "he", "fa", "hi", "bn", "ur", "id", "ms", "vi", "th", "tl", "zh-CN", "zh-TW", "ja", "ko", "sw");

    public static String a(String str) {
        s8.j.f("c", str);
        int hashCode = str.hashCode();
        if (hashCode != 3508) {
            if (hashCode != 3704) {
                if (hashCode != 115813226) {
                    if (hashCode == 115813762 && str.equals("zh-TW")) {
                        return "Chinese, Traditional";
                    }
                } else if (str.equals("zh-CN")) {
                    return "Chinese, Simplified";
                }
            } else if (str.equals("tl")) {
                return "Filipino";
            }
        } else if (str.equals("nb")) {
            return "Norwegian";
        }
        String displayLanguage = Locale.forLanguageTag(str).getDisplayLanguage(Locale.ENGLISH);
        s8.j.e("getDisplayLanguage(...)", displayLanguage);
        return displayLanguage;
    }

    public static String b() {
        List list = jb.f1817a;
        String str = jb.f().f1657a;
        if (str.equals("zh-Hant")) {
            return "zh-TW";
        }
        if (str.equals("xa")) {
            return "en";
        }
        return a9.n.x0(2, jb.f().f1657a);
    }

    public static String c(String str) {
        String displayLanguage;
        String str2;
        s8.j.f("c", str);
        List list = jb.f1817a;
        if (jb.f().f1657a.equals("en")) {
            displayLanguage = a(str);
        } else if (a9.u.R(str, "zh", false)) {
            if (str.equals("zh-CN")) {
                str2 = "zh-Hans";
            } else {
                str2 = "zh-Hant";
            }
            displayLanguage = Locale.forLanguageTag(str2).getDisplayName(jb.f().f1658b);
        } else {
            displayLanguage = Locale.forLanguageTag(str).getDisplayLanguage(jb.f().f1658b);
        }
        s8.j.c(displayLanguage);
        if (displayLanguage.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) z.c.R(displayLanguage.charAt(0), jb.f().f1658b));
            String substring = displayLanguage.substring(1);
            s8.j.e("substring(...)", substring);
            sb2.append(substring);
            return sb2.toString();
        }
        return displayLanguage;
    }
}
