package l5;

import android.view.WindowInsets;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class i0 extends m0 {

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f6204c;

    public i0() {
        this.f6204c = new WindowInsets.Builder();
    }

    @Override // l5.m0
    public y0 b() {
        a();
        y0 c10 = y0.c(null, this.f6204c.build());
        c10.f6240a.r(this.f6208b);
        return c10;
    }

    @Override // l5.m0
    public void d(e5.b bVar) {
        this.f6204c.setMandatorySystemGestureInsets(bVar.e());
    }

    @Override // l5.m0
    public void e(e5.b bVar) {
        this.f6204c.setStableInsets(bVar.e());
    }

    @Override // l5.m0
    public void f(e5.b bVar) {
        this.f6204c.setSystemGestureInsets(bVar.e());
    }

    @Override // l5.m0
    public void g(e5.b bVar) {
        this.f6204c.setSystemWindowInsets(bVar.e());
    }

    @Override // l5.m0
    public void h(e5.b bVar) {
        this.f6204c.setTappableElementInsets(bVar.e());
    }

    public i0(y0 y0Var) {
        super(y0Var);
        WindowInsets.Builder builder;
        WindowInsets b10 = y0Var.b();
        if (b10 != null) {
            builder = new WindowInsets.Builder(b10);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.f6204c = builder;
    }
}
