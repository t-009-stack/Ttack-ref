package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y8 {
    public static final x8 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f2395a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2396b;

    public /* synthetic */ y8(int i10, String str, boolean z3) {
        if (1 != (i10 & 1)) {
            q9.q0.f(i10, 1, w8.f2324a.d());
            throw null;
        }
        this.f2395a = str;
        if ((i10 & 2) == 0) {
            this.f2396b = false;
        } else {
            this.f2396b = z3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y8)) {
            return false;
        }
        y8 y8Var = (y8) obj;
        if (s8.j.b(this.f2395a, y8Var.f2395a) && this.f2396b == y8Var.f2396b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2396b) + (this.f2395a.hashCode() * 31);
    }

    public final String toString() {
        return "Task(text=" + this.f2395a + ", done=" + this.f2396b + ")";
    }

    public y8(String str, boolean z3) {
        s8.j.f("text", str);
        this.f2395a = str;
        this.f2396b = z3;
    }
}
