package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u4 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ s2.d Q;

    public /* synthetic */ u4(s2.d dVar) {
        this.P = 5;
        this.Q = dVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0006. Please report as an issue. */
    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        Integer num = (Integer) obj2;
        switch (this.P) {
            case 0:
                num.getClass();
                w5.P(this.Q, rVar, k2.s.G(7));
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                num.getClass();
                w5.G(this.Q, rVar, k2.s.G(7));
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                num.getClass();
                e9.q0(this.Q, rVar, k2.s.G(7));
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                num.getClass();
                nn.o(this.Q, rVar, k2.s.G(7));
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                num.getClass();
                h2.p5.a(this.Q, rVar, k2.s.G(55));
                return c8.a0.f1343a;
            case 5:
                int intValue = num.intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    this.Q.c(j1.o0.f5038a, rVar, 6);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                num.getClass();
                n1.m.c(this.Q, rVar, k2.s.G(7));
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ u4(s2.d dVar, int i10, int i11) {
        this.P = i11;
        this.Q = dVar;
    }
}
