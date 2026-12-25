package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ d1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(d1 d1Var, int i10) {
        super(1);
        this.Q = i10;
        this.R = d1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                b1.m1 m1Var = (b1.m1) obj;
                s0 s0Var = s0.P;
                s0 s0Var2 = s0.Q;
                boolean a10 = m1Var.a(s0Var, s0Var2);
                b1.y0 y0Var = null;
                d1 d1Var = this.R;
                if (a10) {
                    n0 n0Var = d1Var.f31h0.f40a.f76c;
                    if (n0Var != null) {
                        y0Var = n0Var.f62c;
                    }
                } else if (m1Var.a(s0Var2, s0.R)) {
                    n0 n0Var2 = d1Var.f32i0.f43a.f76c;
                    if (n0Var2 != null) {
                        y0Var = n0Var2.f62c;
                    }
                } else {
                    y0Var = z0.f105d;
                }
                if (y0Var == null) {
                    return z0.f105d;
                }
                return y0Var;
            default:
                b1.m1 m1Var2 = (b1.m1) obj;
                s0 s0Var3 = s0.P;
                s0 s0Var4 = s0.Q;
                boolean a11 = m1Var2.a(s0Var3, s0Var4);
                d1 d1Var2 = this.R;
                if (a11) {
                    o1 o1Var = d1Var2.f31h0.f40a.f75b;
                    if (o1Var != null) {
                        return o1Var.f69b;
                    }
                    return z0.f104c;
                }
                if (m1Var2.a(s0Var4, s0.R)) {
                    o1 o1Var2 = d1Var2.f32i0.f43a.f75b;
                    if (o1Var2 != null) {
                        return o1Var2.f69b;
                    }
                    return z0.f104c;
                }
                return z0.f104c;
        }
    }
}
