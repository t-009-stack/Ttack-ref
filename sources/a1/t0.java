package a1;

import b1.s1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final s1 f80a;

    /* renamed from: b, reason: collision with root package name */
    public final b1.l1 f81b;

    /* renamed from: c, reason: collision with root package name */
    public final b1.l1 f82c;

    /* renamed from: d, reason: collision with root package name */
    public final b1.l1 f83d;
    public final e1 e;

    /* renamed from: f, reason: collision with root package name */
    public final f1 f84f;

    /* renamed from: g, reason: collision with root package name */
    public final r8.a f85g;

    /* renamed from: h, reason: collision with root package name */
    public final u0 f86h;

    public t0(s1 s1Var, b1.l1 l1Var, b1.l1 l1Var2, b1.l1 l1Var3, e1 e1Var, f1 f1Var, r8.a aVar, u0 u0Var) {
        this.f80a = s1Var;
        this.f81b = l1Var;
        this.f82c = l1Var2;
        this.f83d = l1Var3;
        this.e = e1Var;
        this.f84f = f1Var;
        this.f85g = aVar;
        this.f86h = u0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t0) {
            t0 t0Var = (t0) obj;
            if (s8.j.b(t0Var.f80a, this.f80a) && s8.j.b(t0Var.f81b, this.f81b) && s8.j.b(t0Var.f82c, this.f82c) && s8.j.b(t0Var.f83d, this.f83d) && s8.j.b(t0Var.e, this.e) && s8.j.b(t0Var.f84f, this.f84f) && t0Var.f85g == this.f85g && s8.j.b(t0Var.f86h, this.f86h)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new d1(this.f80a, this.f81b, this.f82c, this.f83d, this.e, this.f84f, this.f85g, this.f86h);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        d1 d1Var = (d1) qVar;
        d1Var.f27d0 = this.f80a;
        d1Var.f28e0 = this.f81b;
        d1Var.f29f0 = this.f82c;
        d1Var.f30g0 = this.f83d;
        d1Var.f31h0 = this.e;
        d1Var.f32i0 = this.f84f;
        d1Var.f33j0 = this.f85g;
        d1Var.f34k0 = this.f86h;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int hashCode = this.f80a.hashCode() * 31;
        int i12 = 0;
        b1.l1 l1Var = this.f81b;
        if (l1Var != null) {
            i10 = l1Var.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = (hashCode + i10) * 31;
        b1.l1 l1Var2 = this.f82c;
        if (l1Var2 != null) {
            i11 = l1Var2.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        b1.l1 l1Var3 = this.f83d;
        if (l1Var3 != null) {
            i12 = l1Var3.hashCode();
        }
        return this.f86h.hashCode() + ((this.f85g.hashCode() + ((this.f84f.f43a.hashCode() + ((this.e.f40a.hashCode() + ((i14 + i12) * 31)) * 31)) * 31)) * 31);
    }
}
