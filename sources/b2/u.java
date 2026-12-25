package b2;

import d2.v1;
import k2.j1;
import s1.q0;
import x3.c1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends y2.q implements x3.i, x3.o, x3.j {

    /* renamed from: d0, reason: collision with root package name */
    public f f756d0;

    /* renamed from: e0, reason: collision with root package name */
    public q0 f757e0;

    /* renamed from: f0, reason: collision with root package name */
    public v1 f758f0;

    /* renamed from: g0, reason: collision with root package name */
    public final j1 f759g0 = k2.s.x(null);

    public u(f fVar, q0 q0Var, v1 v1Var) {
        this.f756d0 = fVar;
        this.f757e0 = q0Var;
        this.f758f0 = v1Var;
    }

    @Override // y2.q
    public final void G0() {
        f fVar = this.f756d0;
        if (fVar.f728a != null) {
            i1.b.c("Expected textInputModifierNode to be null");
        }
        fVar.f728a = this;
    }

    @Override // y2.q
    public final void H0() {
        this.f756d0.k(this);
    }

    @Override // x3.o
    public final void O(c1 c1Var) {
        this.f759g0.setValue(c1Var);
    }
}
