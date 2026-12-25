package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v6 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ k2.z0 R;

    public /* synthetic */ v6(int i10, k2.z0 z0Var, boolean z3) {
        this.P = i10;
        this.Q = z3;
        this.R = z0Var;
    }

    @Override // r8.a
    public final Object a() {
        q qVar;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.z0 z0Var = this.R;
        boolean z3 = this.Q;
        switch (i10) {
            case 0:
                z0Var.setValue(Boolean.valueOf(!((Boolean) z0Var.getValue()).booleanValue()));
                if (z3) {
                    eo eoVar = eo.f1601a;
                    eo.g();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                z0Var.setValue(Boolean.valueOf(!((Boolean) z0Var.getValue()).booleanValue()));
                if (z3) {
                    eo eoVar2 = eo.f1601a;
                    eo.g();
                }
                return a0Var;
            default:
                if (z3) {
                    k2.j1 j1Var = qn.f2078a;
                    qVar = (q) z0Var.getValue();
                } else {
                    z0Var.setValue(qn.a());
                    qVar = q.T;
                }
                qn.b(qVar);
                return a0Var;
        }
    }
}
