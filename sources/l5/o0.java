package l5;

import android.view.WindowInsets;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class o0 extends n0 {

    /* renamed from: n, reason: collision with root package name */
    public e5.b f6224n;

    public o0(y0 y0Var, WindowInsets windowInsets) {
        super(y0Var, windowInsets);
        this.f6224n = null;
    }

    @Override // l5.u0
    public y0 b() {
        return y0.c(null, this.f6215c.consumeStableInsets());
    }

    @Override // l5.u0
    public y0 c() {
        return y0.c(null, this.f6215c.consumeSystemWindowInsets());
    }

    @Override // l5.u0
    public final e5.b j() {
        if (this.f6224n == null) {
            WindowInsets windowInsets = this.f6215c;
            this.f6224n = e5.b.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f6224n;
    }

    @Override // l5.u0
    public boolean o() {
        return this.f6215c.isConsumed();
    }

    public o0(y0 y0Var, o0 o0Var) {
        super(y0Var, o0Var);
        this.f6224n = null;
        this.f6224n = o0Var.f6224n;
    }
}
