package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ a8.j0 Q;

    public /* synthetic */ u1(a8.j0 j0Var, int i10) {
        this.P = i10;
        this.Q = j0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                a8.e0 e0Var = (a8.e0) obj;
                s8.j.f("e", e0Var);
                d9.z.r(h7.f1718b, null, null, new b2.n(this.Q, e0Var, null, 2), 3);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                d9.z.r(h7.f1718b, null, null, new g2(this.Q, ((Boolean) obj).booleanValue(), null), 3);
                break;
            default:
                z7.o oVar = (z7.o) obj;
                s8.j.f("s", oVar);
                d9.z.r(h7.f1718b, null, null, new b2.n(this.Q, oVar, null, 3), 3);
                break;
        }
        return c8.a0.f1343a;
    }
}
