package com.oxprobabillity.hardtack;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o1 implements Comparator {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    public /* synthetic */ o1(String str, int i10) {
        this.P = i10;
        this.Q = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                String f10 = h7.f(((s1) ((List) obj2).get(0)).f2162d);
                String str = this.Q;
                return f2.d.k(Boolean.valueOf(a9.u.R(f10, str, false)), Boolean.valueOf(a9.u.R(h7.f(((s1) ((List) obj).get(0)).f2162d), str, false)));
            default:
                String str2 = ((np) obj2).f1970a;
                String u02 = a9.n.u0(str2, '/', str2);
                Locale locale = Locale.ROOT;
                String lowerCase = u02.toLowerCase(locale);
                s8.j.e("toLowerCase(...)", lowerCase);
                String str3 = this.Q;
                Boolean valueOf = Boolean.valueOf(a9.u.R(lowerCase, str3, false));
                String str4 = ((np) obj).f1970a;
                String lowerCase2 = a9.n.u0(str4, '/', str4).toLowerCase(locale);
                s8.j.e("toLowerCase(...)", lowerCase2);
                return f2.d.k(valueOf, Boolean.valueOf(a9.u.R(lowerCase2, str3, false)));
        }
    }
}
