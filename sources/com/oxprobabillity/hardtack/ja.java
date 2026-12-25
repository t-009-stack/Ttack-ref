package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ja extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ o1.b V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja(o1.b bVar, int i10, h8.c cVar, int i11) {
        super(2, cVar);
        this.T = i11;
        this.V = bVar;
        this.W = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((ja) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((ja) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((ja) m((h8.c) obj2, (f1.v1) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new ja(this.V, this.W, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new ja(this.V, this.W, cVar, 1);
            default:
                return new ja(this.V, this.W, cVar, 2);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        Object f10;
        Object f11;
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
                    int i11 = this.W - 1;
                    this.U = 1;
                    f10 = this.V.f(i11, b1.e.o(0.0f, 0.0f, null, 7), this);
                    if (f10 == aVar) {
                        return aVar;
                    }
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                int i12 = this.U;
                if (i12 != 0) {
                    if (i12 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    int i13 = this.W + 1;
                    this.U = 1;
                    f11 = this.V.f(i13, b1.e.o(0.0f, 0.0f, null, 7), this);
                    if (f11 == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar3 = i8.a.P;
                int i14 = this.U;
                o1.b bVar = this.V;
                if (i14 != 0) {
                    if (i14 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    this.U = 1;
                    if (bVar.i(this) == aVar3) {
                        return aVar3;
                    }
                }
                double d10 = 0.0f;
                if (-0.5d > d10 || d10 > 0.5d) {
                    i1.b.a("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5");
                }
                bVar.t(0.0f, bVar.k(this.W), true);
                return c8.a0.f1343a;
        }
    }
}
