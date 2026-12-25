package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d5 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    public /* synthetic */ d5(float f10, int i10, int i11, int i12) {
        this.P = i12;
        this.Q = f10;
        this.R = i10;
        this.S = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                w5.r(this.Q, rVar, k2.s.G(this.R | 1), this.S);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                w5.H(this.Q, rVar, k2.s.G(this.R | 1), this.S);
                break;
            default:
                e9.z(this.Q, rVar, k2.s.G(this.R | 1), this.S);
                break;
        }
        return c8.a0.f1343a;
    }
}
