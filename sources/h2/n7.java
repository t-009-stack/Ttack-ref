package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n7 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ l Q;
    public final /* synthetic */ y2.r R;
    public final /* synthetic */ g7 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;

    public /* synthetic */ n7(l lVar, y2.r rVar, g7 g7Var, boolean z3, int i10, int i11) {
        this.P = i11;
        this.Q = lVar;
        this.R = rVar;
        this.S = g7Var;
        this.T = z3;
        this.U = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                y7.o(k2.s.G(this.U | 1), this.Q, this.S, (k2.r) obj, this.R, this.T);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                y7.h(k2.s.G(this.U | 1), this.Q, this.S, (k2.r) obj, this.R, this.T);
                break;
            default:
                ((Integer) obj2).intValue();
                y7.c(k2.s.G(this.U | 1), this.Q, this.S, (k2.r) obj, this.R, this.T);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ n7(y2.r rVar, l lVar, g7 g7Var, boolean z3, int i10) {
        this.P = 2;
        this.R = rVar;
        this.Q = lVar;
        this.S = g7Var;
        this.T = z3;
        this.U = i10;
    }
}
