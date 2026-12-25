package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k1 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2699a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2700b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2701c;

    /* renamed from: d, reason: collision with root package name */
    public final x f2702d;
    public final u e;

    public k1(boolean z3, int i10, int i11, x xVar, u uVar) {
        this.f2699a = z3;
        this.f2700b = i10;
        this.f2701c = i11;
        this.f2702d = xVar;
        this.e = uVar;
    }

    @Override // d2.t0
    public final boolean a() {
        return this.f2699a;
    }

    @Override // d2.t0
    public final u b() {
        return this.e;
    }

    @Override // d2.t0
    public final x c() {
        return this.f2702d;
    }

    @Override // d2.t0
    public final u d() {
        return this.e;
    }

    @Override // d2.t0
    public final boolean e(t0 t0Var) {
        if (this.f2702d != null && t0Var != null && (t0Var instanceof k1)) {
            k1 k1Var = (k1) t0Var;
            if (this.f2700b == k1Var.f2700b && this.f2701c == k1Var.f2701c && this.f2699a == k1Var.f2699a) {
                u uVar = k1Var.e;
                u uVar2 = this.e;
                if (uVar2.f2748a == uVar.f2748a && uVar2.f2750c == uVar.f2750c && uVar2.f2751d == uVar.f2751d) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // d2.t0
    public final u f() {
        return this.e;
    }

    @Override // d2.t0
    public final int g() {
        return this.f2700b;
    }

    @Override // d2.t0
    public final y0.a0 h(x xVar) {
        boolean z3 = xVar.f2795c;
        w wVar = xVar.f2794b;
        w wVar2 = xVar.f2793a;
        if ((!z3 && wVar2.f2789b > wVar.f2789b) || (z3 && wVar2.f2789b <= wVar.f2789b)) {
            xVar = x.a(xVar, null, null, !z3, 3);
        }
        long j7 = this.e.f2748a;
        y0.a0 a0Var = y0.o.f9595a;
        y0.a0 a0Var2 = new y0.a0();
        a0Var2.h(j7, xVar);
        return a0Var2;
    }

    @Override // d2.t0
    public final int i() {
        return this.f2701c;
    }

    @Override // d2.t0
    public final u j() {
        return this.e;
    }

    @Override // d2.t0
    public final i k() {
        int i10 = this.f2700b;
        int i11 = this.f2701c;
        if (i10 < i11) {
            return i.Q;
        }
        if (i10 > i11) {
            return i.P;
        }
        return this.e.b();
    }

    @Override // d2.t0
    public final int m() {
        return 1;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.f2699a + ", crossed=" + k() + ", info=\n\t" + this.e + ')';
    }

    @Override // d2.t0
    public final void l(r8.c cVar) {
    }
}
