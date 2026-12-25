package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class kd extends j8.i implements r8.e {
    public final /* synthetic */ int T = 1;
    public int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(d2.v1 v1Var, boolean z3, h8.c cVar) {
        super(2, cVar);
        this.W = v1Var;
        this.V = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((kd) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((kd) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new kd(this.V, (id) this.W, cVar);
            default:
                return new kd((d2.v1) this.W, this.V, cVar);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i4.g gVar;
        y3.z0 z0Var;
        switch (this.T) {
            case 0:
                id idVar = (id) this.W;
                i8.a aVar = i8.a.P;
                int i10 = this.U;
                if (i10 != 0) {
                    if (i10 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    if (this.V) {
                        a1.p1 E = k2.s.E(new g9(24));
                        b2.b bVar = new b2.b(1, idVar);
                        this.U = 1;
                        if (E.e(bVar, this) == aVar) {
                            return aVar;
                        }
                    }
                }
                return c8.a0.f1343a;
            default:
                d2.v1 v1Var = (d2.v1) this.W;
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                c8.a0 a0Var = c8.a0.f1343a;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    if (!i4.o0.c(v1Var.n().f6872b)) {
                        gVar = f2.a.p(v1Var.n());
                        if (this.V) {
                            int e = i4.o0.e(v1Var.n().f6872b);
                            v1Var.f2765c.g(d2.v1.e(v1Var.n().f6871a, i4.f0.b(e, e)));
                            v1Var.q(s1.f0.P);
                        }
                    } else {
                        gVar = null;
                    }
                    if (gVar != null && (z0Var = v1Var.f2768g) != null) {
                        y3.y0 a10 = i1.d.a(gVar);
                        this.U = 1;
                        ((y3.h) z0Var).a(a10);
                        if (a0Var == aVar2) {
                            return aVar2;
                        }
                    }
                }
                return a0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(boolean z3, id idVar, h8.c cVar) {
        super(2, cVar);
        this.V = z3;
        this.W = idVar;
    }
}
