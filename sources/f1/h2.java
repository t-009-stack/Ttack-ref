package f1;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.a8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h2 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ j2 V;
    public /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h2(j2 j2Var, long j7, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = j2Var;
        this.W = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((h2) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((h2) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                long j7 = ((e3.b) obj).f3041a;
                h2 h2Var = new h2(this.V, (h8.c) obj2);
                h2Var.W = j7;
                return h2Var.o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new h2(this.V, this.W, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new h2(this.V, this.W, cVar, 1);
            default:
                h2 h2Var = new h2(this.V, cVar);
                h2Var.W = ((e3.b) obj).f3041a;
                return h2Var;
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
                    q2 q2Var = this.V.C0;
                    d1.g1 g1Var = d1.g1.Q;
                    a8 a8Var = new a8(this.W, null);
                    this.U = 1;
                    if (q2Var.f(g1Var, a8Var, this) == aVar) {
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
                    q2 q2Var2 = this.V.C0;
                    long j7 = this.W;
                    this.U = 1;
                    if (q2Var2.b(j7, true, this) == aVar2) {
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
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                long j9 = this.W;
                q2 q2Var3 = this.V.C0;
                this.U = 1;
                Object a10 = c2.a(q2Var3, j9, this);
                if (a10 == aVar3) {
                    return aVar3;
                }
                return a10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(j2 j2Var, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.V = j2Var;
    }
}
