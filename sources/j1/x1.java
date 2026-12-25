package j1;

import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x1 extends v0 {

    /* renamed from: g0, reason: collision with root package name */
    public r8.c f5086g0;

    /* renamed from: h0, reason: collision with root package name */
    public f2 f5087h0;

    @Override // j1.s0, y2.q
    public final void G0() {
        View x10 = x3.l.x(this);
        WeakHashMap weakHashMap = f2.f4969w;
        f2 g5 = u.g(x10);
        g5.a(x10);
        e2 e2Var = (e2) this.f5086g0.g(g5);
        if (!s8.j.b(e2Var, this.f5072f0)) {
            this.f5072f0 = e2Var;
            P0();
        }
        this.f5087h0 = g5;
        super.G0();
    }

    @Override // j1.s0, y2.q
    public final void H0() {
        View x10 = x3.l.x(this);
        f2 f2Var = this.f5087h0;
        if (f2Var != null) {
            int i10 = f2Var.f4989u - 1;
            f2Var.f4989u = i10;
            if (i10 == 0) {
                WeakHashMap weakHashMap = l5.w.f6235a;
                l5.r.f(x10, null);
                l5.w.c(x10, null);
                x10.removeOnAttachStateChangeListener(f2Var.f4990v);
            }
        }
        super.H0();
    }
}
