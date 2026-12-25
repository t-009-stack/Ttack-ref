package y7;

import com.github.luben.zstd.BuildConfig;
import java.text.Normalizer;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class r2 {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.o f10165a = z.c.I(new s1.i1(10));

    public static String a(String str) {
        String lowerCase;
        s8.j.f("s", str);
        StringBuilder sb2 = new StringBuilder(str.length());
        String b10 = b(str);
        int i10 = 0;
        while (true) {
            if (i10 < b10.length()) {
                if (b10.charAt(i10) < 128) {
                    i10++;
                } else {
                    StringBuilder sb3 = new StringBuilder(b10.length());
                    int i11 = 0;
                    while (i11 < b10.length()) {
                        int codePointAt = b10.codePointAt(i11);
                        if (65280 <= codePointAt && codePointAt < 65520) {
                            char[] chars = Character.toChars(codePointAt);
                            s8.j.e("toChars(...)", chars);
                            sb3.append(Normalizer.normalize(new String(chars), Normalizer.Form.NFKC));
                        } else {
                            sb3.appendCodePoint(codePointAt);
                        }
                        i11 += Character.charCount(codePointAt);
                    }
                    StringBuilder sb4 = new StringBuilder(b10.length());
                    String normalize = Normalizer.normalize(sb3, Normalizer.Form.NFD);
                    s8.j.e("normalize(...)", normalize);
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < normalize.length()) {
                        int codePointAt2 = normalize.codePointAt(i12);
                        byte type = (byte) Character.getType(codePointAt2);
                        if (type != 6 && type != 7 && type != 8) {
                            i13 = codePointAt2;
                        }
                        if (i13 == codePointAt2 || i13 >= 1296) {
                            sb4.appendCodePoint(codePointAt2);
                        }
                        i12 += Character.charCount(codePointAt2);
                    }
                    String normalize2 = Normalizer.normalize(sb4, Normalizer.Form.NFC);
                    s8.j.e("normalize(...)", normalize2);
                    Locale locale = Locale.ROOT;
                    String upperCase = normalize2.toUpperCase(locale);
                    s8.j.e("toUpperCase(...)", upperCase);
                    String lowerCase2 = upperCase.toLowerCase(locale);
                    s8.j.e("toLowerCase(...)", lowerCase2);
                    lowerCase = a9.u.O(lowerCase2, (char) 962, (char) 963);
                }
            } else {
                lowerCase = b10.toLowerCase(Locale.ROOT);
                s8.j.e("toLowerCase(...)", lowerCase);
                break;
            }
        }
        int i14 = 0;
        boolean z3 = false;
        while (i14 < lowerCase.length()) {
            int codePointAt3 = lowerCase.codePointAt(i14);
            if (!c(codePointAt3)) {
                z3 = true;
            } else {
                if (z3 && sb2.length() > 0) {
                    sb2.append(' ');
                }
                sb2.appendCodePoint(codePointAt3);
                z3 = false;
            }
            i14 += Character.charCount(codePointAt3);
        }
        String sb5 = sb2.toString();
        s8.j.e("toString(...)", sb5);
        return sb5;
    }

    public static String b(String str) {
        String str2;
        s8.j.f("s", str);
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            if (charAt >= 128 || charAt == '\'' || charAt == '`') {
                StringBuilder sb2 = new StringBuilder(str.length() + 8);
                while (i10 < str.length()) {
                    int codePointAt = str.codePointAt(i10);
                    switch (codePointAt) {
                        case 39:
                        case 96:
                        case 699:
                        case 700:
                        case 8216:
                        case 8217:
                            str2 = BuildConfig.FLAVOR;
                            break;
                        case 198:
                        case 230:
                            str2 = "ae";
                            break;
                        case 208:
                        case 240:
                        case 272:
                        case 273:
                            str2 = "d";
                            break;
                        case 216:
                        case 248:
                            str2 = "o";
                            break;
                        case 222:
                        case 254:
                            str2 = "th";
                            break;
                        case 223:
                        case 7838:
                            str2 = "ss";
                            break;
                        case 295:
                            str2 = "h";
                            break;
                        case 304:
                        case 305:
                            str2 = "i";
                            break;
                        case 321:
                        case 322:
                            str2 = "l";
                            break;
                        case 338:
                        case 339:
                            str2 = "oe";
                            break;
                        default:
                            str2 = null;
                            break;
                    }
                    if (str2 != null) {
                        sb2.append(str2);
                    } else {
                        sb2.appendCodePoint(codePointAt);
                        if ((12352 <= codePointAt && codePointAt < 12544) || ((13312 <= codePointAt && codePointAt < 40960) || ((63744 <= codePointAt && codePointAt < 64256) || (131072 <= codePointAt && codePointAt < 262144)))) {
                            sb2.append(' ');
                        }
                    }
                    i10 += Character.charCount(codePointAt);
                }
                String sb3 = sb2.toString();
                s8.j.e("toString(...)", sb3);
                return sb3;
            }
        }
        return str;
    }

    public static boolean c(int i10) {
        byte type = (byte) Character.getType(i10);
        if (type == 1 || type == 2 || type == 3 || type == 4 || type == 5 || type == 6 || type == 7 || type == 8 || type == 9 || type == 10 || type == 11) {
            return true;
        }
        return false;
    }

    public static boolean d(String str) {
        s8.j.f("s", str);
        int i10 = 0;
        while (i10 < str.length()) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt > 591 && ((7680 > codePointAt || codePointAt >= 7936) && Character.isAlphabetic(codePointAt))) {
                return false;
            }
            i10 += Character.charCount(codePointAt);
        }
        return true;
    }
}
