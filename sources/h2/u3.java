package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u3 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ v3 V;
    public final /* synthetic */ b.a W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u3(v3 v3Var, b.a aVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = v3Var;
        this.W = aVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((u3) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((u3) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new u3(this.V, this.W, cVar, 0);
            default:
                return new u3(this.V, this.W, cVar, 1);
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
                    b1.d dVar = this.V.e;
                    Float f10 = new Float(i2.p.f4618a.a(this.W.f520c));
                    this.U = 1;
                    if (dVar.e(this, f10) == aVar) {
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
                    b1.d dVar2 = this.V.e;
                    Float f11 = new Float(i2.p.f4618a.a(this.W.f520c));
                    this.U = 1;
                    if (dVar2.e(this, f11) == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
