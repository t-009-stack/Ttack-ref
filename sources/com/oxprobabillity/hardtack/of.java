package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class of {
    public static final nf Companion = new Object();

    /* renamed from: p, reason: collision with root package name */
    public static final c8.g[] f1993p = {null, z.c.H(c8.h.P, new pe(7)), null, null, null, null, null, null, null, null, null, null, null, null, null};

    /* renamed from: a, reason: collision with root package name */
    public final String f1994a;

    /* renamed from: b, reason: collision with root package name */
    public final lf f1995b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1996c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1997d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1998f;

    /* renamed from: g, reason: collision with root package name */
    public final long f1999g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2000h;

    /* renamed from: i, reason: collision with root package name */
    public final String f2001i;

    /* renamed from: j, reason: collision with root package name */
    public final String f2002j;

    /* renamed from: k, reason: collision with root package name */
    public final String f2003k;

    /* renamed from: l, reason: collision with root package name */
    public final String f2004l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2005m;

    /* renamed from: n, reason: collision with root package name */
    public final String f2006n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f2007o;

    public /* synthetic */ of(int i10, String str, lf lfVar, String str2, String str3, String str4, String str5, long j7, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z3) {
        if (511 != (i10 & 511)) {
            q9.q0.f(i10, 511, mf.f1918a.d());
            throw null;
        }
        this.f1994a = str;
        this.f1995b = lfVar;
        this.f1996c = str2;
        this.f1997d = str3;
        this.e = str4;
        this.f1998f = str5;
        this.f1999g = j7;
        this.f2000h = str6;
        this.f2001i = str7;
        if ((i10 & 512) == 0) {
            this.f2002j = null;
        } else {
            this.f2002j = str8;
        }
        if ((i10 & 1024) == 0) {
            this.f2003k = null;
        } else {
            this.f2003k = str9;
        }
        this.f2004l = (i10 & 2048) == 0 ? BuildConfig.FLAVOR : str10;
        if ((i10 & 4096) == 0) {
            this.f2005m = null;
        } else {
            this.f2005m = str11;
        }
        if ((i10 & 8192) == 0) {
            this.f2006n = null;
        } else {
            this.f2006n = str12;
        }
        this.f2007o = (i10 & 16384) == 0 ? false : z3;
    }

    public final String a() {
        String str = this.f2006n;
        if (str == null) {
            return null;
        }
        return e9.F1(str, new Object[0], null, null, 28);
    }

    public final String b() {
        return e9.F1(this.f1996c, new Object[0], null, null, 28);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of)) {
            return false;
        }
        of ofVar = (of) obj;
        if (s8.j.b(this.f1994a, ofVar.f1994a) && this.f1995b == ofVar.f1995b && s8.j.b(this.f1996c, ofVar.f1996c) && s8.j.b(this.f1997d, ofVar.f1997d) && s8.j.b(this.e, ofVar.e) && s8.j.b(this.f1998f, ofVar.f1998f) && this.f1999g == ofVar.f1999g && s8.j.b(this.f2000h, ofVar.f2000h) && s8.j.b(this.f2001i, ofVar.f2001i) && s8.j.b(this.f2002j, ofVar.f2002j) && s8.j.b(this.f2003k, ofVar.f2003k) && s8.j.b(this.f2004l, ofVar.f2004l) && s8.j.b(this.f2005m, ofVar.f2005m) && s8.j.b(this.f2006n, ofVar.f2006n) && this.f2007o == ofVar.f2007o) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int e = a1.a.e(a1.a.e(a1.a.g(this.f1999g, a1.a.e(a1.a.e(a1.a.e(a1.a.e((this.f1995b.hashCode() + (this.f1994a.hashCode() * 31)) * 31, 31, this.f1996c), 31, this.f1997d), 31, this.e), 31, this.f1998f), 31), 31, this.f2000h), 31, this.f2001i);
        int i10 = 0;
        String str = this.f2002j;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (e + hashCode) * 31;
        String str2 = this.f2003k;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int e10 = a1.a.e((i11 + hashCode2) * 31, 31, this.f2004l);
        String str3 = this.f2005m;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (e10 + hashCode3) * 31;
        String str4 = this.f2006n;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return Boolean.hashCode(this.f2007o) + ((i12 + i10) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ModuleSource(id=");
        sb2.append(this.f1994a);
        sb2.append(", kind=");
        sb2.append(this.f1995b);
        sb2.append(", titleKey=");
        a1.a.x(sb2, this.f1996c, ", summaryKey=", this.f1997d, ", symbol=");
        a1.a.x(sb2, this.e, ", url=", this.f1998f, ", bytes=");
        sb2.append(this.f1999g);
        sb2.append(", version=");
        sb2.append(this.f2000h);
        a1.a.x(sb2, ", fileName=", this.f2001i, ", checksumURL=", this.f2002j);
        a1.a.x(sb2, ", sha256=", this.f2003k, ", publisher=", this.f2004l);
        a1.a.x(sb2, ", license=", this.f2005m, ", edition=", this.f2006n);
        sb2.append(", isStreamed=");
        sb2.append(this.f2007o);
        sb2.append(")");
        return sb2.toString();
    }

    public of(String str, lf lfVar, String str2, String str3, String str4, String str5, long j7, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z3) {
        s8.j.f("id", str);
        s8.j.f("kind", lfVar);
        s8.j.f("titleKey", str2);
        s8.j.f("summaryKey", str3);
        s8.j.f("symbol", str4);
        s8.j.f("url", str5);
        s8.j.f("version", str6);
        s8.j.f("fileName", str7);
        s8.j.f("publisher", str10);
        this.f1994a = str;
        this.f1995b = lfVar;
        this.f1996c = str2;
        this.f1997d = str3;
        this.e = str4;
        this.f1998f = str5;
        this.f1999g = j7;
        this.f2000h = str6;
        this.f2001i = str7;
        this.f2002j = str8;
        this.f2003k = str9;
        this.f2004l = str10;
        this.f2005m = str11;
        this.f2006n = str12;
        this.f2007o = z3;
    }

    public /* synthetic */ of(String str, lf lfVar, String str2, String str3, String str4, String str5, long j7, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10) {
        this(str, lfVar, str2, str3, str4, str5, j7, str6, str7, (i10 & 512) != 0 ? null : str8, (i10 & 1024) != 0 ? null : str9, str10, (i10 & 4096) != 0 ? null : str11, (i10 & 8192) != 0 ? null : str12, (i10 & 16384) == 0);
    }
}
