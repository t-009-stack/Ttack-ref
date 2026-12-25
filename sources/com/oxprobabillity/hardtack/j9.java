package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j9 {
    public static final i9 Companion = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static final c8.g[] f1811g;

    /* renamed from: a, reason: collision with root package name */
    public final String f1812a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1813b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1814c;

    /* renamed from: d, reason: collision with root package name */
    public final List f1815d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final List f1816f;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.oxprobabillity.hardtack.i9] */
    static {
        c8.h hVar = c8.h.P;
        f1811g = new c8.g[]{null, null, null, z.c.H(hVar, new g9(0)), z.c.H(hVar, new g9(1)), z.c.H(hVar, new g9(2))};
    }

    public /* synthetic */ j9(int i10, String str, String str2, String str3, List list, List list2, List list3) {
        if (1 != (i10 & 1)) {
            q9.q0.f(i10, 1, h9.f1723a.d());
            throw null;
        }
        this.f1812a = str;
        if ((i10 & 2) == 0) {
            this.f1813b = null;
        } else {
            this.f1813b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f1814c = null;
        } else {
            this.f1814c = str3;
        }
        int i11 = i10 & 8;
        d8.v vVar = d8.v.P;
        if (i11 == 0) {
            this.f1815d = vVar;
        } else {
            this.f1815d = list;
        }
        if ((i10 & 16) == 0) {
            this.e = vVar;
        } else {
            this.e = list2;
        }
        if ((i10 & 32) == 0) {
            this.f1816f = vVar;
        } else {
            this.f1816f = list3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9)) {
            return false;
        }
        j9 j9Var = (j9) obj;
        if (s8.j.b(this.f1812a, j9Var.f1812a) && s8.j.b(this.f1813b, j9Var.f1813b) && s8.j.b(this.f1814c, j9Var.f1814c) && s8.j.b(this.f1815d, j9Var.f1815d) && s8.j.b(this.e, j9Var.e) && s8.j.b(this.f1816f, j9Var.f1816f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f1812a.hashCode() * 31;
        int i10 = 0;
        String str = this.f1813b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.f1814c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return this.f1816f.hashCode() + ((this.e.hashCode() + ((this.f1815d.hashCode() + ((i11 + i10) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Block(type=", this.f1812a, ", title=", this.f1813b, ", text=");
        e.append(this.f1814c);
        e.append(", items=");
        e.append(this.f1815d);
        e.append(", columns=");
        e.append(this.e);
        e.append(", rows=");
        e.append(this.f1816f);
        e.append(")");
        return e.toString();
    }

    public j9(String str, String str2, String str3, List list, List list2, List list3) {
        s8.j.f("type", str);
        this.f1812a = str;
        this.f1813b = str2;
        this.f1814c = str3;
        this.f1815d = list;
        this.e = list2;
        this.f1816f = list3;
    }
}
