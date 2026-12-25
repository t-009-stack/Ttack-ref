package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gd {

    /* renamed from: a, reason: collision with root package name */
    public final int f1664a;

    /* renamed from: b, reason: collision with root package name */
    public final mh f1665b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1666c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1667d;

    public gd(int i10, mh mhVar, boolean z3, boolean z10) {
        s8.j.f("look", mhVar);
        this.f1664a = i10;
        this.f1665b = mhVar;
        this.f1666c = z3;
        this.f1667d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) obj;
        if (this.f1664a == gdVar.f1664a && s8.j.b(this.f1665b, gdVar.f1665b) && this.f1666c == gdVar.f1666c && this.f1667d == gdVar.f1667d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1667d) + a1.a.f((this.f1665b.hashCode() + (Integer.hashCode(this.f1664a) * 31)) * 31, 31, this.f1666c);
    }

    public final String toString() {
        return "Key(revision=" + this.f1664a + ", look=" + this.f1665b + ", satellite=" + this.f1666c + ", world=" + this.f1667d + ")";
    }
}
