package h9;

import c8.a0;
import d1.g0;
import d9.x;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends j8.i implements r8.e {
    public final /* synthetic */ int T = 1;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ g9.c W;
    public final /* synthetic */ g9.g X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g9.c cVar, g9.g gVar, h8.c cVar2) {
        super(2, cVar2);
        this.W = cVar;
        this.X = gVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        x xVar = (x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((f) m(cVar, xVar)).o(a0.f1343a);
            default:
                return ((f) m(cVar, xVar)).o(a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new f(this.W, this.X, this.V, cVar);
            default:
                f fVar = new f(this.W, this.X, cVar);
                fVar.V = obj;
                return fVar;
        }
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [j8.i, r8.f] */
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
                    ?? r10 = this.W.U;
                    Object obj2 = this.V;
                    this.U = 1;
                    if (r10.c(this.X, obj2, this) == aVar) {
                        return aVar;
                    }
                }
                return a0.f1343a;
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
                    x xVar = (x) this.V;
                    a9.l lVar = new a9.l();
                    g9.c cVar = this.W;
                    g9.f fVar = (g9.f) cVar.T;
                    g0 g0Var = new g0(lVar, xVar, cVar, this.X, 2);
                    this.U = 1;
                    if (fVar.e(g0Var, this) == aVar2) {
                        return aVar2;
                    }
                }
                return a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g9.c cVar, g9.g gVar, Object obj, h8.c cVar2) {
        super(2, cVar2);
        this.W = cVar;
        this.X = gVar;
        this.V = obj;
    }
}
