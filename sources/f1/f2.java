package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f2 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ j2 Q;

    public /* synthetic */ f2(j2 j2Var, int i10) {
        this.P = i10;
        this.Q = j2Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        j2 j2Var = this.Q;
        switch (i10) {
            case 0:
                return Boolean.valueOf(j2Var.f9666c0);
            default:
                d3.c0 c0Var = j2Var.E0;
                if (!c0Var.P.f9666c0) {
                    return null;
                }
                d3.a0 T0 = c0Var.T0();
                if (!T0.a()) {
                    return null;
                }
                if (T0.b()) {
                    return c0Var.R0(null);
                }
                d3.c0 g5 = ((d3.p) ((y3.t) x3.l.w(c0Var)).getFocusOwner()).g();
                if (g5 == null) {
                    return null;
                }
                return g5.R0(x3.l.u(c0Var));
        }
    }
}
