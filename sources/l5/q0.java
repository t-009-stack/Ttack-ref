package l5;

import android.view.WindowInsets;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class q0 extends p0 {

    /* renamed from: o, reason: collision with root package name */
    public e5.b f6228o;

    /* renamed from: p, reason: collision with root package name */
    public e5.b f6229p;

    /* renamed from: q, reason: collision with root package name */
    public e5.b f6230q;

    public q0(y0 y0Var, WindowInsets windowInsets) {
        super(y0Var, windowInsets);
        this.f6228o = null;
        this.f6229p = null;
        this.f6230q = null;
    }

    @Override // l5.u0
    public e5.b i() {
        if (this.f6229p == null) {
            this.f6229p = e5.b.d(this.f6215c.getMandatorySystemGestureInsets());
        }
        return this.f6229p;
    }

    @Override // l5.u0
    public e5.b k() {
        if (this.f6228o == null) {
            this.f6228o = e5.b.d(this.f6215c.getSystemGestureInsets());
        }
        return this.f6228o;
    }

    @Override // l5.u0
    public e5.b m() {
        if (this.f6230q == null) {
            this.f6230q = e5.b.d(this.f6215c.getTappableElementInsets());
        }
        return this.f6230q;
    }

    @Override // l5.n0, l5.u0
    public y0 n(int i10, int i11, int i12, int i13) {
        return y0.c(null, this.f6215c.inset(i10, i11, i12, i13));
    }

    public q0(y0 y0Var, q0 q0Var) {
        super(y0Var, q0Var);
        this.f6228o = null;
        this.f6229p = null;
        this.f6230q = null;
    }
}
