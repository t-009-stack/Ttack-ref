package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b2 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ l1.w V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(l1.w wVar, int i10, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.V = wVar;
        this.U = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((b2) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((b2) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                b2 b2Var = (b2) m((h8.c) obj2, (f1.v1) obj);
                c8.a0 a0Var = c8.a0.f1343a;
                b2Var.o(a0Var);
                return a0Var;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new b2(this.V, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new b2(this.V, cVar, 1);
            default:
                return new b2(this.V, this.U, cVar);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        Object obj2 = c8.a0.f1343a;
        l1.w wVar = this.V;
        switch (i10) {
            case 0:
                Object obj3 = i8.a.P;
                int i11 = this.U;
                try {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            za.b.H(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        za.b.H(obj);
                        int h6 = wVar.e.f6074b.h() + 1;
                        this.U = 1;
                        if (l1.w.f(wVar, h6, this) == obj3) {
                            obj2 = obj3;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                }
                return obj2;
            case BuildConfig.VERSION_CODE /* 1 */:
                Object obj4 = i8.a.P;
                int i12 = this.U;
                try {
                    if (i12 != 0) {
                        if (i12 == 1) {
                            za.b.H(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        za.b.H(obj);
                        int h10 = wVar.e.f6074b.h() - 1;
                        this.U = 1;
                        if (l1.w.f(wVar, h10, this) == obj4) {
                            obj2 = obj4;
                        }
                    }
                } catch (IllegalArgumentException unused2) {
                }
                return obj2;
            default:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                wVar.k(this.U);
                return obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b2(l1.w wVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = wVar;
    }
}
