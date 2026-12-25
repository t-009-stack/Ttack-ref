package c2;

import d2.f0;
import d2.h1;
import i4.p0;
import java.util.List;
import v3.m0;
import v3.o0;
import x3.c1;
import x3.h0;
import x3.n0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends x3.k implements x3.w, x3.n, x3.o {

    /* renamed from: f0, reason: collision with root package name */
    public k f1246f0;

    /* renamed from: g0, reason: collision with root package name */
    public final t f1247g0;

    public i(i4.g gVar, p0 p0Var, m4.o oVar, r8.c cVar, int i10, boolean z3, int i11, int i12, List list, r8.c cVar2, k kVar, s1.d dVar) {
        this.f1246f0 = kVar;
        t tVar = new t(gVar, p0Var, oVar, cVar, i10, z3, i11, i12, list, cVar2, kVar, dVar, null);
        O0(tVar);
        this.f1247g0 = tVar;
        if (this.f1246f0 != null) {
            return;
        }
        i1.b.b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        throw new RuntimeException();
    }

    @Override // x3.w
    public final int C(n0 n0Var, m0 m0Var, int i10) {
        return this.f1247g0.C(n0Var, m0Var, i10);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // x3.o
    public final void O(c1 c1Var) {
        k kVar = this.f1246f0;
        if (kVar != null) {
            kVar.S = o.a(kVar.S, c1Var, null, 2);
            h1 h1Var = kVar.Q;
            long j7 = kVar.P;
            h1Var.f2686a = false;
            f0 f0Var = h1Var.e;
            if (f0Var != null) {
                f0Var.g(Long.valueOf(j7));
            }
        }
    }

    @Override // x3.w
    public final o0 d(v3.p0 p0Var, m0 m0Var, long j7) {
        return this.f1247g0.d(p0Var, m0Var, j7);
    }

    @Override // x3.w
    public final int o0(n0 n0Var, m0 m0Var, int i10) {
        return this.f1247g0.o0(n0Var, m0Var, i10);
    }

    @Override // x3.n
    public final void t(h0 h0Var) {
        this.f1247g0.t(h0Var);
    }

    @Override // x3.w
    public final int u0(n0 n0Var, m0 m0Var, int i10) {
        return this.f1247g0.u0(n0Var, m0Var, i10);
    }

    @Override // x3.w
    public final int w(n0 n0Var, m0 m0Var, int i10) {
        return this.f1247g0.w(n0Var, m0Var, i10);
    }
}
