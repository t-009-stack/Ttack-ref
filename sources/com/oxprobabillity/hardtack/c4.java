package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c4 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ c4(h1 h1Var, y2.r rVar, boolean z3, int i10, int i11) {
        this.P = 1;
        this.T = h1Var;
        this.U = rVar;
        this.Q = z3;
        this.R = i10;
        this.S = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                w5.b((String) this.T, this.Q, (r8.f) this.U, (k2.r) obj, k2.s.G(this.R | 1), this.S);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                w5.f((h1) this.T, (y2.r) this.U, this.Q, (k2.r) obj, k2.s.G(this.R | 1), this.S);
                break;
            default:
                ((Integer) obj2).getClass();
                e9.s0((y7.r) this.T, this.Q, (r8.c) this.U, (k2.r) obj, k2.s.G(this.R | 1), this.S);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ c4(Object obj, boolean z3, c8.e eVar, int i10, int i11, int i12) {
        this.P = i12;
        this.T = obj;
        this.Q = z3;
        this.U = eVar;
        this.R = i10;
        this.S = i11;
    }
}
