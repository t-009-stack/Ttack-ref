package u0;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import f0.x0;
import java.util.Objects;
import z.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements SurfaceHolder.Callback {
    public Size P;
    public n1 Q;
    public n1 R;
    public x0 S;
    public Size T;
    public boolean U = false;
    public boolean V = false;
    public final /* synthetic */ r W;

    public q(r rVar) {
        this.W = rVar;
    }

    public final void a() {
        x0 x0Var;
        if (this.Q != null) {
            f2.c.q("SurfaceViewImpl", "Request canceled: " + this.Q);
            if (this.Q.c() && (x0Var = this.S) != null) {
                x0Var.c();
            }
        }
    }

    public final boolean b() {
        r rVar = this.W;
        Surface surface = rVar.e.getHolder().getSurface();
        if (!this.U && this.Q != null && Objects.equals(this.P, this.T)) {
            f2.c.q("SurfaceViewImpl", "Surface set on Preview.");
            x0 x0Var = this.S;
            n1 n1Var = this.Q;
            Objects.requireNonNull(n1Var);
            n1Var.a(surface, rVar.e.getContext().getMainExecutor(), new e0.d(2, x0Var));
            this.U = true;
            rVar.f8652d = true;
            rVar.f();
            return true;
        }
        return false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        f2.c.q("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
        this.T = new Size(i11, i12);
        b();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        n1 n1Var;
        f2.c.q("SurfaceViewImpl", "Surface created.");
        if (this.V && (n1Var = this.R) != null) {
            n1Var.c();
            n1Var.f10508i.a(null);
            this.R = null;
            this.V = false;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        f2.c.q("SurfaceViewImpl", "Surface destroyed.");
        if (this.U) {
            if (this.Q != null) {
                f2.c.q("SurfaceViewImpl", "Surface closed " + this.Q);
                this.Q.f10510k.a();
            }
        } else {
            a();
        }
        this.V = true;
        n1 n1Var = this.Q;
        if (n1Var != null) {
            this.R = n1Var;
        }
        this.U = false;
        this.Q = null;
        this.S = null;
        this.T = null;
        this.P = null;
    }
}
