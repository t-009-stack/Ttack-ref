package n0;

import f0.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ w0 Q;

    public /* synthetic */ g(w0 w0Var, int i10) {
        this.P = i10;
        this.Q = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        w0 w0Var = this.Q;
        switch (i10) {
            case 0:
                w0Var.a();
                return;
            default:
                w0Var.b();
                return;
        }
    }
}
