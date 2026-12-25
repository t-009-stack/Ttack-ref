package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class cp {

    /* renamed from: a, reason: collision with root package name */
    public final double f1546a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1547b;

    /* renamed from: c, reason: collision with root package name */
    public final double f1548c;

    public cp(double d10, double d11, double d12) {
        this.f1546a = d10;
        this.f1547b = d11;
        this.f1548c = d12;
    }

    public final cp a(cp cpVar) {
        double d10 = cpVar.f1548c;
        double d11 = this.f1547b;
        double d12 = cpVar.f1547b;
        double d13 = this.f1548c;
        double d14 = (d11 * d10) - (d13 * d12);
        double d15 = cpVar.f1546a;
        double d16 = this.f1546a;
        return new cp(d14, (d13 * d15) - (d10 * d16), (d16 * d12) - (d11 * d15));
    }

    public final double b(cp cpVar) {
        s8.j.f("o", cpVar);
        return (this.f1548c * cpVar.f1548c) + (this.f1547b * cpVar.f1547b) + (this.f1546a * cpVar.f1546a);
    }

    public final cp c(cp cpVar) {
        return new cp(this.f1546a - cpVar.f1546a, this.f1547b - cpVar.f1547b, this.f1548c - cpVar.f1548c);
    }

    public final cp d(cp cpVar) {
        s8.j.f("o", cpVar);
        return new cp(this.f1546a + cpVar.f1546a, this.f1547b + cpVar.f1547b, this.f1548c + cpVar.f1548c);
    }

    public final cp e(double d10) {
        return new cp(this.f1546a * d10, this.f1547b * d10, this.f1548c * d10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp)) {
            return false;
        }
        cp cpVar = (cp) obj;
        if (Double.compare(this.f1546a, cpVar.f1546a) == 0 && Double.compare(this.f1547b, cpVar.f1547b) == 0 && Double.compare(this.f1548c, cpVar.f1548c) == 0) {
            return true;
        }
        return false;
    }

    public final cp f() {
        return new cp(-this.f1546a, -this.f1547b, -this.f1548c);
    }

    public final cp g() {
        return e(1 / Math.sqrt(b(this)));
    }

    public final int hashCode() {
        return Double.hashCode(this.f1548c) + ((Double.hashCode(this.f1547b) + (Double.hashCode(this.f1546a) * 31)) * 31);
    }

    public final String toString() {
        return "V3(x=" + this.f1546a + ", y=" + this.f1547b + ", z=" + this.f1548c + ")";
    }
}
