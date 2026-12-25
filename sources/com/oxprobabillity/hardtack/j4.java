package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j4 implements r8.e {
    public final /* synthetic */ int P = 2;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ j4(String str, String str2, String str3, int i10, r8.c cVar, int i11, int i12) {
        this.U = str;
        this.V = str2;
        this.Q = str3;
        this.R = i10;
        this.W = cVar;
        this.S = i11;
        this.T = i12;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                w5.C((List) this.U, this.R, (y2.r) this.Q, (List) this.V, (r8.c) this.W, (k2.r) obj, k2.s.G(this.S | 1), this.T);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                w5.i((String) this.U, (y2.r) this.Q, (i4.p0) this.V, this.R, (t4.k) this.W, (k2.r) obj, k2.s.G(this.S | 1), this.T);
                break;
            default:
                ((Integer) obj2).getClass();
                w5.q((String) this.U, (String) this.V, (String) this.Q, this.R, (r8.c) this.W, (k2.r) obj, k2.s.G(this.S | 1), this.T);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ j4(String str, y2.r rVar, i4.p0 p0Var, int i10, t4.k kVar, int i11, int i12) {
        this.U = str;
        this.Q = rVar;
        this.V = p0Var;
        this.R = i10;
        this.W = kVar;
        this.S = i11;
        this.T = i12;
    }

    public /* synthetic */ j4(List list, int i10, y2.r rVar, List list2, r8.c cVar, int i11, int i12) {
        this.U = list;
        this.R = i10;
        this.Q = rVar;
        this.V = list2;
        this.W = cVar;
        this.S = i11;
        this.T = i12;
    }
}
