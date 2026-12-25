package f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class k1 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ a8.u0 Q;

    public /* synthetic */ k1(a8.u0 u0Var, int i10) {
        this.P = i10;
        this.Q = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                a8.u0 u0Var = this.Q;
                l1 l1Var = (l1) u0Var.S;
                if (l1Var != null) {
                    ((androidx.lifecycle.b0) u0Var.R).g(l1Var);
                    return;
                }
                return;
            default:
                a8.u0 u0Var2 = this.Q;
                if (((l1) u0Var2.S) == null) {
                    u0Var2.S = new l1(0, u0Var2);
                }
                ((androidx.lifecycle.b0) u0Var2.R).d((l1) u0Var2.S);
                return;
        }
    }
}
