package s;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ a8.u0 Q;

    public /* synthetic */ x(a8.u0 u0Var, int i10) {
        this.P = i10;
        this.Q = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        a8.u0 u0Var = this.Q;
        switch (i10) {
            case 0:
                if (!((AtomicBoolean) u0Var.Q).getAndSet(true)) {
                    ((b0) ((l0.a) u0Var.S).R).R.execute(new x(u0Var, 1));
                    return;
                }
                return;
            default:
                if (((b0) ((l0.a) u0Var.S).R).A0 != 9) {
                    b0 b0Var = (b0) ((l0.a) u0Var.S).R;
                    b0Var.w("Camera skip reopen at state: ".concat(y.i(b0Var.A0)), null);
                    return;
                } else {
                    ((b0) ((l0.a) u0Var.S).R).w("Camera onError timeout, reopen it.", null);
                    ((b0) ((l0.a) u0Var.S).R).G(8);
                    ((b0) ((l0.a) u0Var.S).R).W.b();
                    return;
                }
        }
    }
}
