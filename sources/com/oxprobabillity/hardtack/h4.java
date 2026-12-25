package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h4 implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ c8.e X;
    public final /* synthetic */ c8.e Y;

    public /* synthetic */ h4(String str, String str2, String str3, boolean z3, String str4, r8.a aVar, r8.a aVar2, int i10, int i11) {
        this.Q = str;
        this.U = str2;
        this.V = str3;
        this.R = z3;
        this.W = str4;
        this.X = aVar;
        this.Y = aVar2;
        this.S = i10;
        this.T = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                w5.a((String) this.Q, (String) this.U, (String) this.V, this.R, (String) this.W, (r8.a) this.X, (r8.a) this.Y, (k2.r) obj, k2.s.G(this.S | 1), this.T);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                w5.s((String) this.Q, this.R, (r8.f) this.U, (l1.w) this.V, (r8.e) this.W, (r8.e) this.X, (r8.c) this.Y, (k2.r) obj, k2.s.G(this.S | 1), this.T);
                break;
            default:
                ((Integer) obj2).getClass();
                h2.g5.g((r8.a) this.X, (y2.r) this.Q, this.R, (f3.o0) this.U, (h2.u) this.V, (j1.j1) this.W, (s2.d) this.Y, (k2.r) obj, k2.s.G(this.S | 1), this.T);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ h4(String str, boolean z3, r8.f fVar, l1.w wVar, r8.e eVar, r8.e eVar2, r8.c cVar, int i10, int i11) {
        this.Q = str;
        this.R = z3;
        this.U = fVar;
        this.V = wVar;
        this.W = eVar;
        this.X = eVar2;
        this.Y = cVar;
        this.S = i10;
        this.T = i11;
    }

    public /* synthetic */ h4(r8.a aVar, y2.r rVar, boolean z3, f3.o0 o0Var, h2.u uVar, j1.j1 j1Var, s2.d dVar, int i10, int i11) {
        this.X = aVar;
        this.Q = rVar;
        this.R = z3;
        this.U = o0Var;
        this.V = uVar;
        this.W = j1Var;
        this.Y = dVar;
        this.S = i10;
        this.T = i11;
    }
}
