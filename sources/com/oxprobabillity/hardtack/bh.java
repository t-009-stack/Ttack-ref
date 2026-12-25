package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class bh implements lh {

    /* renamed from: a, reason: collision with root package name */
    public final String f1490a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1491b;

    public bh(String str, String str2) {
        s8.j.f("module", str);
        this.f1490a = str;
        this.f1491b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh)) {
            return false;
        }
        bh bhVar = (bh) obj;
        if (s8.j.b(this.f1490a, bhVar.f1490a) && s8.j.b(this.f1491b, bhVar.f1491b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f1490a.hashCode() * 31;
        String str = this.f1491b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return s.y.d("Read(module=", this.f1490a, ", path=", this.f1491b, ")");
    }
}
