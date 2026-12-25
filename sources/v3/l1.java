package v3;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ m1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1(m1 m1Var, int i10) {
        super(2);
        this.Q = i10;
        this.R = m1Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.Q) {
            case 0:
                this.R.a().Q = (k2.w) obj2;
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                j0 a10 = this.R.a();
                ((x3.f0) obj).e0(new g0(a10, (r8.e) obj2, a10.f9037e0));
                return c8.a0.f1343a;
            default:
                x3.f0 f0Var = (x3.f0) obj;
                m1 m1Var = this.R;
                p1 p1Var = m1Var.f9040a;
                j0 j0Var = f0Var.f9313x0;
                if (j0Var == null) {
                    j0Var = new j0(f0Var, p1Var);
                    f0Var.f9313x0 = j0Var;
                }
                m1Var.f9041b = j0Var;
                m1Var.a().e();
                j0 a11 = m1Var.a();
                if (a11.R != p1Var) {
                    a11.R = p1Var;
                    a11.h(false);
                    x3.f0.X(a11.P, false, 7);
                }
                return c8.a0.f1343a;
        }
    }
}
