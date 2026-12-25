package s;

import f0.d2;
import f0.g2;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements i0.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ t0 Q;
    public final /* synthetic */ b0 R;

    public /* synthetic */ u(b0 b0Var, t0 t0Var, int i10) {
        this.P = i10;
        this.R = b0Var;
        this.Q = t0Var;
    }

    @Override // i0.c
    public final void v(Throwable th) {
        switch (this.P) {
            case 0:
                return;
            default:
                g2 g2Var = null;
                if (th instanceof f0.v0) {
                    b0 b0Var = this.R;
                    f0.w0 w0Var = ((f0.v0) th).P;
                    Iterator it = b0Var.P.j().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            g2 g2Var2 = (g2) it.next();
                            if (g2Var2.b().contains(w0Var)) {
                                g2Var = g2Var2;
                            }
                        }
                    }
                    if (g2Var != null) {
                        b0 b0Var2 = this.R;
                        h0.e N = f2.g.N();
                        d2 d2Var = g2Var.f3193f;
                        if (d2Var != null) {
                            b0Var2.w("Posting surface closed", new Throwable());
                            N.execute(new a3.d(25, d2Var, g2Var));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (th instanceof CancellationException) {
                    this.R.w("Unable to configure camera cancelled", null);
                    return;
                }
                if (this.R.A0 == 10) {
                    this.R.H(10, new z.e(4, th), true);
                }
                f2.c.v("Camera2CameraImpl", "Unable to configure camera " + this.R, th);
                b0 b0Var3 = this.R;
                if (b0Var3.f8057a0 == this.Q) {
                    b0Var3.F();
                    return;
                }
                return;
        }
    }

    @Override // i0.c
    public final void x(Object obj) {
        switch (this.P) {
            case 0:
                this.R.f8061e0.remove(this.Q);
                int h6 = y.h(this.R.A0);
                if (h6 != 1 && h6 != 5) {
                    if (h6 == 6 || (h6 == 7 && this.R.Z != 0)) {
                        this.R.w("Camera reopen required. Checking if the current camera can be closed safely.", null);
                    } else {
                        return;
                    }
                }
                if (this.R.f8061e0.isEmpty()) {
                    b0 b0Var = this.R;
                    if (b0Var.Y != null) {
                        b0Var.w("closing camera", null);
                        this.R.Y.close();
                        this.R.Y = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (this.R.f8064h0.b() == 2 && this.R.A0 == 10) {
                    this.R.G(11);
                    return;
                }
                return;
        }
    }

    private final void a(Throwable th) {
    }
}
