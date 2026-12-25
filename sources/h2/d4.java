package h2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d4 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ s5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d4(s5 s5Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = s5Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
            case 5:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
            case 6:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((d4) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new d4(this.V, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new d4(this.V, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new d4(this.V, cVar, 2);
            case Logger.DEBUG /* 3 */:
                return new d4(this.V, cVar, 3);
            case Logger.INFO /* 4 */:
                return new d4(this.V, cVar, 4);
            case 5:
                return new d4(this.V, cVar, 5);
            case 6:
                return new d4(this.V, cVar, 6);
            default:
                return new d4(this.V, cVar, 7);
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
                    this.U = 1;
                    if (this.V.e(this) == aVar) {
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
                    this.U = 1;
                    if (this.V.c(this) == aVar2) {
                        return aVar2;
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
                    this.U = 1;
                    if (this.V.f(this) == aVar3) {
                        return aVar3;
                    }
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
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
                    this.U = 1;
                    if (this.V.c(this) == aVar4) {
                        return aVar4;
                    }
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                i8.a aVar5 = i8.a.P;
                int i14 = this.U;
                if (i14 != 0) {
                    if (i14 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    this.U = 1;
                    if (this.V.b(this) == aVar5) {
                        return aVar5;
                    }
                }
                return c8.a0.f1343a;
            case 5:
                i8.a aVar6 = i8.a.P;
                int i15 = this.U;
                if (i15 != 0) {
                    if (i15 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    this.U = 1;
                    if (this.V.f(this) == aVar6) {
                        return aVar6;
                    }
                }
                return c8.a0.f1343a;
            case 6:
                i8.a aVar7 = i8.a.P;
                int i16 = this.U;
                if (i16 != 0) {
                    if (i16 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    this.U = 1;
                    if (this.V.b(this) == aVar7) {
                        return aVar7;
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar8 = i8.a.P;
                int i17 = this.U;
                if (i17 != 0) {
                    if (i17 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    this.U = 1;
                    if (this.V.e(this) == aVar8) {
                        return aVar8;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
