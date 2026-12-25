package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p8 {
    public static final o8 Companion = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static final c8.g[] f2036f = {null, null, null, z.c.H(c8.h.P, new i3(23)), null};

    /* renamed from: a, reason: collision with root package name */
    public final String f2037a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2038b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2039c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2040d;
    public final String e;

    public /* synthetic */ p8(int i10, String str, String str2, String str3, List list, String str4) {
        if (2 != (i10 & 2)) {
            q9.q0.f(i10, 2, n8.f1945a.d());
            throw null;
        }
        if ((i10 & 1) == 0) {
            str = UUID.randomUUID().toString();
            s8.j.e("toString(...)", str);
        }
        this.f2037a = str;
        this.f2038b = str2;
        if ((i10 & 4) == 0) {
            this.f2039c = BuildConfig.FLAVOR;
        } else {
            this.f2039c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f2040d = d8.v.P;
        } else {
            this.f2040d = list;
        }
        if ((i10 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
    }

    public static p8 a(p8 p8Var, String str, List list, String str2, int i10) {
        String str3 = p8Var.f2037a;
        String str4 = p8Var.f2038b;
        if ((i10 & 4) != 0) {
            str = p8Var.f2039c;
        }
        String str5 = str;
        if ((i10 & 8) != 0) {
            list = p8Var.f2040d;
        }
        List list2 = list;
        if ((i10 & 16) != 0) {
            str2 = p8Var.e;
        }
        p8Var.getClass();
        s8.j.f("id", str3);
        s8.j.f("question", str4);
        s8.j.f("answer", str5);
        s8.j.f("passages", list2);
        return new p8(str3, str4, str5, list2, str2);
    }

    public final String b() {
        return this.f2039c;
    }

    public final List c() {
        return this.f2040d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p8)) {
            return false;
        }
        p8 p8Var = (p8) obj;
        if (s8.j.b(this.f2037a, p8Var.f2037a) && s8.j.b(this.f2038b, p8Var.f2038b) && s8.j.b(this.f2039c, p8Var.f2039c) && s8.j.b(this.f2040d, p8Var.f2040d) && s8.j.b(this.e, p8Var.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f2040d.hashCode() + a1.a.e(a1.a.e(this.f2037a.hashCode() * 31, 31, this.f2038b), 31, this.f2039c)) * 31;
        String str = this.e;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        StringBuilder e = s.y.e("Exchange(id=", this.f2037a, ", question=", this.f2038b, ", answer=");
        e.append(this.f2039c);
        e.append(", passages=");
        e.append(this.f2040d);
        e.append(", failed=");
        return a1.a.p(e, this.e, ")");
    }

    public p8(String str, String str2, String str3, List list, String str4) {
        s8.j.f("question", str2);
        s8.j.f("passages", list);
        this.f2037a = str;
        this.f2038b = str2;
        this.f2039c = str3;
        this.f2040d = list;
        this.e = str4;
    }
}
