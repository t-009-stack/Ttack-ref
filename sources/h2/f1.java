package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 implements r8.e {
    public final /* synthetic */ f3.o0 P;
    public final /* synthetic */ a1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ s2.d S;
    public final /* synthetic */ r8.e T;
    public final /* synthetic */ s2.d U;

    public f1(f3.o0 o0Var, a1 a1Var, float f10, s2.d dVar, r8.e eVar, s2.d dVar2) {
        this.P = o0Var;
        this.Q = a1Var;
        this.R = f10;
        this.S = dVar;
        this.T = eVar;
        this.U = dVar2;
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
            r6.a(j1.u1.h(j1.u1.l(j2.g.f5286d), 0.0f, j2.g.f5284b, 1), this.P, this.Q.f4045a, 0L, this.R, 0.0f, s2.i.c(1782015378, new e1(this.S, this.T, this.U), rVar), rVar, 12582918, 104);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
