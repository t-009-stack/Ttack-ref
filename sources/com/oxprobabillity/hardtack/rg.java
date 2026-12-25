package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class rg implements lh {

    /* renamed from: a, reason: collision with root package name */
    public final String f2137a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2138b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f2139c;

    public rg(String str, String str2, Integer num) {
        s8.j.f("id", str);
        this.f2137a = str;
        this.f2138b = str2;
        this.f2139c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg)) {
            return false;
        }
        rg rgVar = (rg) obj;
        if (s8.j.b(this.f2137a, rgVar.f2137a) && s8.j.b(this.f2138b, rgVar.f2138b) && s8.j.b(this.f2139c, rgVar.f2139c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int e = a1.a.e(this.f2137a.hashCode() * 31, 31, this.f2138b);
        Integer num = this.f2139c;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return e + hashCode;
    }

    public final String toString() {
        StringBuilder e = s.y.e("CodeFile(id=", this.f2137a, ", path=", this.f2138b, ", line=");
        e.append(this.f2139c);
        e.append(")");
        return e.toString();
    }
}
