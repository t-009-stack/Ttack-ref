package s1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class p implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k1 Q;

    public /* synthetic */ p(k1 k1Var, int i10) {
        this.P = i10;
        this.Q = k1Var;
    }

    @Override // r8.a
    public final Object a() {
        boolean z3;
        boolean z10;
        i4.g gVar;
        i4.k0 k0Var;
        switch (this.P) {
            case 0:
                k1 k1Var = this.Q;
                if (k1Var != null) {
                    z3 = ((Boolean) new p(k1Var, 2).a()).booleanValue();
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                k1 k1Var2 = this.Q;
                if (k1Var2 != null) {
                    z10 = ((Boolean) new p(k1Var2, 2).a()).booleanValue();
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                k1 k1Var3 = this.Q;
                i4.g gVar2 = k1Var3.f8359b;
                i4.l0 l0Var = (i4.l0) k1Var3.f8358a.getValue();
                if (l0Var != null && (k0Var = l0Var.f4761a) != null) {
                    gVar = k0Var.f4750a;
                } else {
                    gVar = null;
                }
                return Boolean.valueOf(s8.j.b(gVar2, gVar));
        }
    }
}
