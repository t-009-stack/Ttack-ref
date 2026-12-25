package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ca implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.a Q;
    public final /* synthetic */ int R;

    public /* synthetic */ ca(int i10, int i11, r8.a aVar) {
        this.P = i11;
        this.Q = aVar;
        this.R = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        k2.r rVar = (k2.r) obj;
        Integer num = (Integer) obj2;
        switch (this.P) {
            case 0:
                num.intValue();
                e9.y(this.Q, rVar, k2.s.G(this.R | 1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                num.getClass();
                e9.Z(this.Q, rVar, k2.s.G(1), this.R);
                break;
            case Logger.VERBOSE /* 2 */:
                num.intValue();
                e9.E0(this.Q, rVar, k2.s.G(this.R | 1));
                break;
            case Logger.DEBUG /* 3 */:
                num.getClass();
                e9.o(this.Q, rVar, k2.s.G(1), this.R);
                break;
            case Logger.INFO /* 4 */:
                num.getClass();
                e9.o(this.Q, rVar, k2.s.G(1), this.R);
                break;
            default:
                num.intValue();
                e9.J0(this.Q, rVar, k2.s.G(this.R | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ ca(r8.a aVar, int i10, int i11, int i12) {
        this.P = i12;
        this.Q = aVar;
        this.R = i11;
    }
}
