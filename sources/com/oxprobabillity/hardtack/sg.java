package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class sg implements lh {

    /* renamed from: a, reason: collision with root package name */
    public final String f2178a;

    public sg(String str) {
        s8.j.f("id", str);
        this.f2178a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof sg) && s8.j.b(this.f2178a, ((sg) obj).f2178a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2178a.hashCode();
    }

    public final String toString() {
        return e2.a.t("Document(id=", this.f2178a, ")");
    }
}
