package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d6 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.h1 Q;

    public /* synthetic */ d6(k2.h1 h1Var, int i10) {
        this.P = i10;
        this.Q = h1Var;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.i(0L);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                uk ukVar = uk.f2252a;
                long min = Math.min(this.Q.h(), System.currentTimeMillis());
                ukVar.getClass();
                uk.A.E(uk.f2253b[24], Long.valueOf(min));
                break;
            case Logger.VERBOSE /* 2 */:
                this.Q.i(System.currentTimeMillis());
                uk.f2252a.getClass();
                uk.A.E(uk.f2253b[24], 0L);
                break;
            default:
                this.Q.i(0L);
                break;
        }
        return c8.a0.f1343a;
    }
}
