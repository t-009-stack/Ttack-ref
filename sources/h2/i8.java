package h2;

import com.oxprobabillity.hardtack.xa;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i8 extends j8.i implements r8.c {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i8(Object obj, Object obj2, Object obj3, h8.c cVar, int i10) {
        super(1, cVar);
        this.T = i10;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.T) {
            case 0:
                return new i8((j8) this.V, (d2.a1) this.W, (d1.g1) this.X, (h8.c) obj, 0).o(c8.a0.f1343a);
            default:
                h8.c cVar = (h8.c) obj;
                return new i8((i2.o) this.V, this.W, (r8.g) this.X, cVar, 1).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        switch (this.T) {
            case 0:
                d1.g1 g1Var = (d1.g1) this.X;
                d2.a1 a1Var = (d2.a1) this.W;
                j8 j8Var = (j8) this.V;
                i8.a aVar = i8.a.P;
                int i10 = this.U;
                try {
                    if (i10 != 0) {
                        if (i10 == 1 || i10 == 2) {
                            za.b.H(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        za.b.H(obj);
                        xa xaVar = new xa(a1Var, null, 19);
                        this.U = 2;
                        if (d9.z.v(new d9.v1(1500L, this), xaVar) == aVar) {
                            return aVar;
                        }
                    }
                    if (g1Var != d1.g1.R) {
                        j8Var.a();
                    }
                    return c8.a0.f1343a;
                } finally {
                    if (g1Var != d1.g1.R) {
                        j8Var.a();
                    }
                }
            default:
                i2.o oVar = (i2.o) this.V;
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
                    oVar.h(this.W);
                    i2.i iVar = new i2.i(oVar, 4);
                    a1.e0 e0Var = new a1.e0((r8.g) this.X, oVar, (h8.c) null, 25);
                    this.U = 1;
                    if (i2.h.f(iVar, e0Var, this) == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
