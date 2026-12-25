package j1;

import android.os.Build;
import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 extends l5.a0 implements Runnable, l5.g, View.OnAttachStateChangeListener {
    public final f2 R;
    public boolean S;
    public boolean T;
    public l5.y0 U;

    public t0(f2 f2Var) {
        super(!f2Var.f4988t ? 1 : 0);
        this.R = f2Var;
    }

    @Override // l5.a0
    public final void b(l5.h0 h0Var) {
        this.S = false;
        this.T = false;
        l5.y0 y0Var = this.U;
        if (h0Var.f6203a.b() > 0 && y0Var != null) {
            l5.u0 u0Var = y0Var.f6240a;
            f2 f2Var = this.R;
            f2Var.f4987s.f(d.H(u0Var.g(8)));
            f2Var.f4986r.f(d.H(u0Var.g(8)));
            f2.b(f2Var, y0Var);
        }
        this.U = null;
    }

    @Override // l5.a0
    public final void c(l5.h0 h0Var) {
        this.S = true;
        this.T = true;
    }

    @Override // l5.a0
    public final l5.y0 d(l5.y0 y0Var, List list) {
        f2 f2Var = this.R;
        f2.b(f2Var, y0Var);
        if (f2Var.f4988t) {
            return l5.y0.f6239b;
        }
        return y0Var;
    }

    @Override // l5.a0
    public final l0.a e(l5.h0 h0Var, l0.a aVar) {
        this.S = false;
        return aVar;
    }

    @Override // l5.g
    public final l5.y0 h(View view, l5.y0 y0Var) {
        this.U = y0Var;
        f2 f2Var = this.R;
        d2 d2Var = f2Var.f4986r;
        l5.u0 u0Var = y0Var.f6240a;
        d2Var.f(d.H(u0Var.g(8)));
        if (this.S) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.T) {
            f2Var.f4987s.f(d.H(u0Var.g(8)));
            f2.b(f2Var, y0Var);
        }
        if (f2Var.f4988t) {
            return l5.y0.f6239b;
        }
        return y0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.S) {
            this.S = false;
            this.T = false;
            l5.y0 y0Var = this.U;
            if (y0Var != null) {
                f2 f2Var = this.R;
                f2Var.f4987s.f(d.H(y0Var.f6240a.g(8)));
                f2.b(f2Var, y0Var);
                this.U = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
