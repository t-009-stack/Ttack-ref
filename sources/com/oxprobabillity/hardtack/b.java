package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f1460a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1461b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1462c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1463d;
    public final r8.a e;

    public /* synthetic */ b(String str, String str2, boolean z3, r8.a aVar, int i10) {
        this(str, str2, (i10 & 4) != 0 ? false : z3, true, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (s8.j.b(this.f1460a, bVar.f1460a) && s8.j.b(this.f1461b, bVar.f1461b) && this.f1462c == bVar.f1462c && this.f1463d == bVar.f1463d && s8.j.b(this.e, bVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f1460a.hashCode() * 31;
        String str = this.f1461b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.e.hashCode() + a1.a.f(a1.a.f((hashCode2 + hashCode) * 31, 31, this.f1462c), 31, this.f1463d);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Act(text=", this.f1460a, ", icon=", this.f1461b, ", danger=");
        e.append(this.f1462c);
        e.append(", enabled=");
        e.append(this.f1463d);
        e.append(", f=");
        e.append(this.e);
        e.append(")");
        return e.toString();
    }

    public b(String str, String str2, boolean z3, boolean z10, r8.a aVar) {
        s8.j.f("text", str);
        s8.j.f("f", aVar);
        this.f1460a = str;
        this.f1461b = str2;
        this.f1462c = z3;
        this.f1463d = z10;
        this.e = aVar;
    }
}
