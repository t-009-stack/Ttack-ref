package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u7 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u7(o7 o7Var, int i10, String str, h8.c cVar, int i11) {
        super(2, cVar);
        this.T = i11;
        this.V = o7Var;
        this.W = i10;
        this.X = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((u7) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((u7) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((u7) m((h8.c) obj2, (f1.v1) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new u7((o7) this.V, this.W, (String) this.X, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new u7((o7) this.V, this.W, (String) this.X, cVar, 1);
            default:
                u7 u7Var = new u7((l1.w) this.X, this.W, cVar);
                u7Var.V = obj;
                return u7Var;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        int i11 = this.W;
        Object obj2 = this.X;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                int i12 = this.U;
                if (i12 != 0) {
                    if (i12 == 1) {
                        za.b.H(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                b8 b8Var = b8.f1465a;
                this.U = 1;
                Object c10 = b8.c((o7) this.V, i11, (String) obj2, this);
                if (c10 == aVar) {
                    return aVar;
                }
                return c10;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                int i13 = this.U;
                if (i13 != 0) {
                    if (i13 == 1) {
                        za.b.H(obj);
                        return a0Var;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                b8 b8Var2 = b8.f1465a;
                this.U = 1;
                if (b8.a((o7) this.V, i11, (String) obj2, this) == aVar2) {
                    return aVar2;
                }
                return a0Var;
            default:
                i8.a aVar3 = i8.a.P;
                int i14 = this.U;
                if (i14 != 0) {
                    if (i14 == 1) {
                        za.b.H(obj);
                        return a0Var;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                l1.w wVar = (l1.w) obj2;
                l1.t tVar = new l1.t((f1.v1) this.V, wVar, 0);
                u4.c cVar = ((l1.p) wVar.f6088f.getValue()).f6045i;
                this.U = 1;
                if (n1.t0.a(tVar, i11, 100, cVar, this) == aVar3) {
                    return aVar3;
                }
                return a0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(l1.w wVar, int i10, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.X = wVar;
        this.W = i10;
    }
}
