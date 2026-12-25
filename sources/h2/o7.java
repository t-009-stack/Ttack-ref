package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o7 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ a8 Q;
    public final /* synthetic */ g7 R;
    public final /* synthetic */ int S;

    public /* synthetic */ o7(a8 a8Var, g7 g7Var, int i10, int i11) {
        this.P = i11;
        this.Q = a8Var;
        this.R = g7Var;
        this.S = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                y7.m(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                y7.f(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
            default:
                y7.b(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
        }
        return c8.a0.f1343a;
    }
}
