package x4;

import com.oxprobabillity.hardtack.xc;
import d3.c0;
import n1.k0;
import x3.g1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends x3.k implements g1, x3.i {

    /* renamed from: f0, reason: collision with root package name */
    public final c0 f9481f0;

    /* renamed from: g0, reason: collision with root package name */
    public k0 f9482g0;

    public t() {
        c0 c0Var = new c0(0, 9, new xc(2, this, t.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 0, 3));
        O0(c0Var);
        this.f9481f0 = c0Var;
    }

    @Override // x3.g1
    public final void K() {
        a9.l lVar = new a9.l();
        x3.l.r(this, new c3.b(6, lVar, this));
        k0 k0Var = (k0) lVar.Q;
        if (this.f9481f0.T0().b()) {
            k0 k0Var2 = this.f9482g0;
            if (k0Var2 != null) {
                k0Var2.b();
            }
            if (k0Var != null) {
                k0Var.a();
            } else {
                k0Var = null;
            }
            this.f9482g0 = k0Var;
        }
    }
}
