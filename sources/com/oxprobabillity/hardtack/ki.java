package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ki {

    /* renamed from: a, reason: collision with root package name */
    public final String f1879a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1880b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1881c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1882d;

    public ki(String str, String str2, String str3, String str4) {
        this.f1879a = str;
        this.f1880b = str2;
        this.f1881c = str3;
        this.f1882d = str4;
    }

    public final List a(String str) {
        s8.j.f("language", str);
        p1 p1Var = p1.f2026a;
        String b10 = kb.b(str);
        String str2 = this.f1879a;
        List a10 = p1.a(a9.u.P(str2, "{l}", b10));
        if (a10.isEmpty()) {
            return p1.a(a9.u.P(str2, "{l}", "en"));
        }
        return a10;
    }

    public final boolean b(String str) {
        List list;
        s8.j.f("language", str);
        s1 s1Var = (s1) d8.o.j0(a(str));
        if (s1Var != null) {
            list = s1Var.d();
        } else {
            list = null;
        }
        if (list == null) {
            list = d8.v.P;
        }
        if (!list.contains(str) && !list.equals(z.c.J("mul"))) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki)) {
            return false;
        }
        ki kiVar = (ki) obj;
        if (s8.j.b(this.f1879a, kiVar.f1879a) && s8.j.b(this.f1880b, kiVar.f1880b) && s8.j.b(this.f1881c, kiVar.f1881c) && s8.j.b(this.f1882d, kiVar.f1882d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1882d.hashCode() + a1.a.e(a1.a.e(this.f1879a.hashCode() * 31, 31, this.f1880b), 31, this.f1881c);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Pick(name=", this.f1879a, ", titleKey=", this.f1880b, ", symbol=");
        e.append(this.f1881c);
        e.append(", whyKey=");
        e.append(this.f1882d);
        e.append(")");
        return e.toString();
    }
}
