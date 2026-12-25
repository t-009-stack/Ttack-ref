package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends s8.k implements r8.f {
    public final /* synthetic */ w2.p Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ y S;
    public final /* synthetic */ s2.d T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(w2.p pVar, Object obj, y yVar, s2.d dVar) {
        super(3);
        this.Q = pVar;
        this.R = obj;
        this.S = yVar;
        this.T = dVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean i10;
        int i11;
        k0 k0Var = (k0) obj;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            if ((intValue & 8) == 0) {
                i10 = rVar.g(k0Var);
            } else {
                i10 = rVar.i(k0Var);
            }
            if (i10) {
                i11 = 4;
            } else {
                i11 = 2;
            }
            intValue |= i11;
        }
        if ((intValue & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            w2.p pVar = this.Q;
            boolean g5 = rVar.g(pVar);
            Object obj4 = this.R;
            boolean i12 = g5 | rVar.i(obj4);
            y yVar = this.S;
            boolean i13 = i12 | rVar.i(yVar);
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (i13 || Q == fVar) {
                Q = new k(pVar, obj4, yVar, 0);
                rVar.m0(Q);
            }
            k2.s.d(k0Var, (r8.c) Q, rVar);
            y0.h0 h0Var = yVar.f101c;
            s8.j.d("null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl", k0Var);
            h0Var.m(obj4, ((l0) k0Var).f54a);
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = new Object();
                rVar.m0(Q2);
            }
            this.T.j((s) Q2, obj4, rVar, 0);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
