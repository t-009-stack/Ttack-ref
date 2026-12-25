package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 extends s8.k implements r8.a {
    public final /* synthetic */ n0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ q1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var, long j7, long j9, q1 q1Var) {
        super(0);
        this.Q = n0Var;
        this.R = j7;
        this.S = j9;
        this.T = q1Var;
    }

    @Override // r8.a
    public final Object a() {
        n0 n0Var = this.Q;
        n0Var.I0().P = false;
        n0Var.I0().Q = this.R;
        n0Var.I0().R = this.S;
        r8.c f10 = this.T.P.f();
        if (f10 != null) {
            f10.g(n0Var.I0());
        }
        return c8.a0.f1343a;
    }
}
