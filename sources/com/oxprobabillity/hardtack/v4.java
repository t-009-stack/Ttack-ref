package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v4 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ v3.c1 Q;
    public final /* synthetic */ int R;

    public /* synthetic */ v4(int i10, int i11, v3.c1 c1Var) {
        this.P = i11;
        this.Q = c1Var;
        this.R = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        v3.b1 b1Var = (v3.b1) obj;
        switch (this.P) {
            case 0:
                s8.j.f("$this$layout", b1Var);
                b1Var.g(this.Q, -this.R, 0, 0.0f);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                b1Var.g(this.Q, 0, -this.R, 0.0f);
                break;
            default:
                b1Var.g(this.Q, -this.R, 0, 0.0f);
                break;
        }
        return c8.a0.f1343a;
    }
}
