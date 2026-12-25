package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f4932a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4933b;

    /* renamed from: c, reason: collision with root package name */
    public final k2.j1 f4934c = k2.s.x(e5.b.e);

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f4935d = k2.s.x(Boolean.TRUE);

    public b(int i10, String str) {
        this.f4932a = i10;
        this.f4933b = str;
    }

    @Override // j1.e2
    public final int a(u4.c cVar) {
        return e().f3068b;
    }

    @Override // j1.e2
    public final int b(u4.c cVar) {
        return e().f3070d;
    }

    @Override // j1.e2
    public final int c(u4.c cVar, u4.m mVar) {
        return e().f3069c;
    }

    @Override // j1.e2
    public final int d(u4.c cVar, u4.m mVar) {
        return e().f3067a;
    }

    public final e5.b e() {
        return (e5.b) this.f4934c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                if (this.f4932a == ((b) obj).f4932a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void f(boolean z3) {
        this.f4935d.setValue(Boolean.valueOf(z3));
    }

    public final void g(l5.y0 y0Var, int i10) {
        int i11 = this.f4932a;
        if (i10 != 0 && (i10 & i11) == 0) {
            return;
        }
        this.f4934c.setValue(y0Var.f6240a.g(i11));
        f(y0Var.f6240a.q(i11));
    }

    public final int hashCode() {
        return this.f4932a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4933b);
        sb2.append('(');
        sb2.append(e().f3067a);
        sb2.append(", ");
        sb2.append(e().f3068b);
        sb2.append(", ");
        sb2.append(e().f3069c);
        sb2.append(", ");
        return a1.a.o(sb2, e().f3070d, ')');
    }
}
