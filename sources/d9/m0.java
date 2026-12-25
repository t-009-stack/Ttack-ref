package d9;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 extends e1 {
    public final /* synthetic */ int T;
    public final Object U;

    public /* synthetic */ m0(int i10, Object obj) {
        this.T = i10;
        this.U = obj;
    }

    @Override // d9.e1
    public final boolean k() {
        switch (this.T) {
            case 0:
                return false;
            case BuildConfig.VERSION_CODE /* 1 */:
                return false;
            default:
                return false;
        }
    }

    @Override // d9.e1
    public final void l(Throwable th) {
        switch (this.T) {
            case 0:
                ((l0) this.U).a();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((r8.c) this.U).g(th);
                return;
            default:
                f1 f1Var = (f1) this.U;
                Object obj = i1.P.get(j());
                if (obj instanceof r) {
                    f1Var.q(za.b.d(((r) obj).f2968a));
                    return;
                } else {
                    f1Var.q(z.x(obj));
                    return;
                }
        }
    }
}
