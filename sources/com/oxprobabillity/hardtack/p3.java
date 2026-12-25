package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p3 {

    /* renamed from: a, reason: collision with root package name */
    public final np f2031a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f2032b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2033c;

    public p3(np npVar, Integer num, String str) {
        s8.j.f("entry", npVar);
        this.f2031a = npVar;
        this.f2032b = num;
        this.f2033c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        if (s8.j.b(this.f2031a, p3Var.f2031a) && s8.j.b(this.f2032b, p3Var.f2032b) && s8.j.b(this.f2033c, p3Var.f2033c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f2031a.hashCode() * 31;
        int i10 = 0;
        Integer num = this.f2032b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str = this.f2033c;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CodeHit(entry=");
        sb2.append(this.f2031a);
        sb2.append(", line=");
        sb2.append(this.f2032b);
        sb2.append(", preview=");
        return a1.a.p(sb2, this.f2033c, ")");
    }
}
