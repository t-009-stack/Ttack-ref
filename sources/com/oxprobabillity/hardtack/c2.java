package com.oxprobabillity.hardtack;

import android.util.Base64;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c2 {
    public static final b2 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f1504a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1505b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1506c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1507d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f1508f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1509g;

    public /* synthetic */ c2(int i10, String str, String str2, String str3, long j7, boolean z3, boolean z10, boolean z11) {
        if (15 != (i10 & 15)) {
            q9.q0.f(i10, 15, a2.f1437a.d());
            throw null;
        }
        this.f1504a = str;
        this.f1505b = str2;
        this.f1506c = str3;
        this.f1507d = j7;
        if ((i10 & 16) == 0) {
            this.e = false;
        } else {
            this.e = z3;
        }
        if ((i10 & 32) == 0) {
            this.f1508f = false;
        } else {
            this.f1508f = z10;
        }
        if ((i10 & 64) == 0) {
            this.f1509g = false;
        } else {
            this.f1509g = z11;
        }
    }

    public static c2 a(c2 c2Var, String str, String str2, long j7, boolean z3, boolean z10, int i10) {
        boolean z11;
        String str3 = c2Var.f1504a;
        if ((i10 & 2) != 0) {
            str = c2Var.f1505b;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            str2 = c2Var.f1506c;
        }
        String str5 = str2;
        if ((i10 & 8) != 0) {
            j7 = c2Var.f1507d;
        }
        long j9 = j7;
        if ((i10 & 16) != 0) {
            z3 = c2Var.e;
        }
        boolean z12 = z3;
        if ((i10 & 32) != 0) {
            z10 = c2Var.f1508f;
        }
        boolean z13 = z10;
        if ((i10 & 64) != 0) {
            z11 = c2Var.f1509g;
        } else {
            z11 = true;
        }
        boolean z14 = z11;
        c2Var.getClass();
        s8.j.f("id", str3);
        s8.j.f("name", str4);
        s8.j.f("card", str5);
        return new c2(str3, str4, str5, j9, z12, z13, z14);
    }

    public final a8.c b() {
        byte[] bArr = a8.c.f159g;
        byte[] decode = Base64.decode(this.f1506c, 2);
        s8.j.e("decode(...)", decode);
        return ca.k.d(decode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        if (s8.j.b(this.f1504a, c2Var.f1504a) && s8.j.b(this.f1505b, c2Var.f1505b) && s8.j.b(this.f1506c, c2Var.f1506c) && this.f1507d == c2Var.f1507d && this.e == c2Var.e && this.f1508f == c2Var.f1508f && this.f1509g == c2Var.f1509g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1509g) + a1.a.f(a1.a.f(a1.a.g(this.f1507d, a1.a.e(a1.a.e(this.f1504a.hashCode() * 31, 31, this.f1505b), 31, this.f1506c), 31), 31, this.e), 31, this.f1508f);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Person(id=", this.f1504a, ", name=", this.f1505b, ", card=");
        e.append(this.f1506c);
        e.append(", seen=");
        e.append(this.f1507d);
        e.append(", verified=");
        e.append(this.e);
        e.append(", blocked=");
        e.append(this.f1508f);
        e.append(", added=");
        e.append(this.f1509g);
        e.append(")");
        return e.toString();
    }

    public c2(String str, String str2, String str3, long j7, boolean z3, boolean z10, boolean z11) {
        s8.j.f("id", str);
        this.f1504a = str;
        this.f1505b = str2;
        this.f1506c = str3;
        this.f1507d = j7;
        this.e = z3;
        this.f1508f = z10;
        this.f1509g = z11;
    }
}
