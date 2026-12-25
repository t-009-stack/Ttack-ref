package n0;

import z.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ n1 Q;

    public /* synthetic */ b(n1 n1Var, int i10) {
        this.P = i10;
        this.Q = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        n1 n1Var = this.Q;
        switch (i10) {
            case 0:
                n1Var.c();
                return;
            default:
                n1Var.f10505f.cancel(true);
                return;
        }
    }
}
