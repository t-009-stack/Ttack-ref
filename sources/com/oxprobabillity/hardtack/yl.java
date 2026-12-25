package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class yl implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ r8.a Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ yl(String str, String str2, String str3, boolean z3, r8.a aVar, int i10) {
        this.R = str;
        this.U = str2;
        this.V = str3;
        this.S = z3;
        this.Q = aVar;
        this.T = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                jm.a((String) this.R, (String) this.U, (String) this.V, this.S, this.Q, (k2.r) obj, k2.s.G(this.T | 1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                int G = k2.s.G(1);
                h2.q2.h(this.Q, (k3.e) this.U, (String) this.R, (y2.r) this.V, this.S, (k2.r) obj, G, this.T);
                break;
            default:
                ((Integer) obj2).getClass();
                h2.y7.l(this.S, (r1.d) this.R, this.Q, (h2.g7) this.U, (s2.d) this.V, (k2.r) obj, k2.s.G(this.T | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ yl(r8.a aVar, k3.e eVar, String str, y2.r rVar, boolean z3, int i10, int i11) {
        this.Q = aVar;
        this.U = eVar;
        this.R = str;
        this.V = rVar;
        this.S = z3;
        this.T = i11;
    }

    public /* synthetic */ yl(boolean z3, r1.d dVar, r8.a aVar, h2.g7 g7Var, s2.d dVar2, int i10) {
        this.S = z3;
        this.R = dVar;
        this.Q = aVar;
        this.U = g7Var;
        this.V = dVar2;
        this.T = i10;
    }
}
