package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class un implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ un(long j7, r8.a aVar, r8.c cVar, int i10) {
        this.Q = j7;
        this.R = aVar;
        this.S = cVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                int G = k2.s.G(433);
                nn.t(this.Q, (r8.a) this.R, (r8.c) this.S, (k2.r) obj, G);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                int G2 = k2.s.G(49);
                nn.q((String) this.R, this.Q, (j1.b1) this.S, (k2.r) obj, G2);
                break;
            default:
                ((Integer) obj2).getClass();
                int G3 = k2.s.G(1);
                s1.a.a((d2.p) this.R, (y2.r) this.S, this.Q, (k2.r) obj, G3);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ un(d2.p pVar, y2.r rVar, long j7, int i10) {
        this.R = pVar;
        this.S = rVar;
        this.Q = j7;
    }

    public /* synthetic */ un(String str, long j7, j1.b1 b1Var, int i10) {
        this.R = str;
        this.Q = j7;
        this.S = b1Var;
    }
}
