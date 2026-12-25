package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class aj {
    public static final zi Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final long f1453a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1454b;

    public aj(double d10, long j7) {
        this.f1453a = j7;
        this.f1454b = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj)) {
            return false;
        }
        aj ajVar = (aj) obj;
        if (this.f1453a == ajVar.f1453a && Double.compare(this.f1454b, ajVar.f1454b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f1454b) + (Long.hashCode(this.f1453a) * 31);
    }

    public final String toString() {
        return "Pressure(t=" + this.f1453a + ", hPa=" + this.f1454b + ")";
    }

    public /* synthetic */ aj(long j7, int i10, double d10) {
        if (3 != (i10 & 3)) {
            q9.q0.f(i10, 3, yi.f2407a.d());
            throw null;
        }
        this.f1453a = j7;
        this.f1454b = d10;
    }
}
