package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends j8.i implements r8.e {
    public final /* synthetic */ int T = 1;
    public int U;
    public final /* synthetic */ h1.k V;
    public final /* synthetic */ h1.m W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h1.k kVar, h1.m mVar, h8.c cVar) {
        super(2, cVar);
        this.V = kVar;
        this.W = mVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((c) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((c) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new c(this.W, this.V, cVar);
            default:
                return new c(this.V, this.W, cVar);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        switch (this.T) {
            case 0:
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
                    h1.n nVar = new h1.n(this.W);
                    this.U = 1;
                    if (this.V.a(nVar, this) == aVar) {
                        return aVar;
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    this.U = 1;
                    if (this.V.a(this.W, this) == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h1.m mVar, h1.k kVar, h8.c cVar) {
        super(2, cVar);
        this.W = mVar;
        this.V = kVar;
    }
}
