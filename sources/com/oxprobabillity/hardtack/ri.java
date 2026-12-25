package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ri {
    public static final qi Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f2141a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2142b;

    public /* synthetic */ ri(int i10, String str, String str2) {
        if (3 != (i10 & 3)) {
            q9.q0.f(i10, 3, pi.f2044a.d());
            throw null;
        }
        this.f2141a = str;
        this.f2142b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri)) {
            return false;
        }
        ri riVar = (ri) obj;
        if (s8.j.b(this.f2141a, riVar.f2141a) && s8.j.b(this.f2142b, riVar.f2142b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2142b.hashCode() + (this.f2141a.hashCode() * 31);
    }

    public final String toString() {
        return s.y.d("Rest(place=", this.f2141a, ", path=", this.f2142b, ")");
    }

    public ri(String str, String str2) {
        s8.j.f("place", str);
        s8.j.f("path", str2);
        this.f2141a = str;
        this.f2142b = str2;
    }
}
