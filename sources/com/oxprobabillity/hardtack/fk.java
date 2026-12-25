package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class fk implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;

    public /* synthetic */ fk(int i10, String str, String str2, String str3) {
        this.P = i10;
        this.Q = str;
        this.R = str2;
        this.S = str3;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        switch (this.P) {
            case 0:
                t3 t3Var = (t3) obj;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("it", t3Var);
                lk.d(this.Q, t3Var, this.R, this.S, (k2.r) obj2, (intValue << 3) & 112);
                return c8.a0.f1343a;
            default:
                r8.a aVar = (r8.a) obj;
                k2.r rVar = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("it", aVar);
                if ((intValue2 & 6) == 0) {
                    if (rVar.i(aVar)) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    intValue2 |= i10;
                }
                if ((intValue2 & 19) != 18) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue2 & 1, z3)) {
                    nn.p(this.Q, this.R, this.S, aVar, rVar, (intValue2 << 9) & 7168);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
        }
    }
}
