package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r9 {
    public static final k9 Companion = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static final c8.g[] f2095k;

    /* renamed from: a, reason: collision with root package name */
    public final String f2096a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2097b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2098c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2099d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2100f;

    /* renamed from: g, reason: collision with root package name */
    public final List f2101g;

    /* renamed from: h, reason: collision with root package name */
    public final List f2102h;

    /* renamed from: i, reason: collision with root package name */
    public final List f2103i;

    /* renamed from: j, reason: collision with root package name */
    public final List f2104j;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.k9, java.lang.Object] */
    static {
        c8.h hVar = c8.h.P;
        f2095k = new c8.g[]{null, null, null, null, null, null, z.c.H(hVar, new i3(26)), z.c.H(hVar, new i3(27)), z.c.H(hVar, new i3(28)), z.c.H(hVar, new i3(29))};
    }

    public /* synthetic */ r9(int i10, String str, String str2, String str3, String str4, boolean z3, String str5, List list, List list2, List list3, List list4) {
        if (143 != (i10 & 143)) {
            q9.q0.f(i10, 143, f9.f1625a.d());
            throw null;
        }
        this.f2096a = str;
        this.f2097b = str2;
        this.f2098c = str3;
        this.f2099d = str4;
        if ((i10 & 16) == 0) {
            this.e = false;
        } else {
            this.e = z3;
        }
        if ((i10 & 32) == 0) {
            this.f2100f = null;
        } else {
            this.f2100f = str5;
        }
        int i11 = i10 & 64;
        d8.v vVar = d8.v.P;
        if (i11 == 0) {
            this.f2101g = vVar;
        } else {
            this.f2101g = list;
        }
        this.f2102h = list2;
        if ((i10 & 256) == 0) {
            this.f2103i = vVar;
        } else {
            this.f2103i = list3;
        }
        if ((i10 & 512) == 0) {
            this.f2104j = vVar;
        } else {
            this.f2104j = list4;
        }
    }

    public static final String a(String str) {
        hb hbVar = hb.P;
        return e9.F1(str, new Object[0], null, null, 12);
    }

    public final String b() {
        return d8.o.n0(this.f2102h, "\n", null, null, new s4(23), 30);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f2102h) {
            if (s8.j.b(((j9) obj).f1812a, "steps")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            d8.t.W(((j9) obj2).f1815d, arrayList2);
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9)) {
            return false;
        }
        r9 r9Var = (r9) obj;
        if (s8.j.b(this.f2096a, r9Var.f2096a) && s8.j.b(this.f2097b, r9Var.f2097b) && s8.j.b(this.f2098c, r9Var.f2098c) && s8.j.b(this.f2099d, r9Var.f2099d) && this.e == r9Var.e && s8.j.b(this.f2100f, r9Var.f2100f) && s8.j.b(this.f2101g, r9Var.f2101g) && s8.j.b(this.f2102h, r9Var.f2102h) && s8.j.b(this.f2103i, r9Var.f2103i) && s8.j.b(this.f2104j, r9Var.f2104j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int f10 = a1.a.f(a1.a.e(a1.a.e(a1.a.e(this.f2096a.hashCode() * 31, 31, this.f2097b), 31, this.f2098c), 31, this.f2099d), 31, this.e);
        String str = this.f2100f;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f2104j.hashCode() + ((this.f2103i.hashCode() + ((this.f2102h.hashCode() + ((this.f2101g.hashCode() + ((f10 + hashCode) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Guide(id=", this.f2096a, ", title=", this.f2097b, ", summary=");
        a1.a.x(e, this.f2098c, ", symbol=", this.f2099d, ", urgent=");
        e.append(this.e);
        e.append(", tool=");
        e.append(this.f2100f);
        e.append(", keywords=");
        e.append(this.f2101g);
        e.append(", blocks=");
        e.append(this.f2102h);
        e.append(", related=");
        e.append(this.f2103i);
        e.append(", sources=");
        e.append(this.f2104j);
        e.append(")");
        return e.toString();
    }

    public r9(String str, String str2, String str3, String str4, boolean z3, String str5, List list, List list2, List list3, List list4) {
        s8.j.f("id", str);
        s8.j.f("symbol", str4);
        s8.j.f("related", list3);
        this.f2096a = str;
        this.f2097b = str2;
        this.f2098c = str3;
        this.f2099d = str4;
        this.e = z3;
        this.f2100f = str5;
        this.f2101g = list;
        this.f2102h = list2;
        this.f2103i = list3;
        this.f2104j = list4;
    }
}
