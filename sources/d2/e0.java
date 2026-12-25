package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e0 implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ h1 Q;
    public final /* synthetic */ s2.d R;
    public final /* synthetic */ d1 S;

    public /* synthetic */ e0(d1 d1Var, h1 h1Var, s2.d dVar) {
        this.S = d1Var;
        this.Q = h1Var;
        this.R = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    h1 h1Var = this.Q;
                    s2.d dVar = this.R;
                    d1 d1Var = this.S;
                    s1.m0.e(d1Var, s2.i.c(-284825865, new e0(h1Var, dVar, d1Var), rVar), rVar, 48);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                if ((intValue & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar.T(intValue & 1, z10)) {
                    k2.s.a(i1.f2697a.a(this.Q), s2.i.c(610483127, new g0(this.R, this.S), rVar), rVar, 56);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ e0(h1 h1Var, s2.d dVar, d1 d1Var) {
        this.Q = h1Var;
        this.R = dVar;
        this.S = d1Var;
    }
}
