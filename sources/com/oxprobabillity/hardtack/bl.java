package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class bl {

    /* renamed from: a, reason: collision with root package name */
    public final cp f1496a;

    /* renamed from: b, reason: collision with root package name */
    public final cp f1497b;

    /* renamed from: c, reason: collision with root package name */
    public final cp f1498c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1499d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final double f1500f;

    public bl(cp cpVar, cp cpVar2, cp cpVar3, double d10, double d11, double d12) {
        s8.j.f("right", cpVar);
        s8.j.f("up", cpVar2);
        this.f1496a = cpVar;
        this.f1497b = cpVar2;
        this.f1498c = cpVar3;
        this.f1499d = d10;
        this.e = d11;
        this.f1500f = d12;
    }

    public static bl a(bl blVar, cp cpVar, cp cpVar2, cp cpVar3, double d10, double d11, double d12, int i10) {
        double d13;
        double d14;
        if ((i10 & 1) != 0) {
            cpVar = blVar.f1496a;
        }
        cp cpVar4 = cpVar;
        if ((i10 & 2) != 0) {
            cpVar2 = blVar.f1497b;
        }
        cp cpVar5 = cpVar2;
        if ((i10 & 4) != 0) {
            cpVar3 = blVar.f1498c;
        }
        cp cpVar6 = cpVar3;
        if ((i10 & 8) != 0) {
            d10 = blVar.f1499d;
        }
        double d15 = d10;
        if ((i10 & 16) != 0) {
            d13 = blVar.e;
        } else {
            d13 = d11;
        }
        if ((i10 & 32) != 0) {
            d14 = blVar.f1500f;
        } else {
            d14 = d12;
        }
        blVar.getClass();
        s8.j.f("right", cpVar4);
        s8.j.f("up", cpVar5);
        return new bl(cpVar4, cpVar5, cpVar6, d15, d13, d14);
    }

    public final cp b(double d10, double d11, double d12, double d13) {
        double c10 = c(d12, d13);
        double d14 = (d10 - (d12 * this.e)) / c10;
        double d15 = ((d13 * this.f1500f) - d11) / c10;
        double d16 = (d15 * d15) + (d14 * d14);
        double d17 = 4;
        double d18 = d17 + d16;
        double d19 = d17 / d18;
        return this.f1496a.e(d14 * d19).d(this.f1497b.e(d15 * d19)).d(this.f1498c.e((d17 - d16) / d18)).g();
    }

    public final double c(double d10, double d11) {
        double max = Math.max(d10, d11);
        double d12 = 2;
        return (max / d12) / (Math.tan((this.f1499d * 0.017453292519943295d) / 4) * d12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bl)) {
            return false;
        }
        bl blVar = (bl) obj;
        if (s8.j.b(this.f1496a, blVar.f1496a) && s8.j.b(this.f1497b, blVar.f1497b) && s8.j.b(this.f1498c, blVar.f1498c) && Double.compare(this.f1499d, blVar.f1499d) == 0 && Double.compare(this.e, blVar.e) == 0 && Double.compare(this.f1500f, blVar.f1500f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f1500f) + ((Double.hashCode(this.e) + ((Double.hashCode(this.f1499d) + ((this.f1498c.hashCode() + ((this.f1497b.hashCode() + (this.f1496a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SkyCamera(right=" + this.f1496a + ", up=" + this.f1497b + ", ahead=" + this.f1498c + ", fov=" + this.f1499d + ", midX=" + this.e + ", midY=" + this.f1500f + ")";
    }
}
