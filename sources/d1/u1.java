package d1;

import f1.k2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final k2 f2603a;

    /* renamed from: b, reason: collision with root package name */
    public final f1.n1 f2604b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2605c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2606d;
    public final f1.t0 e;

    /* renamed from: f, reason: collision with root package name */
    public final h1.k f2607f;

    /* renamed from: g, reason: collision with root package name */
    public final f1.d f2608g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f2609h;

    /* renamed from: i, reason: collision with root package name */
    public final i f2610i;

    public u1(i iVar, f1.d dVar, f1.t0 t0Var, f1.n1 n1Var, k2 k2Var, h1.k kVar, boolean z3, boolean z10, boolean z11) {
        this.f2603a = k2Var;
        this.f2604b = n1Var;
        this.f2605c = z3;
        this.f2606d = z10;
        this.e = t0Var;
        this.f2607f = kVar;
        this.f2608g = dVar;
        this.f2609h = z11;
        this.f2610i = iVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && u1.class == obj.getClass()) {
                u1 u1Var = (u1) obj;
                if (s8.j.b(this.f2603a, u1Var.f2603a) && this.f2604b == u1Var.f2604b && this.f2605c == u1Var.f2605c && this.f2606d == u1Var.f2606d && s8.j.b(this.e, u1Var.e) && s8.j.b(this.f2607f, u1Var.f2607f) && s8.j.b(this.f2608g, u1Var.f2608g) && this.f2609h == u1Var.f2609h && s8.j.b(this.f2610i, u1Var.f2610i)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d1.v1, y2.q, x3.k] */
    @Override // x3.w0
    public final y2.q g() {
        ?? kVar = new x3.k();
        kVar.f2619f0 = this.f2603a;
        kVar.f2620g0 = this.f2604b;
        kVar.f2621h0 = this.f2605c;
        kVar.f2622i0 = this.f2606d;
        kVar.f2623j0 = this.e;
        kVar.f2624k0 = this.f2607f;
        kVar.f2625l0 = this.f2608g;
        kVar.f2626m0 = this.f2609h;
        kVar.f2627n0 = this.f2610i;
        return kVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        h1.k kVar = this.f2607f;
        ((v1) qVar).T0(this.f2610i, this.f2608g, this.e, this.f2604b, this.f2603a, kVar, this.f2609h, this.f2605c, this.f2606d);
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int f10 = a1.a.f(a1.a.f((this.f2604b.hashCode() + (this.f2603a.hashCode() * 31)) * 31, 31, this.f2605c), 31, this.f2606d);
        int i13 = 0;
        f1.t0 t0Var = this.e;
        if (t0Var != null) {
            i10 = t0Var.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = (f10 + i10) * 31;
        h1.k kVar = this.f2607f;
        if (kVar != null) {
            i11 = kVar.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        f1.d dVar = this.f2608g;
        if (dVar != null) {
            i12 = dVar.hashCode();
        } else {
            i12 = 0;
        }
        int f11 = a1.a.f((i15 + i12) * 31, 31, this.f2609h);
        i iVar = this.f2610i;
        if (iVar != null) {
            i13 = iVar.hashCode();
        }
        return f11 + i13;
    }
}
