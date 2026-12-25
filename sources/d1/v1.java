package d1;

import com.oxprobabillity.hardtack.jp;
import f1.j2;
import f1.k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v1 extends x3.k implements x3.i, x3.g1 {

    /* renamed from: f0, reason: collision with root package name */
    public k2 f2619f0;

    /* renamed from: g0, reason: collision with root package name */
    public f1.n1 f2620g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f2621h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f2622i0;

    /* renamed from: j0, reason: collision with root package name */
    public f1.t0 f2623j0;

    /* renamed from: k0, reason: collision with root package name */
    public h1.k f2624k0;

    /* renamed from: l0, reason: collision with root package name */
    public f1.d f2625l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f2626m0;

    /* renamed from: n0, reason: collision with root package name */
    public i f2627n0;

    /* renamed from: o0, reason: collision with root package name */
    public j2 f2628o0;

    /* renamed from: p0, reason: collision with root package name */
    public x3.j f2629p0;

    /* renamed from: q0, reason: collision with root package name */
    public j f2630q0;

    /* renamed from: r0, reason: collision with root package name */
    public i f2631r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f2632s0;

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // y2.q
    public final void G0() {
        i iVar;
        this.f2632s0 = S0();
        R0();
        if (this.f2628o0 == null) {
            k2 k2Var = this.f2619f0;
            if (this.f2626m0) {
                iVar = this.f2631r0;
            } else {
                iVar = this.f2627n0;
            }
            i iVar2 = iVar;
            f1.t0 t0Var = this.f2623j0;
            f1.n1 n1Var = this.f2620g0;
            boolean z3 = this.f2621h0;
            boolean z10 = this.f2632s0;
            j2 j2Var = new j2(iVar2, this.f2625l0, t0Var, n1Var, k2Var, this.f2624k0, z3, z10);
            O0(j2Var);
            this.f2628o0 = j2Var;
        }
    }

    @Override // y2.q
    public final void H0() {
        x3.j jVar = this.f2629p0;
        if (jVar != null) {
            P0(jVar);
        }
    }

    @Override // x3.g1
    public final void K() {
        i iVar;
        j jVar = (j) x3.l.h(this, n1.f2557a);
        if (!s8.j.b(jVar, this.f2630q0)) {
            this.f2630q0 = jVar;
            this.f2631r0 = null;
            x3.j jVar2 = this.f2629p0;
            if (jVar2 != null) {
                P0(jVar2);
            }
            this.f2629p0 = null;
            R0();
            j2 j2Var = this.f2628o0;
            if (j2Var != null) {
                k2 k2Var = this.f2619f0;
                f1.n1 n1Var = this.f2620g0;
                if (this.f2626m0) {
                    iVar = this.f2631r0;
                } else {
                    iVar = this.f2627n0;
                }
                i iVar2 = iVar;
                boolean z3 = this.f2621h0;
                boolean z10 = this.f2632s0;
                j2Var.j1(iVar2, this.f2625l0, this.f2623j0, n1Var, k2Var, this.f2624k0, z3, z10);
            }
        }
    }

    public final void R0() {
        i iVar;
        x3.j jVar = this.f2629p0;
        if (jVar == null) {
            if (this.f2626m0) {
                x3.l.r(this, new jp(2, this));
            }
            if (this.f2626m0) {
                iVar = this.f2631r0;
            } else {
                iVar = this.f2627n0;
            }
            if (iVar != null) {
                x3.k kVar = iVar.f2514i;
                if (!kVar.P.f9666c0) {
                    O0(kVar);
                    this.f2629p0 = kVar;
                    return;
                }
                return;
            }
            return;
        }
        if (!((y2.q) jVar).P.f9666c0) {
            O0(jVar);
        }
    }

    public final boolean S0() {
        u4.m mVar = u4.m.P;
        if (this.f9666c0) {
            mVar = x3.l.v(this).f9306p0;
        }
        f1.n1 n1Var = this.f2620g0;
        boolean z3 = this.f2622i0;
        boolean z10 = !z3;
        if (mVar == u4.m.Q && n1Var != f1.n1.P) {
            return z3;
        }
        return z10;
    }

    public final void T0(i iVar, f1.d dVar, f1.t0 t0Var, f1.n1 n1Var, k2 k2Var, h1.k kVar, boolean z3, boolean z10, boolean z11) {
        boolean z12;
        i iVar2;
        this.f2619f0 = k2Var;
        this.f2620g0 = n1Var;
        boolean z13 = true;
        if (this.f2626m0 != z3) {
            this.f2626m0 = z3;
            z12 = true;
        } else {
            z12 = false;
        }
        if (!s8.j.b(this.f2627n0, iVar)) {
            this.f2627n0 = iVar;
        } else {
            z13 = false;
        }
        if (z12 || (z13 && !z3)) {
            x3.j jVar = this.f2629p0;
            if (jVar != null) {
                P0(jVar);
            }
            this.f2629p0 = null;
            R0();
        }
        this.f2621h0 = z10;
        this.f2622i0 = z11;
        this.f2623j0 = t0Var;
        this.f2624k0 = kVar;
        this.f2625l0 = dVar;
        boolean S0 = S0();
        this.f2632s0 = S0;
        j2 j2Var = this.f2628o0;
        if (j2Var != null) {
            if (this.f2626m0) {
                iVar2 = this.f2631r0;
            } else {
                iVar2 = this.f2627n0;
            }
            j2Var.j1(iVar2, dVar, t0Var, n1Var, k2Var, kVar, z10, S0);
        }
    }

    @Override // x3.j
    public final void y0() {
        i iVar;
        boolean S0 = S0();
        if (this.f2632s0 != S0) {
            this.f2632s0 = S0;
            k2 k2Var = this.f2619f0;
            f1.n1 n1Var = this.f2620g0;
            boolean z3 = this.f2626m0;
            if (z3) {
                iVar = this.f2631r0;
            } else {
                iVar = this.f2627n0;
            }
            i iVar2 = iVar;
            boolean z10 = this.f2621h0;
            boolean z11 = this.f2622i0;
            T0(iVar2, this.f2625l0, this.f2623j0, n1Var, k2Var, this.f2624k0, z3, z10, z11);
        }
    }
}
