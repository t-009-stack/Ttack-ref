package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class fi {
    public static final ei Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f1648a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1649b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1650c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1651d;
    public final boolean e;

    public /* synthetic */ fi(int i10, String str, String str2, String str3, String str4, boolean z3) {
        if (15 == (i10 & 15)) {
            this.f1648a = str;
            this.f1649b = str2;
            this.f1650c = str3;
            this.f1651d = str4;
            if ((i10 & 16) == 0) {
                this.e = false;
                return;
            } else {
                this.e = z3;
                return;
            }
        }
        q9.q0.f(i10, 15, di.f1565a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi)) {
            return false;
        }
        fi fiVar = (fi) obj;
        if (s8.j.b(this.f1648a, fiVar.f1648a) && s8.j.b(this.f1649b, fiVar.f1649b) && s8.j.b(this.f1650c, fiVar.f1650c) && s8.j.b(this.f1651d, fiVar.f1651d) && this.e == fiVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + a1.a.e(a1.a.e(a1.a.e(this.f1648a.hashCode() * 31, 31, this.f1649b), 31, this.f1650c), 31, this.f1651d);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Language(code=", this.f1648a, ", name=", this.f1649b, ", native=");
        a1.a.x(e, this.f1650c, ", speech=", this.f1651d, ", rtl=");
        e.append(this.e);
        e.append(")");
        return e.toString();
    }
}
