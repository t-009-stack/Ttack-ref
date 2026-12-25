package com.oxprobabillity.hardtack;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g8 {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.o f1656a = z.c.I(new i3(22));

    public static List a() {
        Set<String> keySet = ((Map) f1656a.getValue()).keySet();
        ArrayList arrayList = new ArrayList(d8.p.T(keySet, 10));
        for (String str : keySet) {
            arrayList.add(new c8.j(str, b(str)));
        }
        List list = jb.f1817a;
        Collator collator = Collator.getInstance(jb.f().f1658b);
        s8.j.e("getInstance(...)", collator);
        return d8.o.A0(arrayList, new x0(collator, 2));
    }

    public static String b(String str) {
        s8.j.f("code", str);
        Locale build = new Locale.Builder().setRegion(str).build();
        List list = jb.f1817a;
        String displayCountry = build.getDisplayCountry(jb.f().f1658b);
        if (displayCountry.length() == 0) {
            return str;
        }
        return displayCountry;
    }
}
