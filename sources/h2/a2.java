package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a2 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a2(Object obj, int i10, h8.c cVar, int i11) {
        super(2, cVar);
        this.T = i11;
        this.W = obj;
        this.V = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((a2) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((a2) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new a2((l1.w) this.W, this.V, cVar, 0);
            default:
                return new a2((n1.y0) this.W, this.V, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        switch (this.T) {
            case 0:
                l1.w wVar = (l1.w) this.W;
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
                    if (!wVar.f6091i.b()) {
                        int h6 = wVar.e.f6074b.h();
                        int i11 = this.V;
                        if (h6 != i11) {
                            this.U = 1;
                            if (l1.w.j(wVar, i11, this) == aVar) {
                                return aVar;
                            }
                        }
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar2 = i8.a.P;
                int i12 = this.U;
                if (i12 != 0) {
                    if (i12 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    n1.u0 u0Var = ((n1.y0) this.W).f6806e0;
                    this.U = 1;
                    if (u0Var.d(this.V, this) == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
