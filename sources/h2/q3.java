package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q3 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ v3.c1 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    public /* synthetic */ q3(int i10, int i11, v3.c1 c1Var) {
        this.P = 0;
        this.R = i10;
        this.Q = c1Var;
        this.S = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                ((v3.b1) obj).g(this.Q, u8.b.I((this.R - r0.P) / 2.0f), u8.b.I((this.S - r0.Q) / 2.0f), 0.0f);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((v3.b1) obj).g(this.Q, this.R, this.S, 0.0f);
                break;
            default:
                ((v3.b1) obj).g(this.Q, this.R, this.S, 0.0f);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ q3(v3.c1 c1Var, int i10, int i11, int i12) {
        this.P = i12;
        this.Q = c1Var;
        this.R = i10;
        this.S = i11;
    }
}
