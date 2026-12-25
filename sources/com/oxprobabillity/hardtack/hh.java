package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class hh implements lh {

    /* renamed from: a, reason: collision with root package name */
    public final String f1737a;

    public hh(String str) {
        this.f1737a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hh) && s8.j.b(this.f1737a, ((hh) obj).f1737a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1737a.hashCode();
    }

    public final String toString() {
        return e2.a.t("ShelfPage(id=", this.f1737a, ")");
    }
}
