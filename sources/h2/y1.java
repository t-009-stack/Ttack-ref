package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y1 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ r2 Q;
    public final /* synthetic */ a1 R;

    public /* synthetic */ y1(r2 r2Var, a1 a1Var, int i10) {
        this.P = i10;
        this.Q = r2Var;
        this.R = a1Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    c1.f4101a.b(this.Q.a(), j1.d.y(y2.o.f9663a, q2.e), this.R.f4046b, rVar, 3120);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    y2.r y5 = j1.d.y(y2.o.f9663a, q2.f4327d);
                    r2 r2Var = this.Q;
                    int a10 = r2Var.a();
                    boolean g5 = rVar2.g(r2Var);
                    Object Q = rVar2.Q();
                    if (g5 || Q == k2.m.f5607a) {
                        Q = new z1(r2Var, 0);
                        rVar2.m0(Q);
                    }
                    q2.f(y5, a10, (r8.c) Q, this.R, rVar2, 6);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }
}
