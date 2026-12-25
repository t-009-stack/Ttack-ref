package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ h1.k V;
    public final /* synthetic */ w2.p W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(h1.k kVar, w2.p pVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = kVar;
        this.W = pVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((x) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((x) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new x(this.V, this.W, cVar, 0);
            default:
                return new x(this.V, this.W, cVar, 1);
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
                        return c8.a0.f1343a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                g9.t tVar = this.V.f4040a;
                w wVar = new w(this.W, 0);
                this.U = 1;
                tVar.getClass();
                g9.t.i(tVar, wVar, this);
                return aVar;
            default:
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                        return c8.a0.f1343a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                g9.t tVar2 = this.V.f4040a;
                w wVar2 = new w(this.W, 1);
                this.U = 1;
                tVar2.getClass();
                g9.t.i(tVar2, wVar2, this);
                return aVar2;
        }
    }
}
