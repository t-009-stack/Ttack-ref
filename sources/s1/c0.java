package s1;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.n2;
import com.oxprobabillity.hardtack.ve;
import f1.b3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ r3.y V;
    public final /* synthetic */ w0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(r3.y yVar, w0 w0Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = yVar;
        this.W = w0Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((c0) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((c0) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((c0) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new c0(this.V, this.W, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new c0(this.V, this.W, cVar, 1);
            default:
                return new c0(this.V, this.W, cVar, 2);
        }
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, s8.t] */
    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        final w0 w0Var = this.W;
        r3.y yVar = this.V;
        c8.a0 a0Var = c8.a0.f1343a;
        final int i11 = 1;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                int i12 = this.U;
                if (i12 != 0) {
                    if (i12 == 1) {
                        za.b.H(obj);
                        return a0Var;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                this.U = 1;
                if (m0.p(yVar, w0Var, this) == aVar) {
                    return aVar;
                }
                return a0Var;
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
                this.U = 1;
                Object f10 = b3.f(yVar, new a8.d(w0Var, (h8.c) null, 6), this);
                if (f10 != aVar2) {
                    f10 = a0Var;
                }
                if (f10 == aVar2) {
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
                this.U = 1;
                d2.j0 j0Var = new d2.j0(w0Var, 2);
                final int i15 = 0;
                r8.a aVar4 = new r8.a() { // from class: s1.s0
                    @Override // r8.a
                    public final Object a() {
                        int i16 = i15;
                        w0 w0Var2 = w0Var;
                        switch (i16) {
                            case 0:
                                w0Var2.a();
                                break;
                            default:
                                w0Var2.onCancel();
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                r8.a aVar5 = new r8.a() { // from class: s1.s0
                    @Override // r8.a
                    public final Object a() {
                        int i16 = i11;
                        w0 w0Var2 = w0Var;
                        switch (i16) {
                            case 0:
                                w0Var2.a();
                                break;
                            default:
                                w0Var2.onCancel();
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                k2.t tVar = new k2.t(6, w0Var);
                float f11 = f1.h0.f3364a;
                Object f12 = b3.f(yVar, new f1.d0(new f.c(2), new Object(), null, new ve(j0Var, i11), tVar, aVar5, new n2(4, aVar4), null), this);
                if (f12 != aVar3) {
                    f12 = a0Var;
                }
                if (f12 != aVar3) {
                    f12 = a0Var;
                }
                if (f12 != aVar3) {
                    f12 = a0Var;
                }
                if (f12 == aVar3) {
                    return aVar3;
                }
                return a0Var;
        }
    }
}
