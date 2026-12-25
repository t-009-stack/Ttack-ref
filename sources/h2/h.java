package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements r8.e {
    public final /* synthetic */ r8.e P;
    public final /* synthetic */ r8.e Q;
    public final /* synthetic */ f3.o0 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ float T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ r8.e X;
    public final /* synthetic */ s2.d Y;

    public h(r8.e eVar, r8.e eVar2, f3.o0 o0Var, long j7, float f10, long j9, long j10, long j11, r8.e eVar3, s2.d dVar) {
        this.P = eVar;
        this.Q = eVar2;
        this.R = o0Var;
        this.S = j7;
        this.T = f10;
        this.U = j9;
        this.V = j10;
        this.W = j11;
        this.X = eVar3;
        this.Y = dVar;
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
            i.a(s2.i.c(1367541877, new g(this.X, this.Y, 1), rVar), null, this.P, this.Q, this.R, this.S, this.T, l0.c(j2.h.f5308a, rVar), this.U, this.V, this.W, rVar, 6);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
