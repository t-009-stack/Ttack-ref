package f1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final k2 f3462a;

    /* renamed from: b, reason: collision with root package name */
    public final n1 f3463b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3464c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3465d;
    public final h1.k e;

    public x1(k2 k2Var, n1 n1Var, boolean z3, boolean z10, h1.k kVar) {
        this.f3462a = k2Var;
        this.f3463b = n1Var;
        this.f3464c = z3;
        this.f3465d = z10;
        this.e = kVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof x1) {
                x1 x1Var = (x1) obj;
                if (!s8.j.b(this.f3462a, x1Var.f3462a) || this.f3463b != x1Var.f3463b || this.f3464c != x1Var.f3464c || this.f3465d != x1Var.f3465d || !s8.j.b(this.e, x1Var.e)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new j2(null, null, null, this.f3463b, this.f3462a, this.e, this.f3464c, this.f3465d);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((j2) qVar).j1(null, null, null, this.f3463b, this.f3462a, this.e, this.f3464c, this.f3465d);
    }

    public final int hashCode() {
        int i10;
        int f10 = a1.a.f(a1.a.f((this.f3463b.hashCode() + (this.f3462a.hashCode() * 31)) * 961, 31, this.f3464c), 961, this.f3465d);
        h1.k kVar = this.e;
        if (kVar != null) {
            i10 = kVar.hashCode();
        } else {
            i10 = 0;
        }
        return (f10 + i10) * 31;
    }
}
