package l5;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class r0 extends q0 {

    /* renamed from: r, reason: collision with root package name */
    public static final y0 f6231r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f6231r = y0.c(null, windowInsets);
    }

    public r0(y0 y0Var, WindowInsets windowInsets) {
        super(y0Var, windowInsets);
    }

    @Override // l5.n0, l5.u0
    public e5.b g(int i10) {
        Insets insets;
        insets = this.f6215c.getInsets(w0.a(i10));
        return e5.b.d(insets);
    }

    @Override // l5.n0, l5.u0
    public e5.b h(int i10) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.f6215c.getInsetsIgnoringVisibility(w0.a(i10));
        return e5.b.d(insetsIgnoringVisibility);
    }

    @Override // l5.n0, l5.u0
    public boolean q(int i10) {
        boolean isVisible;
        isVisible = this.f6215c.isVisible(w0.a(i10));
        return isVisible;
    }

    public r0(y0 y0Var, r0 r0Var) {
        super(y0Var, r0Var);
    }

    @Override // l5.n0, l5.u0
    public final void d(View view) {
    }
}
