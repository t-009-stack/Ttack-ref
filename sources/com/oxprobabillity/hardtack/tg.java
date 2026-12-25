package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class tg implements lh {

    /* renamed from: a, reason: collision with root package name */
    public final String f2219a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2220b;

    public tg(String str, String str2) {
        s8.j.f("id", str);
        this.f2219a = str;
        this.f2220b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg)) {
            return false;
        }
        tg tgVar = (tg) obj;
        if (s8.j.b(this.f2219a, tgVar.f2219a) && s8.j.b(this.f2220b, tgVar.f2220b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2220b.hashCode() + (this.f2219a.hashCode() * 31);
    }

    public final String toString() {
        return s.y.d("Folder(id=", this.f2219a, ", path=", this.f2220b, ")");
    }
}
