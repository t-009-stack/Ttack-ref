package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s1 {
    public static final r1 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f2159a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2160b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2161c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2162d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2163f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2164g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2165h;

    /* renamed from: i, reason: collision with root package name */
    public final int f2166i;

    /* renamed from: j, reason: collision with root package name */
    public final String f2167j;

    /* renamed from: k, reason: collision with root package name */
    public final long f2168k;

    /* renamed from: l, reason: collision with root package name */
    public final String f2169l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2170m;

    public /* synthetic */ s1(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i11, String str9, long j7, String str10, String str11) {
        if ((i10 & 1) == 0) {
            this.f2159a = BuildConfig.FLAVOR;
        } else {
            this.f2159a = str;
        }
        if ((i10 & 2) == 0) {
            this.f2160b = BuildConfig.FLAVOR;
        } else {
            this.f2160b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f2161c = BuildConfig.FLAVOR;
        } else {
            this.f2161c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f2162d = BuildConfig.FLAVOR;
        } else {
            this.f2162d = str4;
        }
        if ((i10 & 16) == 0) {
            this.e = BuildConfig.FLAVOR;
        } else {
            this.e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f2163f = BuildConfig.FLAVOR;
        } else {
            this.f2163f = str6;
        }
        if ((i10 & 64) == 0) {
            this.f2164g = BuildConfig.FLAVOR;
        } else {
            this.f2164g = str7;
        }
        if ((i10 & 128) == 0) {
            this.f2165h = BuildConfig.FLAVOR;
        } else {
            this.f2165h = str8;
        }
        if ((i10 & 256) == 0) {
            this.f2166i = 0;
        } else {
            this.f2166i = i11;
        }
        if ((i10 & 512) == 0) {
            this.f2167j = BuildConfig.FLAVOR;
        } else {
            this.f2167j = str9;
        }
        if ((i10 & 1024) == 0) {
            this.f2168k = 0L;
        } else {
            this.f2168k = j7;
        }
        if ((i10 & 2048) == 0) {
            this.f2169l = BuildConfig.FLAVOR;
        } else {
            this.f2169l = str10;
        }
        this.f2170m = (i10 & 4096) == 0 ? null : str11;
    }

    public static s1 a(s1 s1Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, String str9, long j7, String str10, int i11) {
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        int i12;
        String str19;
        long j9;
        String str20;
        if ((i11 & 1) != 0) {
            str11 = s1Var.f2159a;
        } else {
            str11 = str;
        }
        if ((i11 & 2) != 0) {
            str12 = s1Var.f2160b;
        } else {
            str12 = str2;
        }
        if ((i11 & 4) != 0) {
            str13 = s1Var.f2161c;
        } else {
            str13 = str3;
        }
        if ((i11 & 8) != 0) {
            str14 = s1Var.f2162d;
        } else {
            str14 = str4;
        }
        if ((i11 & 16) != 0) {
            str15 = s1Var.e;
        } else {
            str15 = str5;
        }
        if ((i11 & 32) != 0) {
            str16 = s1Var.f2163f;
        } else {
            str16 = str6;
        }
        if ((i11 & 64) != 0) {
            str17 = s1Var.f2164g;
        } else {
            str17 = str7;
        }
        if ((i11 & 128) != 0) {
            str18 = s1Var.f2165h;
        } else {
            str18 = str8;
        }
        if ((i11 & 256) != 0) {
            i12 = s1Var.f2166i;
        } else {
            i12 = i10;
        }
        if ((i11 & 512) != 0) {
            str19 = s1Var.f2167j;
        } else {
            str19 = str9;
        }
        if ((i11 & 1024) != 0) {
            j9 = s1Var.f2168k;
        } else {
            j9 = j7;
        }
        if ((i11 & 2048) != 0) {
            str20 = s1Var.f2169l;
        } else {
            str20 = str10;
        }
        String str21 = s1Var.f2170m;
        s8.j.f("i", str11);
        s8.j.f("n", str12);
        s8.j.f("f", str13);
        s8.j.f("t", str14);
        s8.j.f("s", str15);
        s8.j.f("l", str16);
        s8.j.f("c", str17);
        s8.j.f("g", str18);
        s8.j.f("u", str19);
        s8.j.f("d", str20);
        return new s1(str11, str12, str13, str14, str15, str16, str17, str18, i12, str19, j9, str20, str21);
    }

    public final String b() {
        String str = this.f2161c;
        switch (str.hashCode()) {
            case 3154575:
                if (str.equals("full")) {
                    return "With pictures";
                }
                return "Complete";
            case 3344261:
                if (str.equals("maxi")) {
                    return "With pictures";
                }
                return "Complete";
            case 3351639:
                if (str.equals("mini")) {
                    return "Summaries";
                }
                return "Complete";
            case 105005097:
                if (str.equals("nopic")) {
                    return "Text only";
                }
                return "Complete";
            default:
                return "Complete";
        }
    }

    public final String c() {
        return "zim:" + this.f2160b + ":" + this.f2161c;
    }

    public final ArrayList d() {
        List q02 = a9.n.q0(this.f2163f, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : q02) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean e() {
        return a9.u.R(this.f2167j, "http", false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        if (s8.j.b(this.f2159a, s1Var.f2159a) && s8.j.b(this.f2160b, s1Var.f2160b) && s8.j.b(this.f2161c, s1Var.f2161c) && s8.j.b(this.f2162d, s1Var.f2162d) && s8.j.b(this.e, s1Var.e) && s8.j.b(this.f2163f, s1Var.f2163f) && s8.j.b(this.f2164g, s1Var.f2164g) && s8.j.b(this.f2165h, s1Var.f2165h) && this.f2166i == s1Var.f2166i && s8.j.b(this.f2167j, s1Var.f2167j) && this.f2168k == s1Var.f2168k && s8.j.b(this.f2169l, s1Var.f2169l) && s8.j.b(this.f2170m, s1Var.f2170m)) {
            return true;
        }
        return false;
    }

    public final String f() {
        boolean e = e();
        String str = this.f2167j;
        if (e) {
            return str;
        }
        return a1.a.m("https://lb.download.kiwix.org/zim/", str);
    }

    public final int hashCode() {
        int hashCode;
        int e = a1.a.e(a1.a.g(this.f2168k, a1.a.e(a1.a.c(this.f2166i, a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(this.f2159a.hashCode() * 31, 31, this.f2160b), 31, this.f2161c), 31, this.f2162d), 31, this.e), 31, this.f2163f), 31, this.f2164g), 31, this.f2165h), 31), 31, this.f2167j), 31), 31, this.f2169l);
        String str = this.f2170m;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return e + hashCode;
    }

    public final String toString() {
        StringBuilder e = s.y.e("CatalogEntry(i=", this.f2159a, ", n=", this.f2160b, ", f=");
        a1.a.x(e, this.f2161c, ", t=", this.f2162d, ", s=");
        a1.a.x(e, this.e, ", l=", this.f2163f, ", c=");
        a1.a.x(e, this.f2164g, ", g=", this.f2165h, ", a=");
        e.append(this.f2166i);
        e.append(", u=");
        e.append(this.f2167j);
        e.append(", b=");
        e.append(this.f2168k);
        e.append(", d=");
        e.append(this.f2169l);
        e.append(", h=");
        e.append(this.f2170m);
        e.append(")");
        return e.toString();
    }

    public s1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, String str9, long j7, String str10, String str11) {
        s8.j.f("n", str2);
        s8.j.f("f", str3);
        this.f2159a = str;
        this.f2160b = str2;
        this.f2161c = str3;
        this.f2162d = str4;
        this.e = str5;
        this.f2163f = str6;
        this.f2164g = str7;
        this.f2165h = str8;
        this.f2166i = i10;
        this.f2167j = str9;
        this.f2168k = j7;
        this.f2169l = str10;
        this.f2170m = str11;
    }

    public /* synthetic */ s1(String str, String str2, int i10) {
        this(BuildConfig.FLAVOR, (i10 & 2) != 0 ? BuildConfig.FLAVOR : str, (i10 & 4) != 0 ? BuildConfig.FLAVOR : str2, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, 0, BuildConfig.FLAVOR, 0L, BuildConfig.FLAVOR, null);
    }
}
