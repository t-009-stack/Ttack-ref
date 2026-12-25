package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f3 {
    public static final d3 Companion = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final c8.g[] f1618c = {z.c.H(c8.h.P, new b1.v1(24)), null};

    /* renamed from: a, reason: collision with root package name */
    public final e3 f1619a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1620b;

    public /* synthetic */ f3(int i10, e3 e3Var, String str) {
        if (3 != (i10 & 3)) {
            q9.q0.f(i10, 3, c3.f1510a.d());
            throw null;
        }
        this.f1619a = e3Var;
        this.f1620b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) obj;
        if (this.f1619a == f3Var.f1619a && s8.j.b(this.f1620b, f3Var.f1620b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1620b.hashCode() + (this.f1619a.hashCode() * 31);
    }

    public final String toString() {
        return "ChatTurn(role=" + this.f1619a + ", text=" + this.f1620b + ")";
    }

    public f3(e3 e3Var, String str) {
        s8.j.f("text", str);
        this.f1619a = e3Var;
        this.f1620b = str;
    }
}
