package com.oxprobabillity.hardtack;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.speech.tts.TextToSpeech;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class nm {

    /* renamed from: c, reason: collision with root package name */
    public static mj f1963c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f1964d;

    /* renamed from: a, reason: collision with root package name */
    public static final nm f1961a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1962b = k2.s.x(Boolean.FALSE);
    public static final AudioAttributes e = new AudioAttributes.Builder().setUsage(12).setContentType(1).build();

    /* renamed from: f, reason: collision with root package name */
    public static final c8.o f1965f = z.c.I(new rj(15));

    /* renamed from: g, reason: collision with root package name */
    public static final c8.o f1966g = z.c.I(new rj(16));

    /* renamed from: h, reason: collision with root package name */
    public static final c8.o f1967h = z.c.I(new rj(17));

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f1968i = new HashMap();

    public static boolean a(String str) {
        Object d10;
        boolean z3;
        s8.j.f("language", str);
        if (!c()) {
            return false;
        }
        HashMap hashMap = f1968i;
        Object obj = hashMap.get(str);
        if (obj == null) {
            try {
                if (d().isLanguageAvailable(Locale.forLanguageTag(str)) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d10 = Boolean.valueOf(z3);
            } catch (Throwable th) {
                d10 = za.b.d(th);
            }
            Object obj2 = Boolean.FALSE;
            if (d10 instanceof c8.l) {
                d10 = obj2;
            }
            obj = (Boolean) d10;
            hashMap.put(str, obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return false;
        }
        return true;
    }

    public static String b() {
        List list = jb.f1817a;
        String str = jb.f().f1657a;
        switch (str.hashCode()) {
            case -372468770:
                if (!str.equals("zh-Hant")) {
                    return "en-US";
                }
                return "zh-TW";
            case 3121:
                if (str.equals("ar")) {
                    return "ar-SA";
                }
                return "en-US";
            case 3201:
                if (str.equals("de")) {
                    return "de-DE";
                }
                return "en-US";
            case 3246:
                if (str.equals("es")) {
                    if (jb.h().equals("ES")) {
                        return "es-ES";
                    }
                    return "es-MX";
                }
                return "en-US";
            case 3276:
                if (str.equals("fr")) {
                    return "fr-FR";
                }
                return "en-US";
            case 3329:
                if (str.equals("hi")) {
                    return "hi-IN";
                }
                return "en-US";
            case 3371:
                if (str.equals("it")) {
                    return "it-IT";
                }
                return "en-US";
            case 3383:
                if (str.equals("ja")) {
                    return "ja-JP";
                }
                return "en-US";
            case 3518:
                if (str.equals("nl")) {
                    return "nl-NL";
                }
                return "en-US";
            case 3580:
                if (str.equals("pl")) {
                    return "pl-PL";
                }
                return "en-US";
            case 3651:
                if (str.equals("ru")) {
                    return "ru-RU";
                }
                return "en-US";
            case 3710:
                if (str.equals("tr")) {
                    return "tr-TR";
                }
                return "en-US";
            case 106935481:
                if (str.equals("pt-BR")) {
                    return "pt-BR";
                }
                return "en-US";
            default:
                return "en-US";
        }
    }

    public static boolean c() {
        return ((Boolean) f1962b.getValue()).booleanValue();
    }

    public static TextToSpeech d() {
        return (TextToSpeech) f1967h.getValue();
    }

    public static void e(String str, String str2) {
        s8.j.f("text", str);
        s8.j.f("language", str2);
        mj mjVar = new mj(str2, str, 1);
        d();
        if (c()) {
            mjVar.a();
        } else if (!f1964d) {
            f1963c = mjVar;
        }
    }

    public static void f() {
        f1963c = null;
        if (c()) {
            d().stop();
            ((AudioManager) f1965f.getValue()).abandonAudioFocusRequest((AudioFocusRequest) f1966g.getValue());
        }
    }
}
