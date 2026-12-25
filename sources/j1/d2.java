package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d2 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f4955a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.j1 f4956b;

    public d2(w0 w0Var, String str) {
        this.f4955a = str;
        this.f4956b = k2.s.x(w0Var);
    }

    @Override // j1.e2
    public final int a(u4.c cVar) {
        return e().f5080b;
    }

    @Override // j1.e2
    public final int b(u4.c cVar) {
        return e().f5082d;
    }

    @Override // j1.e2
    public final int c(u4.c cVar, u4.m mVar) {
        return e().f5081c;
    }

    @Override // j1.e2
    public final int d(u4.c cVar, u4.m mVar) {
        return e().f5079a;
    }

    public final w0 e() {
        return (w0) this.f4956b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        return s8.j.b(e(), ((d2) obj).e());
    }

    public final void f(w0 w0Var) {
        this.f4956b.setValue(w0Var);
    }

    public final int hashCode() {
        return this.f4955a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4955a);
        sb2.append("(left=");
        sb2.append(e().f5079a);
        sb2.append(", top=");
        sb2.append(e().f5080b);
        sb2.append(", right=");
        sb2.append(e().f5081c);
        sb2.append(", bottom=");
        return a1.a.o(sb2, e().f5082d, ')');
    }
}
