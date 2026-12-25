package c2;

import d2.f0;
import d2.h1;
import i4.l0;
import k2.a2;
import r3.g0;
import r3.h0;
import y0.a0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements a2 {
    public final long P;
    public final h1 Q;
    public final long R;
    public o S = o.f1255c;
    public d2.o T;
    public final y2.r U;

    public k(long j7, h1 h1Var, long j9) {
        this.P = j7;
        this.Q = h1Var;
        this.R = j9;
        j jVar = new j(this, 2);
        m mVar = new m(jVar, h1Var, j7);
        n nVar = new n(jVar, h1Var, j7);
        l lVar = new l(nVar, mVar);
        r3.l lVar2 = h0.f7895a;
        g0 g0Var = new g0(nVar, mVar, lVar, 4);
        r3.r.f7928a.getClass();
        this.U = r3.t.g(g0Var, r3.t.f7930b);
    }

    @Override // k2.a2
    public final void a() {
        j jVar = new j(this, 0);
        j jVar2 = new j(this, 1);
        long j7 = this.P;
        d2.o oVar = new d2.o(j7, jVar, jVar2);
        h1 h1Var = this.Q;
        a0 a0Var = h1Var.f2688c;
        if (j7 == 0) {
            i1.b.a("The selectable contains an invalid id: " + j7);
        }
        if (a0Var.b(j7)) {
            i1.b.a("Another selectable with the id: " + oVar + ".selectableId has already subscribed.");
        }
        a0Var.h(j7, oVar);
        h1Var.f2687b.add(oVar);
        h1Var.f2686a = false;
        this.T = oVar;
    }

    @Override // k2.a2
    public final void b() {
        d2.o oVar = this.T;
        if (oVar != null) {
            this.Q.d(oVar);
            this.T = null;
        }
    }

    public final void c(l0 l0Var) {
        f0 f0Var;
        l0 l0Var2 = this.S.f1257b;
        if (l0Var2 != null && !s8.j.b(l0Var2.f4761a.f4750a, l0Var.f4761a.f4750a) && (f0Var = this.Q.f2693i) != null) {
            f0Var.g(Long.valueOf(this.P));
        }
        this.S = o.a(this.S, null, l0Var, 1);
    }

    @Override // k2.a2
    public final void d() {
        d2.o oVar = this.T;
        if (oVar != null) {
            this.Q.d(oVar);
            this.T = null;
        }
    }
}
