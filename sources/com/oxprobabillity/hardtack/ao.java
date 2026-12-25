package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ao implements h2.j5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1458a;

    public ao(boolean z3) {
        this.f1458a = z3;
    }

    @Override // h2.j5
    public final boolean a(long j7) {
        if (!this.f1458a && j7 > System.currentTimeMillis() + 50400000) {
            return false;
        }
        return true;
    }
}
