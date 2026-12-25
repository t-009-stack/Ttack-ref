package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g6 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ double Q;

    public /* synthetic */ g6(double d10, int i10) {
        this.P = i10;
        this.Q = d10;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                uk ukVar = uk.f2252a;
                double max = Math.max(0.8d, this.Q - 0.1d);
                ukVar.getClass();
                uk.f2276z.E(uk.f2253b[23], Double.valueOf(max));
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                uk ukVar2 = uk.f2252a;
                double min = Math.min(2.2d, this.Q + 0.1d);
                ukVar2.getClass();
                uk.f2276z.E(uk.f2253b[23], Double.valueOf(min));
                return c8.a0.f1343a;
            default:
                return Double.valueOf(this.Q);
        }
    }
}
