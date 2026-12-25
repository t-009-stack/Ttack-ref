package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u2 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ w2 Q;

    public /* synthetic */ u2(w2 w2Var, int i10) {
        this.P = i10;
        this.Q = w2Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        w2 w2Var = this.Q;
        switch (i10) {
            case 0:
                if (((f5) x3.l.h(w2Var, h5.f4164a)) == null) {
                    g2.a aVar = w2Var.f4419j0;
                    if (aVar != null) {
                        w2Var.P0(aVar);
                    }
                    w2Var.f4419j0 = null;
                } else if (w2Var.f4419j0 == null) {
                    v2 v2Var = new v2(0, w2Var);
                    u2 u2Var = new u2(w2Var, 1);
                    h1.k kVar = w2Var.f4415f0;
                    boolean z3 = w2Var.f4416g0;
                    float f10 = w2Var.f4417h0;
                    b1.y1 y1Var = g2.f.f3800a;
                    g2.a aVar2 = new g2.a(kVar, z3, f10, v2Var, u2Var);
                    w2Var.O0(aVar2);
                    w2Var.f4419j0 = aVar2;
                }
                return c8.a0.f1343a;
            default:
                return g5.f4149a;
        }
    }
}
