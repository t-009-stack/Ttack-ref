package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u4 implements r8.e {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ h1.k R;
    public final /* synthetic */ w6 S;
    public final /* synthetic */ f3.o0 T;

    public u4(boolean z3, boolean z10, h1.k kVar, w6 w6Var, f3.o0 o0Var) {
        this.P = z3;
        this.Q = z10;
        this.R = kVar;
        this.S = w6Var;
        this.T = o0Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            r4.f4338a.a(this.P, this.Q, this.R, null, this.S, this.T, 0.0f, 0.0f, rVar, 100663296, 200);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
