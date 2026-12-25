package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ml implements pl {

    /* renamed from: a, reason: collision with root package name */
    public final int f1940a;

    public ml(int i10) {
        this.f1940a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ml) && this.f1940a == ((ml) obj).f1940a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1940a);
    }

    public final String toString() {
        return e2.a.h(this.f1940a, "Star(i=", ")");
    }
}
