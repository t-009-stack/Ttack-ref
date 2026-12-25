package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends j8.i implements r8.e {
    public final /* synthetic */ int T = 0;
    public final /* synthetic */ boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r8.e eVar, mh mhVar, boolean z3, h8.c cVar) {
        super(2, cVar);
        this.V = eVar;
        this.W = mhVar;
        this.U = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                o oVar = (o) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                oVar.o(a0Var);
                return a0Var;
            default:
                return ((o) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new o((r8.e) this.V, (mh) this.W, this.U, cVar);
            default:
                o oVar = new o(this.U, (y7.g) this.W, cVar);
                oVar.V = obj;
                return oVar;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        Object obj2 = c8.a0.f1343a;
        Object obj3 = this.W;
        boolean z3 = this.U;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                ((r8.e) this.V).e(Boolean.valueOf(((mh) obj3).f1938q), Boolean.valueOf(z3));
                return obj2;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                y7.g gVar = (y7.g) obj3;
                if (z3) {
                    try {
                        y7.i iVar = fe.f1636h;
                        if (iVar != null) {
                            iVar.g(gVar.f10010a);
                        }
                    } catch (Throwable th) {
                        obj2 = za.b.d(th);
                    }
                }
                y7.i iVar2 = fe.f1636h;
                if (iVar2 != null) {
                    iVar2.m(gVar);
                } else {
                    obj2 = null;
                }
                return new c8.m(obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z3, y7.g gVar, h8.c cVar) {
        super(2, cVar);
        this.U = z3;
        this.W = gVar;
    }
}
