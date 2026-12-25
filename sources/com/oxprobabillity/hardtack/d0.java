package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d0 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ v0 Q;

    public /* synthetic */ d0(v0 v0Var, int i10) {
        this.P = i10;
        this.Q = v0Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                d9.z.r(h7.f1718b, null, null, new b2.c(this.Q, ((Integer) obj).intValue(), (List) obj2, (h8.c) null), 3);
                break;
            default:
                d9.z.r(h7.f1718b, null, null, new e0(this.Q, (Integer) obj, (String) obj2, null, 0), 3);
                break;
        }
        return c8.a0.f1343a;
    }
}
