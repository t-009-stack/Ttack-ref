package f1;

import com.oxprobabillity.hardtack.cm;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 extends x3.w0 {

    /* renamed from: i, reason: collision with root package name */
    public static final cm f3418i = new cm(27);

    /* renamed from: a, reason: collision with root package name */
    public final s0 f3419a;

    /* renamed from: b, reason: collision with root package name */
    public final n1 f3420b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3421c;

    /* renamed from: d, reason: collision with root package name */
    public final h1.k f3422d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final r8.f f3423f;

    /* renamed from: g, reason: collision with root package name */
    public final r8.f f3424g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3425h;

    public o0(s0 s0Var, n1 n1Var, boolean z3, h1.k kVar, boolean z10, p0 p0Var, r8.f fVar, boolean z11) {
        this.f3419a = s0Var;
        this.f3420b = n1Var;
        this.f3421c = z3;
        this.f3422d = kVar;
        this.e = z10;
        this.f3423f = p0Var;
        this.f3424g = fVar;
        this.f3425h = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (s8.j.b(this.f3419a, o0Var.f3419a) && this.f3420b == o0Var.f3420b && this.f3421c == o0Var.f3421c && s8.j.b(this.f3422d, o0Var.f3422d) && this.e == o0Var.e && s8.j.b(this.f3423f, o0Var.f3423f) && s8.j.b(this.f3424g, o0Var.f3424g) && this.f3425h == o0Var.f3425h) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [f1.n0, f1.r0, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        cm cmVar = f3418i;
        boolean z3 = this.f3421c;
        h1.k kVar = this.f3422d;
        n1 n1Var = this.f3420b;
        ?? n0Var = new n0(cmVar, z3, kVar, n1Var);
        n0Var.f3447x0 = this.f3419a;
        n0Var.f3448y0 = n1Var;
        n0Var.f3449z0 = this.e;
        n0Var.A0 = this.f3423f;
        n0Var.B0 = this.f3424g;
        n0Var.C0 = this.f3425h;
        return n0Var;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        boolean z3;
        boolean z10;
        r0 r0Var = (r0) qVar;
        s0 s0Var = r0Var.f3447x0;
        s0 s0Var2 = this.f3419a;
        if (!s8.j.b(s0Var, s0Var2)) {
            r0Var.f3447x0 = s0Var2;
            z3 = true;
        } else {
            z3 = false;
        }
        n1 n1Var = r0Var.f3448y0;
        n1 n1Var2 = this.f3420b;
        if (n1Var != n1Var2) {
            r0Var.f3448y0 = n1Var2;
            z3 = true;
        }
        boolean z11 = r0Var.C0;
        boolean z12 = this.f3425h;
        if (z11 != z12) {
            r0Var.C0 = z12;
            z10 = true;
        } else {
            z10 = z3;
        }
        r0Var.A0 = this.f3423f;
        r0Var.B0 = this.f3424g;
        r0Var.f3449z0 = this.e;
        r0Var.i1(f3418i, this.f3421c, this.f3422d, n1Var2, z10);
    }

    public final int hashCode() {
        int i10;
        int f10 = a1.a.f((this.f3420b.hashCode() + (this.f3419a.hashCode() * 31)) * 31, 31, this.f3421c);
        h1.k kVar = this.f3422d;
        if (kVar != null) {
            i10 = kVar.hashCode();
        } else {
            i10 = 0;
        }
        return Boolean.hashCode(this.f3425h) + ((this.f3424g.hashCode() + ((this.f3423f.hashCode() + a1.a.f((f10 + i10) * 31, 31, this.e)) * 31)) * 31);
    }
}
