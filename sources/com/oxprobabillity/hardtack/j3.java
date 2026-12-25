package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j3 implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ c2 Q;

    public /* synthetic */ j3(c2 c2Var) {
        this.Q = c2Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        Integer num = (Integer) obj2;
        switch (this.P) {
            case 0:
                int intValue = num.intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    x5.q(this.Q, rVar, 0);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                num.getClass();
                x5.q(this.Q, rVar, k2.s.G(1));
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ j3(c2 c2Var, int i10) {
        this.Q = c2Var;
    }
}
