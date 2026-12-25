package l5;

import android.graphics.Insets;
import android.view.WindowInsets;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 extends s0 {

    /* renamed from: s, reason: collision with root package name */
    public static final y0 f6232s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f6232s = y0.c(null, windowInsets);
    }

    public t0(y0 y0Var, WindowInsets windowInsets) {
        super(y0Var, windowInsets);
    }

    @Override // l5.r0, l5.n0, l5.u0
    public e5.b g(int i10) {
        Insets insets;
        insets = this.f6215c.getInsets(x0.a(i10));
        return e5.b.d(insets);
    }

    @Override // l5.r0, l5.n0, l5.u0
    public e5.b h(int i10) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.f6215c.getInsetsIgnoringVisibility(x0.a(i10));
        return e5.b.d(insetsIgnoringVisibility);
    }

    @Override // l5.r0, l5.n0, l5.u0
    public boolean q(int i10) {
        boolean isVisible;
        isVisible = this.f6215c.isVisible(x0.a(i10));
        return isVisible;
    }

    public t0(y0 y0Var, t0 t0Var) {
        super(y0Var, t0Var);
    }
}
