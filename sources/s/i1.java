package s;

import java.util.LinkedHashSet;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i1 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ k1 Q;
    public final /* synthetic */ k1 R;

    public /* synthetic */ i1(k1 k1Var, k1 k1Var2, int i10) {
        this.P = i10;
        this.Q = k1Var;
        this.R = k1Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                k1 k1Var = this.Q;
                k1 k1Var2 = this.R;
                b1 b1Var = k1Var.f8159b;
                synchronized (b1Var.f8084c) {
                    ((LinkedHashSet) b1Var.f8085d).remove(k1Var);
                    ((LinkedHashSet) b1Var.e).remove(k1Var);
                }
                k1Var.g(k1Var2);
                if (k1Var.f8162f != null) {
                    Objects.requireNonNull(k1Var.e);
                    k1Var.e.c(k1Var2);
                    return;
                } else {
                    f2.c.T("SyncCaptureSessionBase", "[" + k1Var + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
                    return;
                }
            default:
                k1 k1Var3 = this.Q;
                k1 k1Var4 = this.R;
                Objects.requireNonNull(k1Var3.e);
                k1Var3.e.g(k1Var4);
                return;
        }
    }
}
