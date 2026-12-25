package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class vj {

    /* renamed from: a, reason: collision with root package name */
    public final String f2308a;

    /* renamed from: b, reason: collision with root package name */
    public final List f2309b;

    public vj(String str, List list) {
        this.f2308a = str;
        this.f2309b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj)) {
            return false;
        }
        vj vjVar = (vj) obj;
        if (s8.j.b(this.f2308a, vjVar.f2308a) && s8.j.b(this.f2309b, vjVar.f2309b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2309b.hashCode() + (this.f2308a.hashCode() * 31);
    }

    public final String toString() {
        return "RepoGroup(titleKey=" + this.f2308a + ", picks=" + this.f2309b + ")";
    }
}
