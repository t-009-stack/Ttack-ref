package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k7 {

    /* renamed from: a, reason: collision with root package name */
    public long f1865a;

    public k7(long j7) {
        this.f1865a = j7;
    }

    public double a() {
        long j7 = (this.f1865a * 6364136223846793005L) + 1442695040888963407L;
        this.f1865a = j7;
        long j9 = (j7 >>> 33) % 10000;
        return (j9 + (10000 & (((j9 ^ 10000) & ((-j9) | j9)) >> 63))) / 10000.0d;
    }
}
