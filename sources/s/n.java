package s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ b0 Q;

    public /* synthetic */ n(b0 b0Var, int i10) {
        this.P = i10;
        this.Q = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        b0 b0Var = this.Q;
        switch (i10) {
            case 0:
                b0Var.f8070n0 = false;
                b0Var.f8069m0 = false;
                b0Var.w("OpenCameraConfigAndClose is done, state: ".concat(y.i(b0Var.A0)), null);
                int h6 = y.h(b0Var.A0);
                if (h6 != 1 && h6 != 5) {
                    if (h6 != 7) {
                        b0Var.w("OpenCameraConfigAndClose finished while in state: ".concat(y.i(b0Var.A0)), null);
                        return;
                    }
                    int i11 = b0Var.Z;
                    if (i11 != 0) {
                        b0Var.w("OpenCameraConfigAndClose in error: ".concat(b0.y(i11)), null);
                        b0Var.W.b();
                        return;
                    } else {
                        b0Var.L(false);
                        return;
                    }
                }
                f2.c.m(null, b0Var.f8061e0.isEmpty());
                b0Var.x();
                return;
            default:
                b0Var.w("Camera is removed. Updating state and cleaning up.", null);
                if (b0Var.A0 != 2 && b0Var.A0 != 1) {
                    z.e eVar = new z.e(8, null);
                    b0Var.U.I(f0.b0.S, eVar);
                    b0Var.H(2, eVar, true);
                    b0Var.W.a();
                    b0Var.f8081z0.r();
                    if (b0Var.Y != null) {
                        b0Var.t();
                        return;
                    } else {
                        b0Var.x();
                        return;
                    }
                }
                return;
        }
    }
}
