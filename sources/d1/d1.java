package d1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d1 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ e1 Q;

    public /* synthetic */ d1(e1 e1Var, int i10) {
        this.P = i10;
        this.Q = e1Var;
    }

    @Override // r8.a
    public final Object a() {
        long j7;
        int i10 = this.P;
        e1 e1Var = this.Q;
        switch (i10) {
            case 0:
                e1Var.Q0();
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                return new e3.b(e1Var.f2479l0);
            default:
                v3.u uVar = (v3.u) e1Var.f2477j0.getValue();
                if (uVar != null) {
                    j7 = uVar.N(0L);
                } else {
                    j7 = 9205357640488583168L;
                }
                return new e3.b(j7);
        }
    }
}
