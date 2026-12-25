package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 {
    public static final e1 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f1610a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1611b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1612c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1613d;
    public final long e;

    public /* synthetic */ f1(int i10, String str, String str2, String str3, String str4, long j7) {
        if (15 != (i10 & 15)) {
            q9.q0.f(i10, 15, d1.f1552a.d());
            throw null;
        }
        this.f1610a = str;
        this.f1611b = str2;
        this.f1612c = str3;
        this.f1613d = str4;
        if ((i10 & 16) == 0) {
            this.e = System.currentTimeMillis();
        } else {
            this.e = j7;
        }
    }

    public final String a() {
        return e2.a.j(this.f1610a, "|", this.f1611b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        if (s8.j.b(this.f1610a, f1Var.f1610a) && s8.j.b(this.f1611b, f1Var.f1611b) && s8.j.b(this.f1612c, f1Var.f1612c) && s8.j.b(this.f1613d, f1Var.f1613d) && this.e == f1Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + a1.a.e(a1.a.e(a1.a.e(this.f1610a.hashCode() * 31, 31, this.f1611b), 31, this.f1612c), 31, this.f1613d);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Bookmark(module=", this.f1610a, ", path=", this.f1611b, ", title=");
        a1.a.x(e, this.f1612c, ", book=", this.f1613d, ", date=");
        e.append(this.e);
        e.append(")");
        return e.toString();
    }

    public f1(String str, String str2, String str3, String str4) {
        long currentTimeMillis = System.currentTimeMillis();
        s8.j.f("module", str);
        s8.j.f("path", str2);
        s8.j.f("title", str3);
        s8.j.f("book", str4);
        this.f1610a = str;
        this.f1611b = str2;
        this.f1612c = str3;
        this.f1613d = str4;
        this.e = currentTimeMillis;
    }
}
