package d8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends b {
    public int R;
    public int S;
    public final /* synthetic */ g0 T;

    public f0(g0 g0Var) {
        this.T = g0Var;
        this.R = g0Var.S;
        this.S = g0Var.R;
    }

    @Override // d8.b
    public final void a() {
        int i10 = this.R;
        if (i10 == 0) {
            this.P = 2;
            return;
        }
        g0 g0Var = this.T;
        Object[] objArr = g0Var.P;
        int i11 = this.S;
        this.Q = objArr[i11];
        this.P = 1;
        this.S = (i11 + 1) % g0Var.Q;
        this.R = i10 - 1;
    }
}
