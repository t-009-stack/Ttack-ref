package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class he implements je {

    /* renamed from: a, reason: collision with root package name */
    public final y7.u f1726a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1727b;

    public he(String str, y7.u uVar) {
        s8.j.f("title", str);
        this.f1726a = uVar;
        this.f1727b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he)) {
            return false;
        }
        he heVar = (he) obj;
        if (s8.j.b(this.f1726a, heVar.f1726a) && s8.j.b(this.f1727b, heVar.f1727b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1727b.hashCode() + (this.f1726a.hashCode() * 31);
    }

    public final String toString() {
        return "Point(point=" + this.f1726a + ", title=" + this.f1727b + ")";
    }
}
