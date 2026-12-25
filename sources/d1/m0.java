package d1;

import com.oxprobabillity.hardtack.xc;
import com.oxprobabillity.hardtack.zl;
import x3.a2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 extends x3.k implements x3.v1, x3.o, x3.i, x3.g1, a2 {

    /* renamed from: l0, reason: collision with root package name */
    public static final o1 f2548l0 = new Object();

    /* renamed from: f0, reason: collision with root package name */
    public h1.k f2549f0;

    /* renamed from: g0, reason: collision with root package name */
    public final r8.c f2550g0;

    /* renamed from: h0, reason: collision with root package name */
    public h1.d f2551h0;

    /* renamed from: i0, reason: collision with root package name */
    public n1.k0 f2552i0;

    /* renamed from: j0, reason: collision with root package name */
    public x3.c1 f2553j0;

    /* renamed from: k0, reason: collision with root package name */
    public final d3.c0 f2554k0;

    public m0(h1.k kVar, int i10, a8.b1 b1Var) {
        this.f2549f0 = kVar;
        this.f2550g0 = b1Var;
        d3.c0 c0Var = new d3.c0(i10, 10, new xc(2, this, m0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 0, 1));
        O0(c0Var);
        this.f2554k0 = c0Var;
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        boolean b10 = this.f2554k0.T0().b();
        y8.d[] dVarArr = f4.x.f3704a;
        f4.z zVar = f4.v.f3686k;
        y8.d dVar = f4.x.f3704a[4];
        a0Var.a(zVar, Boolean.valueOf(b10));
        a0Var.a(f4.m.f3658w, new f4.a(null, new a8.c1(0, this, m0.class, "requestFocus", "requestFocus()Z", 0, 0, 11)));
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // y2.q
    public final void I0() {
        n1.k0 k0Var = this.f2552i0;
        if (k0Var != null) {
            k0Var.b();
        }
        this.f2552i0 = null;
    }

    @Override // x3.g1
    public final void K() {
        a9.l lVar = new a9.l();
        x3.l.r(this, new zl(6, lVar, this));
        n1.k0 k0Var = (n1.k0) lVar.Q;
        if (this.f2554k0.T0().b()) {
            n1.k0 k0Var2 = this.f2552i0;
            if (k0Var2 != null) {
                k0Var2.b();
            }
            if (k0Var != null) {
                k0Var.a();
            } else {
                k0Var = null;
            }
            this.f2552i0 = k0Var;
        }
    }

    @Override // x3.o
    public final void O(x3.c1 c1Var) {
        this.f2553j0 = c1Var;
        if (this.f2554k0.T0().b()) {
            if (c1Var.X0().f9666c0) {
                x3.c1 c1Var2 = this.f2553j0;
                if (c1Var2 != null && c1Var2.X0().f9666c0) {
                    S0();
                    return;
                }
                return;
            }
            S0();
        }
    }

    public final void R0(h1.k kVar, h1.j jVar) {
        d9.l0 l0Var;
        if (this.f9666c0) {
            d9.b1 b1Var = (d9.b1) ((i9.d) C0()).P.C(d9.u.Q);
            h8.c cVar = null;
            if (b1Var != null) {
                l0Var = b1Var.m(new b1.k0(28, kVar, jVar));
            } else {
                l0Var = null;
            }
            d9.z.r(C0(), null, null, new a1.e0(kVar, jVar, l0Var, cVar, 10), 3);
            return;
        }
        kVar.b(jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void S0() {
        x3.z0 z0Var;
        if (this.f9666c0) {
            if (!this.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar = this.P.T;
            x3.f0 v10 = x3.l.v(this);
            while (v10 != null) {
                if ((v10.v0.f9446f.S & 262144) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 262144) != 0) {
                            x3.k kVar = qVar;
                            ?? r4 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof a2) {
                                    if (n0.f2556d0.equals(((a2) kVar).l())) {
                                        return;
                                    }
                                } else if ((kVar.R & 262144) != 0 && (kVar instanceof x3.k)) {
                                    y2.q qVar2 = kVar.f9352e0;
                                    int i10 = 0;
                                    kVar = kVar;
                                    r4 = r4;
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 262144) != 0) {
                                            i10++;
                                            r4 = r4;
                                            if (i10 == 1) {
                                                kVar = qVar2;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r4.b(kVar);
                                                    kVar = 0;
                                                }
                                                r4.b(qVar2);
                                            }
                                        }
                                        qVar2 = qVar2.U;
                                        kVar = kVar;
                                        r4 = r4;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                kVar = x3.l.e(r4);
                            }
                        }
                        qVar = qVar.T;
                    }
                }
                v10 = v10.u();
                if (v10 != null && (z0Var = v10.v0) != null) {
                    qVar = z0Var.e;
                } else {
                    qVar = null;
                }
            }
        }
    }

    public final void T0(h1.k kVar) {
        h1.d dVar;
        if (!s8.j.b(this.f2549f0, kVar)) {
            h1.k kVar2 = this.f2549f0;
            if (kVar2 != null && (dVar = this.f2551h0) != null) {
                kVar2.b(new h1.e(dVar));
            }
            this.f2551h0 = null;
            this.f2549f0 = kVar;
        }
    }

    @Override // x3.a2
    public final Object l() {
        return f2548l0;
    }
}
