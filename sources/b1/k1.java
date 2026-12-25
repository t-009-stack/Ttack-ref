package b1;

import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k1 implements u2 {
    public final o1 P;
    public r8.c Q;
    public s8.k R;
    public final /* synthetic */ l1 S;

    /* JADX WARN: Multi-variable type inference failed */
    public k1(l1 l1Var, o1 o1Var, r8.c cVar, r8.c cVar2) {
        this.S = l1Var;
        this.P = o1Var;
        this.Q = cVar;
        this.R = (s8.k) cVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [s8.k, r8.c] */
    /* JADX WARN: Type inference failed for: r1v4, types: [s8.k, r8.c] */
    public final void a(m1 m1Var) {
        Object g5 = this.R.g(m1Var.c());
        boolean g10 = this.S.f641c.g();
        o1 o1Var = this.P;
        if (g10) {
            o1Var.f(this.R.g(m1Var.b()), g5, (b0) this.Q.g(m1Var));
        } else {
            o1Var.g(g5, (b0) this.Q.g(m1Var));
        }
    }

    @Override // k2.u2
    public final Object getValue() {
        a(this.S.f641c.f());
        return this.P.W.getValue();
    }
}
