package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class yb implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ ag Q;

    public /* synthetic */ yb(ag agVar, int i10) {
        this.P = i10;
        this.Q = agVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        ag agVar = this.Q;
        switch (i10) {
            case 0:
                agVar.f1449a.g(ah.f1451a);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                agVar.f1449a.g(kh.f1878a);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                agVar.f1449a.g(ng.f1953a);
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                agVar.f1449a.g(ah.f1451a);
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                agVar.f1449a.g(kh.f1878a);
                return c8.a0.f1343a;
            case 5:
                agVar.f1449a.g(vg.f2307a);
                return c8.a0.f1343a;
            case 6:
                agVar.f1449a.g(gh.f1673a);
                return c8.a0.f1343a;
            case 7:
                r8.a aVar = agVar.f1450b;
                if (aVar != null) {
                    aVar.a();
                }
                return c8.a0.f1343a;
            case 8:
                agVar.f1449a.g(new jh(sn.f2190j0));
                return c8.a0.f1343a;
            default:
                agVar.f1449a.g(zg.f2442a);
                return c8.a0.f1343a;
        }
    }
}
