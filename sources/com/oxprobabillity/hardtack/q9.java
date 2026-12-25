package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q9 {
    public static final p9 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f2061a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2062b;

    public /* synthetic */ q9(int i10, String str, String str2) {
        if (3 != (i10 & 3)) {
            q9.q0.f(i10, 3, o9.f1988a.d());
            throw null;
        }
        this.f2061a = str;
        this.f2062b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9)) {
            return false;
        }
        q9 q9Var = (q9) obj;
        if (s8.j.b(this.f2061a, q9Var.f2061a) && s8.j.b(this.f2062b, q9Var.f2062b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2062b.hashCode() + (this.f2061a.hashCode() * 31);
    }

    public final String toString() {
        return s.y.d("Source(name=", this.f2061a, ", url=", this.f2062b, ")");
    }

    public q9(String str, String str2) {
        s8.j.f("name", str);
        s8.j.f("url", str2);
        this.f2061a = str;
        this.f2062b = str2;
    }
}
