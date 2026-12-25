package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class va extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ b1.d V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ va(b1.d dVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((va) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((va) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((va) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((va) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((va) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new va(this.V, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new va(this.V, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new va(this.V, cVar, 2);
            case Logger.DEBUG /* 3 */:
                return new va(this.V, cVar, 3);
            default:
                return new va(this.V, cVar, 4);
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
                    e9.f1583a = true;
                    Float f10 = new Float(1.0f);
                    b1.y1 y1Var = new b1.y1(1100, 100, b1.a0.f561a);
                    this.U = 1;
                    if (b1.d.c(this.V, f10, y1Var, null, this, 12) == aVar) {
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
                    Float f11 = new Float(1.0f);
                    b1.y1 y1Var2 = new b1.y1(1600, 300, b1.a0.f561a);
                    this.U = 1;
                    if (b1.d.c(this.V, f11, y1Var2, null, this, 12) == aVar2) {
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
                    Float f12 = new Float(1.0f);
                    b1.y1 p5 = b1.e.p(800, 6, null);
                    this.U = 1;
                    if (b1.d.c(this.V, f12, p5, null, this, 12) == aVar3) {
                        return aVar3;
                    }
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                i8.a aVar4 = i8.a.P;
                int i13 = this.U;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 == 2) {
                            za.b.H(obj);
                            return c8.a0.f1343a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    za.b.H(obj);
                } else {
                    za.b.H(obj);
                    Float f13 = new Float(0.0f);
                    this.U = 1;
                    if (this.V.e(this, f13) == aVar4) {
                        return aVar4;
                    }
                }
                Float f14 = new Float(1.0f);
                b1.y1 p8 = b1.e.p(900, 2, b1.a0.f561a);
                this.U = 2;
                if (b1.d.c(this.V, f14, p8, null, this, 12) == aVar4) {
                    return aVar4;
                }
                return c8.a0.f1343a;
            default:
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
                    Float f15 = new Float(0.0f);
                    this.U = 1;
                    if (b1.d.c(this.V, f15, null, null, this, 14) == aVar5) {
                        return aVar5;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
