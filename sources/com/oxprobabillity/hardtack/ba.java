package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ba implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ bg Q;

    public /* synthetic */ ba(bg bgVar, int i10) {
        this.P = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar = rd.f2111a;
                break;
        }
        this.Q = bgVar;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        bg bgVar = this.Q;
        switch (i10) {
            case 0:
                k2.j1 j1Var = rk.f2143a;
                rk.e(new ge(bgVar));
                return a0Var;
            default:
                rd rdVar = rd.f2111a;
                ka.a(2);
                rd.q(bgVar);
                return a0Var;
        }
    }
}
