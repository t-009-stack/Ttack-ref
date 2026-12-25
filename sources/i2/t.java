package i2;

import f1.b3;
import h2.j8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ r3.y W;
    public final /* synthetic */ j8 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(r3.y yVar, j8 j8Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = yVar;
        this.X = j8Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((t) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((t) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                t tVar = new t(this.W, this.X, cVar, 0);
                tVar.V = obj;
                return tVar;
            default:
                t tVar2 = new t(this.W, this.X, cVar, 1);
                tVar2.V = obj;
                return tVar2;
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
                    s sVar = new s((d9.x) this.V, this.X, null);
                    this.U = 1;
                    if (b3.f(this.W, sVar, this) == aVar) {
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
                    a2.c cVar = new a2.c((d9.x) this.V, this.X, (h8.c) null);
                    this.U = 1;
                    if (((r3.l0) this.W).O0(cVar, this) == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
