package d2;

import com.github.luben.zstd.BuildConfig;
import k2.u2;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v0 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ u2 Q;

    public /* synthetic */ v0(u2 u2Var, int i10) {
        this.P = i10;
        this.Q = u2Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        boolean z3 = false;
        u2 u2Var = this.Q;
        switch (i10) {
            case 0:
                return new e3.b(((e3.b) u2Var.getValue()).f3041a);
            case BuildConfig.VERSION_CODE /* 1 */:
                b1.p pVar = x0.f2796a;
                return new e3.b(((e3.b) u2Var.getValue()).f3041a);
            case Logger.VERBOSE /* 2 */:
                if (((Number) u2Var.getValue()).floatValue() > 0.0f) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            default:
                if (((Number) u2Var.getValue()).floatValue() > 0.0f) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
        }
    }
}
