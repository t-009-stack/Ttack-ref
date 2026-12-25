package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q4 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ q4(h2.c1 c1Var, Long l10, int i10, h2.h1 h1Var, y2.r rVar, long j7, int i11) {
        this.P = 2;
        this.Q = c1Var;
        this.S = l10;
        this.U = i10;
        this.T = h1Var;
        this.V = rVar;
        this.R = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                int G = k2.s.G(1);
                w5.c((String) this.Q, (String) this.S, (String) this.T, this.R, (y2.r) this.V, (k2.r) obj, G, this.U);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                lk.e((String) this.Q, this.R, (String) this.S, (String) this.T, (r8.a) this.V, (k2.r) obj, k2.s.G(this.U | 1));
                break;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                int G2 = k2.s.G(199681);
                ((h2.c1) this.Q).a((Long) this.S, this.U, (h2.h1) this.T, (y2.r) this.V, this.R, (k2.r) obj, G2);
                break;
            default:
                ((Integer) obj2).getClass();
                h2.g5.f((r8.a) this.Q, this.R, (h2.j4) this.S, (b1.d) this.T, (s2.d) this.V, (k2.r) obj, k2.s.G(this.U | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ q4(Object obj, long j7, Object obj2, Object obj3, c8.e eVar, int i10, int i11) {
        this.P = i11;
        this.Q = obj;
        this.R = j7;
        this.S = obj2;
        this.T = obj3;
        this.V = eVar;
        this.U = i10;
    }

    public /* synthetic */ q4(String str, String str2, String str3, long j7, y2.r rVar, int i10, int i11) {
        this.P = 0;
        this.Q = str;
        this.S = str2;
        this.T = str3;
        this.R = j7;
        this.V = rVar;
        this.U = i11;
    }
}
