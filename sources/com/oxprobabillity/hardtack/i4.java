package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i4 implements r8.a {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ i4(int i10, r8.c cVar, boolean z3) {
        this.Q = z3;
        this.S = cVar;
        this.R = i10;
    }

    @Override // r8.a
    public final Object a() {
        int i10;
        switch (this.P) {
            case 0:
                r8.c cVar = (r8.c) this.S;
                if (!this.Q) {
                    ka.a(2);
                    cVar.g(Integer.valueOf(this.R));
                }
                return c8.a0.f1343a;
            default:
                k2.g1 g1Var = (k2.g1) this.S;
                if (this.Q) {
                    i10 = -1;
                } else {
                    i10 = this.R;
                }
                g1Var.i(i10);
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ i4(boolean z3, int i10, k2.g1 g1Var) {
        this.Q = z3;
        this.R = i10;
        this.S = g1Var;
    }
}
