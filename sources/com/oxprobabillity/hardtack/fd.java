package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class fd {

    /* renamed from: a, reason: collision with root package name */
    public final List f1626a;

    /* renamed from: b, reason: collision with root package name */
    public final List f1627b;

    /* renamed from: c, reason: collision with root package name */
    public final y7.u f1628c;

    /* renamed from: d, reason: collision with root package name */
    public final y7.c2 f1629d;
    public final bg e;

    public fd(List list, List list2, y7.u uVar, y7.c2 c2Var, bg bgVar) {
        s8.j.f("places", list);
        s8.j.f("pins", list2);
        this.f1626a = list;
        this.f1627b = list2;
        this.f1628c = uVar;
        this.f1629d = c2Var;
        this.e = bgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd)) {
            return false;
        }
        fd fdVar = (fd) obj;
        if (s8.j.b(this.f1626a, fdVar.f1626a) && s8.j.b(this.f1627b, fdVar.f1627b) && s8.j.b(this.f1628c, fdVar.f1628c) && s8.j.b(this.f1629d, fdVar.f1629d) && this.e == fdVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.f1627b.hashCode() + (this.f1626a.hashCode() * 31)) * 31;
        int i10 = 0;
        y7.u uVar = this.f1628c;
        if (uVar == null) {
            hashCode = 0;
        } else {
            hashCode = uVar.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        y7.c2 c2Var = this.f1629d;
        if (c2Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = c2Var.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        bg bgVar = this.e;
        if (bgVar != null) {
            i10 = bgVar.hashCode();
        }
        return i12 + i10;
    }

    public final String toString() {
        return "Drawn(places=" + this.f1626a + ", pins=" + this.f1627b + ", selection=" + this.f1628c + ", route=" + this.f1629d + ", near=" + this.e + ")";
    }
}
