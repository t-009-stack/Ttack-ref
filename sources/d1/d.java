package d1;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ f V;
    public final /* synthetic */ h1.m W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(f fVar, h1.m mVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = fVar;
        this.W = mVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((d) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((d) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((d) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((d) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new d(this.V, this.W, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new d(this.V, this.W, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new d(this.V, this.W, cVar, 2);
            default:
                return new d(this.V, this.W, cVar, 3);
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
                    h1.k kVar = this.V.f2482f0;
                    if (kVar != null) {
                        h1.l lVar = new h1.l(this.W);
                        this.U = 1;
                        if (kVar.a(lVar, this) == aVar) {
                            return aVar;
                        }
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
                    h1.k kVar2 = this.V.f2482f0;
                    if (kVar2 != null) {
                        h1.l lVar2 = new h1.l(this.W);
                        this.U = 1;
                        if (kVar2.a(lVar2, this) == aVar2) {
                            return aVar2;
                        }
                    }
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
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
                    h1.k kVar3 = this.V.f2482f0;
                    if (kVar3 != null) {
                        this.U = 1;
                        if (kVar3.a(this.W, this) == aVar3) {
                            return aVar3;
                        }
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar4 = i8.a.P;
                int i13 = this.U;
                if (i13 != 0) {
                    if (i13 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    h1.k kVar4 = this.V.f2482f0;
                    if (kVar4 != null) {
                        h1.n nVar = new h1.n(this.W);
                        this.U = 1;
                        if (kVar4.a(nVar, this) == aVar4) {
                            return aVar4;
                        }
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
