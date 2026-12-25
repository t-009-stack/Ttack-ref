package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class tn implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ h2.a8 Q;

    public /* synthetic */ tn(h2.a8 a8Var, int i10) {
        this.P = i10;
        this.Q = a8Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    w5.G(s2.i.c(2075900757, new tn(this.Q, 1), rVar), rVar, 6);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    h2.y7.j(this.Q, null, null, 0, rVar2, 0);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }
}
