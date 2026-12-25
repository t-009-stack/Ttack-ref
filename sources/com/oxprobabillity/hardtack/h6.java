package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h6 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.g1 Q;

    public /* synthetic */ h6(k2.g1 g1Var, int i10) {
        this.P = i10;
        this.Q = g1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.i(((Integer) obj).intValue());
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.i(((Integer) obj).intValue());
                break;
            case Logger.VERBOSE /* 2 */:
                this.Q.i(((Integer) obj).intValue());
                break;
            case Logger.DEBUG /* 3 */:
                this.Q.i(u8.b.I(((Float) obj).floatValue()));
                break;
            default:
                this.Q.i(((Integer) obj).intValue());
                break;
        }
        return c8.a0.f1343a;
    }
}
