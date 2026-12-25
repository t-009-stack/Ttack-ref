package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ok {
    public static final nk Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f2015a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2016b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2017c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2018d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2019f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2020g;

    public /* synthetic */ ok(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (15 != (i10 & 15)) {
            q9.q0.f(i10, 15, mk.f1939a.d());
            throw null;
        }
        this.f2015a = str;
        this.f2016b = str2;
        this.f2017c = str3;
        this.f2018d = str4;
        if ((i10 & 16) == 0) {
            this.e = BuildConfig.FLAVOR;
        } else {
            this.e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f2019f = BuildConfig.FLAVOR;
        } else {
            this.f2019f = str6;
        }
        if ((i10 & 64) == 0) {
            this.f2020g = "1.2.1 (6) Android";
        } else {
            this.f2020g = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ok)) {
            return false;
        }
        ok okVar = (ok) obj;
        if (s8.j.b(this.f2015a, okVar.f2015a) && s8.j.b(this.f2016b, okVar.f2016b) && s8.j.b(this.f2017c, okVar.f2017c) && s8.j.b(this.f2018d, okVar.f2018d) && s8.j.b(this.e, okVar.e) && s8.j.b(this.f2019f, okVar.f2019f) && s8.j.b(this.f2020g, okVar.f2020g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2020g.hashCode() + a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(this.f2015a.hashCode() * 31, 31, this.f2016b), 31, this.f2017c), 31, this.f2018d), 31, this.e), 31, this.f2019f);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Report(id=", this.f2015a, ", kind=", this.f2016b, ", reason=");
        a1.a.x(e, this.f2017c, ", text=", this.f2018d, ", question=");
        a1.a.x(e, this.e, ", model=", this.f2019f, ", app=");
        return a1.a.p(e, this.f2020g, ")");
    }

    public ok(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        s8.j.f("id", str);
        s8.j.f("kind", str2);
        s8.j.f("text", str4);
        s8.j.f("question", str5);
        s8.j.f("model", str6);
        s8.j.f("app", str7);
        this.f2015a = str;
        this.f2016b = str2;
        this.f2017c = str3;
        this.f2018d = str4;
        this.e = str5;
        this.f2019f = str6;
        this.f2020g = str7;
    }

    public /* synthetic */ ok(int i10, String str, String str2, String str3, String str4, String str5) {
        this(str, str2, BuildConfig.FLAVOR, str3, (i10 & 16) != 0 ? BuildConfig.FLAVOR : str4, (i10 & 32) != 0 ? BuildConfig.FLAVOR : str5, "1.2.1 (6) Android");
    }
}
