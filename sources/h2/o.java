package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements r8.e {
    public final /* synthetic */ y2.r P;
    public final /* synthetic */ b1.p0 Q;
    public final /* synthetic */ k2.z0 R;
    public final /* synthetic */ d1.t1 S;
    public final /* synthetic */ f3.o0 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;
    public final /* synthetic */ s2.d X;

    public o(y2.r rVar, b1.p0 p0Var, k2.z0 z0Var, d1.t1 t1Var, f3.o0 o0Var, long j7, float f10, float f11, s2.d dVar) {
        this.P = rVar;
        this.Q = p0Var;
        this.R = z0Var;
        this.S = t1Var;
        this.T = o0Var;
        this.U = j7;
        this.V = f10;
        this.W = f11;
        this.X = dVar;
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
            o3.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, rVar, 384);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
