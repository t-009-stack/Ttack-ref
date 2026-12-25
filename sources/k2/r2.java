package k2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r2 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ r8.e W;
    public final /* synthetic */ z0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r2(r8.e eVar, z0 z0Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = eVar;
        this.X = z0Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((r2) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((r2) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((r2) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                r2 r2Var = new r2(this.W, this.X, cVar, 0);
                r2Var.V = obj;
                return r2Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                r2 r2Var2 = new r2(this.W, this.X, cVar, 1);
                r2Var2.V = obj;
                return r2Var2;
            default:
                r2 r2Var3 = new r2(this.W, this.X, cVar, 2);
                r2Var3.V = obj;
                return r2Var3;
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
                    q1 q1Var = new q1(this.X, ((d9.x) this.V).i());
                    this.U = 1;
                    if (this.W.e(q1Var, this) == aVar) {
                        return aVar;
                    }
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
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
                    q1 q1Var2 = new q1(this.X, ((d9.x) this.V).i());
                    this.U = 1;
                    if (this.W.e(q1Var2, this) == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar3 = i8.a.P;
                int i12 = this.U;
                if (i12 != 0) {
                    if (i12 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    q1 q1Var3 = new q1(this.X, ((d9.x) this.V).i());
                    this.U = 1;
                    if (this.W.e(q1Var3, this) == aVar3) {
                        return aVar3;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
