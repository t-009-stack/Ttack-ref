package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class od {

    /* renamed from: a, reason: collision with root package name */
    public final y7.u f1989a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1990b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1991c;

    /* renamed from: d, reason: collision with root package name */
    public final ni f1992d;

    public od(y7.u uVar, String str, String str2, ni niVar) {
        s8.j.f("point", uVar);
        s8.j.f("title", str);
        this.f1989a = uVar;
        this.f1990b = str;
        this.f1991c = str2;
        this.f1992d = niVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od)) {
            return false;
        }
        od odVar = (od) obj;
        if (s8.j.b(this.f1989a, odVar.f1989a) && s8.j.b(this.f1990b, odVar.f1990b) && s8.j.b(this.f1991c, odVar.f1991c) && s8.j.b(this.f1992d, odVar.f1992d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int e = a1.a.e(this.f1989a.hashCode() * 31, 31, this.f1990b);
        int i10 = 0;
        String str = this.f1991c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (e + hashCode) * 31;
        ni niVar = this.f1992d;
        if (niVar != null) {
            i10 = niVar.hashCode();
        }
        return i11 + i10;
    }

    public final String toString() {
        return "Selection(point=" + this.f1989a + ", title=" + this.f1990b + ", detail=" + this.f1991c + ", pin=" + this.f1992d + ")";
    }
}
