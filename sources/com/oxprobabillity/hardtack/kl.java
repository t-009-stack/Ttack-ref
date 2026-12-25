package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class kl implements pl {

    /* renamed from: a, reason: collision with root package name */
    public final int f1883a;

    public kl(int i10) {
        this.f1883a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof kl) && this.f1883a == ((kl) obj).f1883a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1883a);
    }

    public final String toString() {
        return e2.a.h(this.f1883a, "Figure(i=", ")");
    }
}
