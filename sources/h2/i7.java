package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i7 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ y2.r Q;
    public final /* synthetic */ a8 R;
    public final /* synthetic */ g7 S;
    public final /* synthetic */ int T;

    public /* synthetic */ i7(a8 a8Var, y2.r rVar, g7 g7Var, int i10, int i11) {
        this.P = 2;
        this.R = a8Var;
        this.Q = rVar;
        this.S = g7Var;
        this.T = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).intValue();
                int G = k2.s.G(this.T | 1);
                y7.g(this.Q, this.R, this.S, (k2.r) obj, G);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).intValue();
                int G2 = k2.s.G(this.T | 1);
                y7.n(this.Q, this.R, this.S, (k2.r) obj, G2);
                break;
            default:
                ((Integer) obj2).getClass();
                int G3 = k2.s.G(1);
                y7.j(this.R, this.Q, this.S, this.T, (k2.r) obj, G3);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ i7(y2.r rVar, a8 a8Var, g7 g7Var, int i10, int i11) {
        this.P = i11;
        this.Q = rVar;
        this.R = a8Var;
        this.S = g7Var;
        this.T = i10;
    }
}
