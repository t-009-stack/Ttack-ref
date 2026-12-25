package n1;

import f1.n1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.a f6789a;

    /* renamed from: b, reason: collision with root package name */
    public final u0 f6790b;

    /* renamed from: c, reason: collision with root package name */
    public final n1 f6791c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6792d;
    public final boolean e;

    public v0(r8.a aVar, u0 u0Var, n1 n1Var, boolean z3, boolean z10) {
        this.f6789a = aVar;
        this.f6790b = u0Var;
        this.f6791c = n1Var;
        this.f6792d = z3;
        this.e = z10;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof v0) {
                v0 v0Var = (v0) obj;
                if (this.f6789a != v0Var.f6789a || !s8.j.b(this.f6790b, v0Var.f6790b) || this.f6791c != v0Var.f6791c || this.f6792d != v0Var.f6792d || this.e != v0Var.e) {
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
        return new y0(this.f6789a, this.f6790b, this.f6791c, this.f6792d, this.e);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        y0 y0Var = (y0) qVar;
        y0Var.f6805d0 = this.f6789a;
        y0Var.f6806e0 = this.f6790b;
        n1 n1Var = y0Var.f6807f0;
        n1 n1Var2 = this.f6791c;
        if (n1Var != n1Var2) {
            y0Var.f6807f0 = n1Var2;
            x3.l.m(y0Var);
        }
        boolean z3 = y0Var.f6808g0;
        boolean z10 = this.f6792d;
        boolean z11 = this.e;
        if (z3 == z10 && y0Var.f6809h0 == z11) {
            return;
        }
        y0Var.f6808g0 = z10;
        y0Var.f6809h0 = z11;
        y0Var.O0();
        x3.l.m(y0Var);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + a1.a.f((this.f6791c.hashCode() + ((this.f6790b.hashCode() + (this.f6789a.hashCode() * 31)) * 31)) * 31, 31, this.f6792d);
    }
}
