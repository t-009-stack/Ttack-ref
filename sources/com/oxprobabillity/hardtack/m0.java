package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f1910a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1911b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1912c;

    /* renamed from: d, reason: collision with root package name */
    public final b8.y0 f1913d;
    public final String e;

    public m0(String str, String str2, String str3, b8.y0 y0Var) {
        char c10;
        s8.j.f("id", str);
        s8.j.f("title", str2);
        s8.j.f("summary", str3);
        this.f1910a = str;
        this.f1911b = str2;
        this.f1912c = str3;
        this.f1913d = y0Var;
        ArrayList arrayList = new ArrayList(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (Character.isLetterOrDigit(charAt) && charAt < 128) {
                c10 = Character.toLowerCase(charAt);
            } else {
                c10 = '-';
            }
            arrayList.add(Character.valueOf(c10));
        }
        this.e = e2.a.j(d8.o.n0(arrayList, BuildConfig.FLAVOR, null, null, null, 62), "-", Integer.toHexString(this.f1910a.hashCode()));
    }
}
