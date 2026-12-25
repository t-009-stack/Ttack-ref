package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v2 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ x2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v2(x2 x2Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = x2Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((v2) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((v2) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new v2(this.V, cVar, 0);
            default:
                return new v2(this.V, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        switch (this.T) {
            case 0:
                i8.a aVar = i8.a.P;
                int i10 = this.U;
                c8.a0 a0Var = c8.a0.f1343a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    t tVar = this.V.P;
                    this.U = 1;
                    Object g5 = tVar.f9820q0.g(this);
                    if (g5 != aVar) {
                        g5 = a0Var;
                    }
                    if (g5 == aVar) {
                        return aVar;
                    }
                }
                return a0Var;
            default:
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                c8.a0 a0Var2 = c8.a0.f1343a;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    t tVar2 = this.V.P;
                    this.U = 1;
                    Object a10 = tVar2.f9822r0.a(this);
                    if (a10 != aVar2) {
                        a10 = a0Var2;
                    }
                    if (a10 == aVar2) {
                        return aVar2;
                    }
                }
                return a0Var2;
        }
    }
}
