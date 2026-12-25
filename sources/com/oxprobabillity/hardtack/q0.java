package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 {
    public static final p0 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f2051a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2052b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2053c;

    public /* synthetic */ q0(int i10, String str, String str2, long j7) {
        if (7 != (i10 & 7)) {
            q9.q0.f(i10, 7, o0.f1974a.d());
            throw null;
        }
        this.f2051a = str;
        this.f2052b = str2;
        this.f2053c = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        if (s8.j.b(this.f2051a, q0Var.f2051a) && s8.j.b(this.f2052b, q0Var.f2052b) && this.f2053c == q0Var.f2053c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2053c) + a1.a.e(this.f2051a.hashCode() * 31, 31, this.f2052b);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Note(name=", this.f2051a, ", text=", this.f2052b, ", date=");
        e.append(this.f2053c);
        e.append(")");
        return e.toString();
    }

    public q0(long j7, String str, String str2) {
        s8.j.f("name", str);
        this.f2051a = str;
        this.f2052b = str2;
        this.f2053c = j7;
    }
}
