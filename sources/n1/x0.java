package n1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x0 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ y0 Q;

    public /* synthetic */ x0(y0 y0Var, int i10) {
        this.P = i10;
        this.Q = y0Var;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                return Float.valueOf(this.Q.f6806e0.b());
            case BuildConfig.VERSION_CODE /* 1 */:
                return Float.valueOf(this.Q.f6806e0.f());
            default:
                y0 y0Var = this.Q;
                return Float.valueOf(y0Var.f6806e0.a() - y0Var.f6806e0.e());
        }
    }
}
