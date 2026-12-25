package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class cf {

    /* renamed from: a, reason: collision with root package name */
    public final String f1518a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1519b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1520c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1521d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1522f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1523g;

    /* renamed from: h, reason: collision with root package name */
    public final String f1524h;

    /* renamed from: i, reason: collision with root package name */
    public final String f1525i;

    /* renamed from: j, reason: collision with root package name */
    public final String f1526j;

    /* renamed from: k, reason: collision with root package name */
    public final String f1527k;

    /* renamed from: l, reason: collision with root package name */
    public final String f1528l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1529m;

    /* renamed from: n, reason: collision with root package name */
    public final String f1530n;

    /* renamed from: o, reason: collision with root package name */
    public final String f1531o;

    /* renamed from: p, reason: collision with root package name */
    public final String f1532p;

    public cf(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        this.f1518a = str;
        this.f1519b = str2;
        this.f1520c = str3;
        this.f1521d = str4;
        this.e = str5;
        this.f1522f = str6;
        this.f1523g = str7;
        this.f1524h = str8;
        this.f1525i = str9;
        this.f1526j = str10;
        this.f1527k = str11;
        this.f1528l = str12;
        this.f1529m = str13;
        this.f1530n = str14;
        this.f1531o = str15;
        this.f1532p = str16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf)) {
            return false;
        }
        cf cfVar = (cf) obj;
        if (s8.j.b(this.f1518a, cfVar.f1518a) && s8.j.b(this.f1519b, cfVar.f1519b) && s8.j.b(this.f1520c, cfVar.f1520c) && s8.j.b(this.f1521d, cfVar.f1521d) && s8.j.b(this.e, cfVar.e) && s8.j.b(this.f1522f, cfVar.f1522f) && s8.j.b(this.f1523g, cfVar.f1523g) && s8.j.b(this.f1524h, cfVar.f1524h) && s8.j.b(this.f1525i, cfVar.f1525i) && s8.j.b(this.f1526j, cfVar.f1526j) && s8.j.b(this.f1527k, cfVar.f1527k) && s8.j.b(this.f1528l, cfVar.f1528l) && s8.j.b(this.f1529m, cfVar.f1529m) && s8.j.b(this.f1530n, cfVar.f1530n) && s8.j.b(this.f1531o, cfVar.f1531o) && s8.j.b(this.f1532p, cfVar.f1532p)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1532p.hashCode() + a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(this.f1518a.hashCode() * 31, 31, this.f1519b), 31, this.f1520c), 31, this.f1521d), 31, this.e), 31, this.f1522f), 31, this.f1523g), 31, this.f1524h), 31, this.f1525i), 31, this.f1526j), 31, this.f1527k), 31, this.f1528l), 31, this.f1529m), 31, this.f1530n), 31, this.f1531o);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Tint(bg=", this.f1518a, ", water=", this.f1519b, ", wood=");
        a1.a.x(e, this.f1520c, ", green=", this.f1521d, ", built=");
        a1.a.x(e, this.e, ", building=", this.f1522f, ", road=");
        a1.a.x(e, this.f1523g, ", main=", this.f1524h, ", motorway=");
        a1.a.x(e, this.f1525i, ", casing=", this.f1526j, ", path=");
        a1.a.x(e, this.f1527k, ", rail=", this.f1528l, ", border=");
        a1.a.x(e, this.f1529m, ", label=", this.f1530n, ", halo=");
        e.append(this.f1531o);
        e.append(", waterLabel=");
        e.append(this.f1532p);
        e.append(")");
        return e.toString();
    }
}
