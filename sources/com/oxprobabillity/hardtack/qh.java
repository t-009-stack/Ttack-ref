package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class qh {
    public static final ph Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final int f2068a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2069b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2070c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2071d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2072f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2073g;

    public /* synthetic */ qh(int i10, int i11, String str, String str2, String str3, String str4, String str5, String str6) {
        if (113 != (i10 & 113)) {
            q9.q0.f(i10, 113, oh.f2009a.d());
            throw null;
        }
        this.f2068a = i11;
        if ((i10 & 2) == 0) {
            this.f2069b = null;
        } else {
            this.f2069b = str;
        }
        if ((i10 & 4) == 0) {
            this.f2070c = null;
        } else {
            this.f2070c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f2071d = null;
        } else {
            this.f2071d = str3;
        }
        this.e = str4;
        this.f2072f = str5;
        this.f2073g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh)) {
            return false;
        }
        qh qhVar = (qh) obj;
        if (this.f2068a == qhVar.f2068a && s8.j.b(this.f2069b, qhVar.f2069b) && s8.j.b(this.f2070c, qhVar.f2070c) && s8.j.b(this.f2071d, qhVar.f2071d) && s8.j.b(this.e, qhVar.e) && s8.j.b(this.f2072f, qhVar.f2072f) && s8.j.b(this.f2073g, qhVar.f2073g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = Integer.hashCode(this.f2068a) * 31;
        int i10 = 0;
        String str = this.f2069b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        String str2 = this.f2070c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f2071d;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return this.f2073g.hashCode() + a1.a.e(a1.a.e((i12 + i10) * 31, 31, this.e), 31, this.f2072f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Passage(id=");
        sb2.append(this.f2068a);
        sb2.append(", guide=");
        sb2.append(this.f2069b);
        sb2.append(", module=");
        a1.a.x(sb2, this.f2070c, ", path=", this.f2071d, ", title=");
        a1.a.x(sb2, this.e, ", book=", this.f2072f, ", text=");
        return a1.a.p(sb2, this.f2073g, ")");
    }

    public qh(int i10, String str, String str2, String str3, String str4, String str5, String str6) {
        s8.j.f("title", str4);
        s8.j.f("book", str5);
        s8.j.f("text", str6);
        this.f2068a = i10;
        this.f2069b = str;
        this.f2070c = str2;
        this.f2071d = str3;
        this.e = str4;
        this.f2072f = str5;
        this.f2073g = str6;
    }

    public /* synthetic */ qh(String str, String str2, String str3, String str4, String str5, String str6, int i10) {
        this(0, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, str4, str5, str6);
    }
}
