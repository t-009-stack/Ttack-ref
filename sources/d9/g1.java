package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 extends e1 {
    public final i1 T;
    public final h1 U;
    public final o V;
    public final Object W;

    public g1(i1 i1Var, h1 h1Var, o oVar, Object obj) {
        this.T = i1Var;
        this.U = h1Var;
        this.V = oVar;
        this.W = obj;
    }

    @Override // d9.e1
    public final boolean k() {
        return false;
    }

    @Override // d9.e1
    public final void l(Throwable th) {
        o oVar = this.V;
        o Z = i1.Z(oVar);
        i1 i1Var = this.T;
        h1 h1Var = this.U;
        Object obj = this.W;
        if (Z == null || !i1Var.i0(h1Var, Z, obj)) {
            h1Var.P.e(new i9.i(2), 2);
            o Z2 = i1.Z(oVar);
            if (Z2 != null && i1Var.i0(h1Var, Z2, obj)) {
                return;
            }
            i1Var.s(i1Var.L(h1Var, obj));
        }
    }
}
