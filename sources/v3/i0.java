package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 implements k1 {

    /* renamed from: a, reason: collision with root package name */
    public final y0.x f9030a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f9031b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9032c;

    public i0(j0 j0Var, Object obj) {
        this.f9031b = j0Var;
        this.f9032c = obj;
        int[] iArr = y0.m.f9590a;
        this.f9030a = new y0.x();
    }

    @Override // v3.k1
    public final void a() {
        j0 j0Var = this.f9031b;
        x3.f0 f0Var = j0Var.P;
        j0Var.e();
        y0.h0 h0Var = j0Var.Y;
        Object obj = this.f9032c;
        x3.f0 f0Var2 = (x3.f0) h0Var.k(obj);
        if (f0Var2 != null) {
            if (j0Var.f9036d0 <= 0) {
                u3.a.b("No pre-composed items to dispose");
            }
            int i10 = ((m2.e) ((m2.b) f0Var.o()).Q).i(f0Var2);
            if (i10 < ((m2.e) ((m2.b) f0Var.o()).Q).R - j0Var.f9036d0) {
                u3.a.b("Item is not in pre-composed item range");
            }
            j0Var.f9035c0++;
            j0Var.f9036d0--;
            c0 c0Var = (c0) j0Var.U.g(f0Var2);
            if (c0Var != null) {
                j0.b(c0Var);
            }
            int i11 = (((m2.e) ((m2.b) f0Var.o()).Q).R - j0Var.f9036d0) - j0Var.f9035c0;
            j0Var.i(i10, i11);
            j0Var.d(i11);
        }
        if (j0Var.f9034b0.h(obj)) {
            x3.f0.X(f0Var, true, 6);
        }
    }

    @Override // v3.k1
    public final int b() {
        x3.f0 f0Var = (x3.f0) this.f9031b.Y.g(this.f9032c);
        if (f0Var != null) {
            return ((m2.e) ((m2.b) f0Var.n()).Q).R;
        }
        return 0;
    }

    @Override // v3.k1
    public final long c(int i10) {
        x3.f0 f0Var = (x3.f0) this.f9031b.Y.g(this.f9032c);
        if (f0Var != null && f0Var.H()) {
            int i11 = ((m2.e) ((m2.b) f0Var.n()).Q).R;
            if (i10 < 0 || i10 >= i11) {
                u3.a.d("Index (" + i10 + ") is out of bound of [0, " + i11 + ')');
            }
            if (this.f9030a.b(i10)) {
                int i12 = ((x3.f0) ((m2.b) f0Var.n()).get(i10)).f9312w0.f9347p.P;
                return (((x3.f0) ((m2.b) f0Var.n()).get(i10)).f9312w0.f9347p.Q & 4294967295L) | (i12 << 32);
            }
            return 0L;
        }
        return 0L;
    }

    @Override // v3.k1
    public final void d(a8.n nVar) {
        x3.z0 z0Var;
        y2.q qVar;
        x3.f0 f0Var = (x3.f0) this.f9031b.Y.g(this.f9032c);
        if (f0Var != null && (z0Var = f0Var.v0) != null && (qVar = z0Var.f9446f) != null) {
            x3.l.A(qVar, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", nVar);
        }
    }

    @Override // v3.k1
    public final void e(long j7, int i10) {
        j0 j0Var = this.f9031b;
        x3.f0 f0Var = (x3.f0) j0Var.Y.g(this.f9032c);
        if (f0Var != null && f0Var.H()) {
            int i11 = ((m2.e) ((m2.b) f0Var.n()).Q).R;
            if (i10 < 0 || i10 >= i11) {
                u3.a.d("Index (" + i10 + ") is out of bound of [0, " + i11 + ')');
            }
            if (f0Var.I()) {
                u3.a.a("Pre-measure called on node that is not placed");
            }
            x3.f0 f0Var2 = j0Var.P;
            f0Var2.f9297g0 = true;
            ((y3.t) x3.i0.a(f0Var)).r((x3.f0) ((m2.b) f0Var.n()).get(i10), j7);
            f0Var2.f9297g0 = false;
            this.f9030a.a(i10);
        }
    }
}
