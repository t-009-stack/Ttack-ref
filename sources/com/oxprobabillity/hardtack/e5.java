package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e5 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ d1.t1 Q;

    public /* synthetic */ e5(d1.t1 t1Var, int i10) {
        this.P = i10;
        this.Q = t1Var;
    }

    @Override // r8.a
    public final Object a() {
        boolean z3;
        boolean z10;
        boolean z11;
        switch (this.P) {
            case 0:
                if (this.Q.f2593a.h() > 90) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                d1.t1 t1Var = this.Q;
                if (t1Var.f2593a.h() < t1Var.e.h()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                if (this.Q.f2593a.h() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
        }
    }
}
