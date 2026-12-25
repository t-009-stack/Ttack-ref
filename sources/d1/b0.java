package d1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final h1.k f2463a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2464b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2465c;

    /* renamed from: d, reason: collision with root package name */
    public final f4.j f2466d;
    public final r8.a e;

    /* renamed from: f, reason: collision with root package name */
    public final r8.a f2467f;

    public b0(f4.j jVar, h1.k kVar, String str, r8.a aVar, r8.a aVar2, boolean z3) {
        this.f2463a = kVar;
        this.f2464b = z3;
        this.f2465c = str;
        this.f2466d = jVar;
        this.e = aVar;
        this.f2467f = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b0.class == obj.getClass()) {
            b0 b0Var = (b0) obj;
            if (s8.j.b(this.f2463a, b0Var.f2463a) && this.f2464b == b0Var.f2464b && s8.j.b(this.f2465c, b0Var.f2465c) && s8.j.b(this.f2466d, b0Var.f2466d) && this.e == b0Var.e && this.f2467f == b0Var.f2467f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new f0(this.f2466d, this.f2463a, this.f2465c, this.e, this.f2467f, this.f2464b);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        boolean z3;
        boolean z10;
        r3.l0 l0Var;
        f0 f0Var = (f0) qVar;
        boolean z11 = true;
        f0Var.C0 = true;
        boolean z12 = false;
        if (f0Var.B0 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        r8.a aVar = this.f2467f;
        if (aVar == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z3 != z10) {
            f0Var.U0();
            x3.l.m(f0Var);
            z12 = true;
        }
        f0Var.B0 = aVar;
        boolean z13 = f0Var.f2487k0;
        boolean z14 = this.f2464b;
        if (z13 == z14) {
            z11 = z12;
        }
        f0Var.c1(this.f2463a, null, false, z14, this.f2465c, this.f2466d, this.e);
        if (z11 && (l0Var = f0Var.f2491o0) != null) {
            l0Var.Q0();
        }
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        h1.k kVar = this.f2463a;
        if (kVar != null) {
            i10 = kVar.hashCode();
        } else {
            i10 = 0;
        }
        int f10 = a1.a.f(a1.a.f(i10 * 961, 31, false), 31, this.f2464b);
        String str = this.f2465c;
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (f10 + i11) * 31;
        f4.j jVar = this.f2466d;
        if (jVar != null) {
            i12 = Integer.hashCode(jVar.f3621a);
        } else {
            i12 = 0;
        }
        int hashCode = (this.e.hashCode() + ((i14 + i12) * 31)) * 961;
        r8.a aVar = this.f2467f;
        if (aVar != null) {
            i13 = aVar.hashCode();
        }
        return Boolean.hashCode(true) + ((hashCode + i13) * 961);
    }
}
