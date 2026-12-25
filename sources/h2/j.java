package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends j8.i implements r8.c {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ l V;
    public final /* synthetic */ float W;
    public final /* synthetic */ b1.m X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(l lVar, float f10, b1.m mVar, h8.c cVar, int i10) {
        super(1, cVar);
        this.T = i10;
        this.V = lVar;
        this.W = f10;
        this.X = mVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.T) {
            case 0:
                h8.c cVar = (h8.c) obj;
                return new j(this.V, this.W, (b1.y0) this.X, cVar, 0).o(c8.a0.f1343a);
            default:
                b1.m mVar = this.X;
                return new j(this.V, this.W, mVar, (h8.c) obj, 1).o(c8.a0.f1343a);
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
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                b1.d dVar = this.V.f4277f;
                Float f10 = new Float(this.W);
                b1.y0 y0Var = (b1.y0) this.X;
                this.U = 1;
                Object c10 = b1.d.c(dVar, f10, y0Var, null, this, 12);
                if (c10 == aVar) {
                    return aVar;
                }
                return c10;
            default:
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                b1.d dVar2 = this.V.f4277f;
                Float f11 = new Float(this.W);
                this.U = 1;
                Object c11 = b1.d.c(dVar2, f11, this.X, null, this, 12);
                if (c11 == aVar2) {
                    return aVar2;
                }
                return c11;
        }
    }
}
