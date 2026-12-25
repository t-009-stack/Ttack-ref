package f3;

import x3.c1;
import x3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends y2.q implements x3.w, v1 {

    /* renamed from: d0, reason: collision with root package name */
    public r8.c f3563d0;

    public o(r8.c cVar) {
        this.f3563d0 = cVar;
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        o0 o0Var;
        boolean z3;
        r8.c cVar;
        c1 t3 = x3.l.t(this, 2);
        if (!t3.f9281u0) {
            l0 l0Var = y.f3601a;
            if (l0Var == null) {
                y.f3601a = new l0();
            } else {
                l0Var.a();
            }
            l0 l0Var2 = y.f3601a;
            s8.j.c(l0Var2);
            l0Var2.f3549e0 = t3.f9264d0.f9305o0;
            l0Var2.f3548d0 = f2.b.G(t3.R);
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            try {
                this.f3563d0.g(l0Var2);
                w2.q.k(e, h6, cVar);
                o0Var = l0Var2.f3545a0;
                z3 = l0Var2.f3546b0;
            } catch (Throwable th) {
                w2.q.k(e, h6, cVar);
                throw th;
            }
        } else {
            o0Var = t3.f9279s0;
            z3 = t3.f9280t0;
        }
        if (!z3) {
            return;
        }
        f4.x.h(a0Var, o0Var);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        v3.c1 e = m0Var.e(j7);
        return p0Var.x0(e.P, e.Q, d8.w.P, new a1.f(1, e, this));
    }

    @Override // x3.v1
    public final boolean e() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f3563d0 + ')';
    }
}
