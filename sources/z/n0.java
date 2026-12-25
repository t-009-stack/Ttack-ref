package z;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 extends i0 {

    /* renamed from: k0, reason: collision with root package name */
    public final Executor f10497k0;

    /* renamed from: l0, reason: collision with root package name */
    public final Object f10498l0 = new Object();

    /* renamed from: m0, reason: collision with root package name */
    public x0 f10499m0;

    /* renamed from: n0, reason: collision with root package name */
    public m0 f10500n0;

    public n0(Executor executor) {
        this.f10497k0 = executor;
    }

    @Override // z.i0
    public final x0 a(f0.g1 g1Var) {
        return g1Var.g();
    }

    @Override // z.i0
    public final void d() {
        synchronized (this.f10498l0) {
            try {
                x0 x0Var = this.f10499m0;
                if (x0Var != null) {
                    x0Var.close();
                    this.f10499m0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // z.i0
    public final void f(x0 x0Var) {
        synchronized (this.f10498l0) {
            try {
                if (!this.f10490j0) {
                    x0Var.close();
                    return;
                }
                if (this.f10500n0 != null) {
                    if (x0Var.k().c() <= this.f10500n0.Q.k().c()) {
                        x0Var.close();
                    } else {
                        x0 x0Var2 = this.f10499m0;
                        if (x0Var2 != null) {
                            x0Var2.close();
                        }
                        this.f10499m0 = x0Var;
                    }
                    return;
                }
                m0 m0Var = new m0(x0Var, this);
                this.f10500n0 = m0Var;
                q6.a b10 = b(m0Var);
                j0 j0Var = new j0(1, m0Var);
                b10.a(new i0.h(0, b10, j0Var), f2.g.w());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
