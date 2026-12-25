package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v4 implements r8.f {
    public final /* synthetic */ n4.v P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ n4.d0 S;
    public final /* synthetic */ h1.k T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ r8.e V;
    public final /* synthetic */ r8.e W;
    public final /* synthetic */ r8.e X;
    public final /* synthetic */ w6 Y;
    public final /* synthetic */ f3.o0 Z;

    public v4(n4.v vVar, boolean z3, boolean z10, n4.d0 d0Var, h1.k kVar, boolean z11, r8.e eVar, r8.e eVar2, r8.e eVar3, w6 w6Var, f3.o0 o0Var) {
        this.P = vVar;
        this.Q = z3;
        this.R = z10;
        this.S = d0Var;
        this.T = kVar;
        this.U = z11;
        this.V = eVar;
        this.W = eVar2;
        this.X = eVar3;
        this.Y = w6Var;
        this.Z = o0Var;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        r8.e eVar = (r8.e) obj;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            if (rVar.i(eVar)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            intValue |= i10;
        }
        if ((intValue & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            r4 r4Var = r4.f4338a;
            String str = this.P.f6871a.Q;
            f3.o0 o0Var = this.Z;
            boolean z10 = this.Q;
            boolean z11 = this.U;
            h1.k kVar = this.T;
            w6 w6Var = this.Y;
            r4Var.b(str, eVar, z10, this.R, this.S, kVar, z11, this.V, this.W, this.X, w6Var, null, s2.i.c(1409265477, new u4(z10, z11, kVar, w6Var, o0Var), rVar), rVar, (intValue << 3) & 112);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
