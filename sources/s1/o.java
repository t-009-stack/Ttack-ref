package s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ k1 Q;
    public final /* synthetic */ r8.c R;

    public /* synthetic */ o(k1 k1Var, r8.c cVar, int i10) {
        this.P = i10;
        this.Q = k1Var;
        this.R = cVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                i4.l0 l0Var = (i4.l0) obj;
                k1 k1Var = this.Q;
                if (k1Var != null) {
                    k1Var.f8358a.setValue(l0Var);
                }
                r8.c cVar = this.R;
                if (cVar != null) {
                    cVar.g(l0Var);
                }
                return c8.a0.f1343a;
            default:
                k1 k1Var2 = this.Q;
                w2.p pVar = k1Var2.f8360c;
                r8.c cVar2 = this.R;
                pVar.add(cVar2);
                return new b1.l0(9, k1Var2, cVar2);
        }
    }
}
