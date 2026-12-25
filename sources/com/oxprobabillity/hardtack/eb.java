package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class eb {

    /* renamed from: a, reason: collision with root package name */
    public final String f1584a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1585b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1586c;

    public eb(String str, String str2, String str3) {
        this.f1584a = str;
        this.f1585b = str2;
        this.f1586c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb)) {
            return false;
        }
        eb ebVar = (eb) obj;
        if (s8.j.b(this.f1584a, ebVar.f1584a) && s8.j.b(this.f1585b, ebVar.f1585b) && s8.j.b(this.f1586c, ebVar.f1586c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1586c.hashCode() + a1.a.e(this.f1584a.hashCode() * 31, 31, this.f1585b);
    }

    public final String toString() {
        return a1.a.p(s.y.e("Option(code=", this.f1584a, ", name=", this.f1585b, ", english="), this.f1586c, ")");
    }
}
