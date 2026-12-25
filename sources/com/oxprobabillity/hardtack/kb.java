package com.oxprobabillity.hardtack;

import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class kb {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.o f1870a = z.c.I(new g9(14));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [c8.l] */
    public static String a(String str) {
        String str2;
        try {
            str2 = Locale.forLanguageTag(str).getISO3Language();
        } catch (Throwable th) {
            str2 = za.b.d(th);
        }
        if (!(str2 instanceof c8.l)) {
            str = str2;
        }
        return str;
    }

    public static String b(String str) {
        String str2;
        s8.j.f("code", str);
        if (str.length() == 2 || (str2 = (String) ((Map) f1870a.getValue()).get(str)) == null) {
            return str;
        }
        return str2;
    }
}
