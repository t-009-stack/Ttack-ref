package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u6 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.f1 Q;

    public /* synthetic */ u6(k2.f1 f1Var, int i10) {
        this.P = i10;
        this.Q = f1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.f1 f1Var = this.Q;
        float floatValue = ((Float) obj).floatValue();
        switch (i10) {
            case 0:
                f1Var.i(floatValue);
                eo eoVar = eo.f1601a;
                if (eo.d() && eo.b() == null) {
                    eo.f(floatValue, true);
                }
                return a0Var;
            default:
                f1Var.i(floatValue);
                return a0Var;
        }
    }
}
