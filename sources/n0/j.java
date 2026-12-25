package n0;

import android.util.Size;
import b.y;
import f0.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends w0 {

    /* renamed from: o, reason: collision with root package name */
    public final z4.l f6689o;

    /* renamed from: p, reason: collision with root package name */
    public z4.i f6690p;

    /* renamed from: q, reason: collision with root package name */
    public w0 f6691q;

    /* renamed from: r, reason: collision with root package name */
    public l f6692r;

    public j(Size size, int i10) {
        super(size, i10);
        this.f6689o = f2.a.o(new y(5, this));
    }

    @Override // f0.w0
    public final void a() {
        super.a();
        f2.a.I(new f(this, 2));
    }

    @Override // f0.w0
    public final q6.a f() {
        return this.f6689o;
    }

    public final boolean g(w0 w0Var, Runnable runnable) {
        boolean z3;
        boolean z10;
        Size size = this.f3305h;
        f2.a.e();
        w0Var.getClass();
        int i10 = w0Var.f3306i;
        Size size2 = w0Var.f3305h;
        w0 w0Var2 = this.f6691q;
        boolean z11 = false;
        if (w0Var2 == w0Var) {
            return false;
        }
        if (w0Var2 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", z3);
        f2.c.d("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
        int i11 = this.f3306i;
        if (i11 == i10) {
            z11 = true;
        }
        f2.c.d("The provider's format(" + i11 + ") must match the parent(" + i10 + ")", z11);
        synchronized (this.f3299a) {
            z10 = this.f3301c;
        }
        f2.c.m("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z10);
        this.f6691q = w0Var;
        i0.i.e(w0Var.c(), this.f6690p);
        w0Var.d();
        i0.i.d(this.e).a(new g(w0Var, 1), f2.g.w());
        i0.i.d(w0Var.f3304g).a(runnable, f2.g.N());
        return true;
    }
}
