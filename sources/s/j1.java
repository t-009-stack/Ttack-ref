package s;

import android.hardware.camera2.CameraCaptureSession;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j1 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ k1 Q;

    public /* synthetic */ j1(k1 k1Var, int i10) {
        this.P = i10;
        this.Q = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        k1 k1Var = this.Q;
        switch (i10) {
            case 0:
                k1Var.g(k1Var);
                return;
            default:
                k1Var.k("Session call super.close()");
                f2.c.j("Need to call openCaptureSession before using this API.", k1Var.f8162f);
                b1 b1Var = k1Var.f8159b;
                synchronized (b1Var.f8084c) {
                    ((LinkedHashSet) b1Var.e).add(k1Var);
                }
                ((CameraCaptureSession) ((l0.a) k1Var.f8162f.Q).Q).close();
                k1Var.f8160c.execute(new j1(k1Var, 0));
                return;
        }
    }
}
