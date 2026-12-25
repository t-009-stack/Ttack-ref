package z7;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ b0 Q;
    public final /* synthetic */ int R;

    public /* synthetic */ u(b0 b0Var, int i10, int i11) {
        this.P = i11;
        this.Q = b0Var;
        this.R = i10;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                b0 b0Var = this.Q;
                if (b0Var.f10627g == null) {
                    b0Var.h(this.R);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                b0 b0Var2 = this.Q;
                if (b0Var2.f10631k) {
                    int i10 = b0Var2.f10632l;
                    int i11 = this.R;
                    if (i10 == i11) {
                        if (!s8.j.b(b0Var2.f10633m, b0.e())) {
                            b0Var2.k();
                            b0Var2.c();
                        }
                        b0Var2.d();
                        b0Var2.f10623b.a(3000L, new u(b0Var2, i11, 1));
                    }
                }
                return c8.a0.f1343a;
            default:
                b0 b0Var3 = this.Q;
                b0Var3.a(new u(b0Var3, this.R, 0));
                return c8.a0.f1343a;
        }
    }
}
