package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ol implements pl {

    /* renamed from: a, reason: collision with root package name */
    public final wi f2021a;

    public ol(wi wiVar) {
        s8.j.f("p", wiVar);
        this.f2021a = wiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ol) && this.f2021a == ((ol) obj).f2021a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2021a.hashCode();
    }

    public final String toString() {
        return "Wanderer(p=" + this.f2021a + ")";
    }
}
