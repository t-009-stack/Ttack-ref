package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c9 {

    /* renamed from: a, reason: collision with root package name */
    public final double f1512a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1513b;

    /* renamed from: c, reason: collision with root package name */
    public final double f1514c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1515d;

    public c9(double d10, double d11, double d12, double d13) {
        this.f1512a = d10;
        this.f1513b = d11;
        this.f1514c = d12;
        this.f1515d = d13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) obj;
        if (Double.compare(this.f1512a, c9Var.f1512a) == 0 && Double.compare(this.f1513b, c9Var.f1513b) == 0 && Double.compare(this.f1514c, c9Var.f1514c) == 0 && Double.compare(this.f1515d, c9Var.f1515d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f1515d) + ((Double.hashCode(this.f1514c) + ((Double.hashCode(this.f1513b) + (Double.hashCode(this.f1512a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Free(x=" + this.f1512a + ", y=" + this.f1513b + ", w=" + this.f1514c + ", h=" + this.f1515d + ")";
    }
}
