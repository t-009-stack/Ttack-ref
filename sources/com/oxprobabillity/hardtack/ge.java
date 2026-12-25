package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ge implements je {

    /* renamed from: a, reason: collision with root package name */
    public final bg f1668a;

    public ge(bg bgVar) {
        s8.j.f("what", bgVar);
        this.f1668a = bgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ge) && this.f1668a == ((ge) obj).f1668a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1668a.hashCode();
    }

    public final String toString() {
        return "Near(what=" + this.f1668a + ")";
    }
}
