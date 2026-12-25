package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q5 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    public /* synthetic */ q5(int i10, int i11, int i12, boolean z3) {
        this.P = i12;
        this.Q = z3;
        switch (i12) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.R = i10;
                return;
            default:
                this.R = i11;
                return;
        }
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                w5.o(k2.s.G(1), this.R, rVar, this.Q);
                break;
            default:
                md.a(this.R, k2.s.G(1), rVar, this.Q);
                break;
        }
        return c8.a0.f1343a;
    }
}
