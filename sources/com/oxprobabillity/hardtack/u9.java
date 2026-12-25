package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u9 {
    public static final t9 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f2232a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2233b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2234c;

    public /* synthetic */ u9(int i10, String str, String str2, String str3) {
        if (7 == (i10 & 7)) {
            this.f2232a = str;
            this.f2233b = str2;
            this.f2234c = str3;
            return;
        }
        q9.q0.f(i10, 7, s9.f2173a.d());
        throw null;
    }

    public final String a() {
        hb hbVar = hb.P;
        return e9.F1(this.f2233b, new Object[0], null, null, 12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9)) {
            return false;
        }
        u9 u9Var = (u9) obj;
        if (s8.j.b(this.f2232a, u9Var.f2232a) && s8.j.b(this.f2233b, u9Var.f2233b) && s8.j.b(this.f2234c, u9Var.f2234c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2234c.hashCode() + a1.a.e(this.f2232a.hashCode() * 31, 31, this.f2233b);
    }

    public final String toString() {
        return a1.a.p(s.y.e("GuideCategory(id=", this.f2232a, ", titleKey=", this.f2233b, ", symbol="), this.f2234c, ")");
    }
}
