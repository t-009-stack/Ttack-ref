package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a9 {

    /* renamed from: a, reason: collision with root package name */
    public final long f1442a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1443b;

    public a9(double d10, long j7) {
        this.f1442a = j7;
        this.f1443b = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9)) {
            return false;
        }
        a9 a9Var = (a9) obj;
        if (f3.s.c(this.f1442a, a9Var.f1442a) && Double.compare(this.f1443b, a9Var.f1443b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Double.hashCode(this.f1443b) + (Long.hashCode(this.f1442a) * 31);
    }

    public final String toString() {
        return "Fill(color=" + f3.s.i(this.f1442a) + ", share=" + this.f1443b + ")";
    }
}
