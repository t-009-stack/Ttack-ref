package a1;

import b1.s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends s8.k implements r8.e {
    public final /* synthetic */ s1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ r8.c S;
    public final /* synthetic */ y T;
    public final /* synthetic */ w2.p U;
    public final /* synthetic */ s2.d V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s1 s1Var, Object obj, r8.c cVar, y yVar, w2.p pVar, s2.d dVar) {
        super(2);
        this.Q = s1Var;
        this.R = obj;
        this.S = cVar;
        this.T = yVar;
        this.U = pVar;
        this.V = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        f1 f1Var;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            r8.c cVar = this.S;
            y yVar = this.T;
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = (o0) cVar.g(yVar);
                rVar.m0(Q);
            }
            o0 o0Var = (o0) Q;
            s1 s1Var = this.Q;
            b1.m1 f10 = s1Var.f();
            k2.j1 j1Var = s1Var.f668d;
            Object c10 = f10.c();
            Object obj3 = this.R;
            boolean h6 = rVar.h(s8.j.b(c10, obj3));
            Object Q2 = rVar.Q();
            if (h6 || Q2 == fVar) {
                if (s8.j.b(s1Var.f().c(), obj3)) {
                    f1Var = f1.f41b;
                } else {
                    f1Var = ((o0) cVar.g(yVar)).f65b;
                }
                Q2 = f1Var;
                rVar.m0(Q2);
            }
            f1 f1Var2 = (f1) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = new t(s8.j.b(obj3, j1Var.getValue()));
                rVar.m0(Q3);
            }
            t tVar = (t) Q3;
            e1 e1Var = o0Var.f64a;
            boolean i10 = rVar.i(o0Var);
            Object Q4 = rVar.Q();
            if (i10 || Q4 == fVar) {
                Q4 = new g(o0Var);
                rVar.m0(Q4);
            }
            y2.r k10 = v3.x.k(y2.o.f9663a, (r8.f) Q4);
            tVar.f79a.setValue(Boolean.valueOf(s8.j.b(obj3, j1Var.getValue())));
            y2.r e = k10.e(tVar);
            boolean i11 = rVar.i(obj3);
            Object Q5 = rVar.Q();
            if (i11 || Q5 == fVar) {
                Q5 = new h(0, obj3);
                rVar.m0(Q5);
            }
            r8.c cVar2 = (r8.c) Q5;
            boolean g5 = rVar.g(f1Var2);
            Object Q6 = rVar.Q();
            if (g5 || Q6 == fVar) {
                Q6 = new i(0, f1Var2);
                rVar.m0(Q6);
            }
            j0.a(s1Var, cVar2, e, e1Var, f1Var2, (r8.e) Q6, s2.i.c(-143346359, new l(this.U, obj3, yVar, this.V), rVar), rVar, 12582912);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
