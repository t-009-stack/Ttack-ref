package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class p4 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ r8.a S;
    public final /* synthetic */ int T;

    public /* synthetic */ p4(String str, String str2, r8.a aVar, int i10, int i11) {
        this.P = i11;
        this.Q = str;
        this.R = str2;
        this.S = aVar;
        this.T = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                w5.x(this.Q, this.R, this.S, rVar, k2.s.G(this.T | 1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                w5.L(this.Q, this.R, this.S, rVar, k2.s.G(this.T | 1));
                break;
            default:
                e9.F0(this.Q, this.R, this.S, rVar, k2.s.G(this.T | 1));
                break;
        }
        return c8.a0.f1343a;
    }
}
