package d2;

import com.github.luben.zstd.BuildConfig;
import h2.j8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 extends j8.i implements r8.c {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a1(Object obj, h8.c cVar, int i10) {
        super(1, cVar);
        this.T = i10;
        this.V = obj;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        h8.c cVar = (h8.c) obj;
        switch (this.T) {
            case 0:
                return new a1((d1) this.V, cVar, 0).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new a1((v1) this.V, cVar, 1).o(c8.a0.f1343a);
            default:
                return new a1((j8) this.V, cVar, 2).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        switch (this.T) {
            case 0:
                d1 d1Var = (d1) this.V;
                i8.a aVar = i8.a.P;
                int i10 = this.U;
                c8.a0 a0Var = c8.a0.f1343a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    c8.j d10 = d1Var.d();
                    if (d10 != null) {
                        i4.g gVar = (i4.g) d10.P;
                        long j7 = ((i4.o0) d10.Q).f4778a;
                        s sVar = d1Var.f2672w;
                        if (sVar != null) {
                            this.U = 1;
                            Object c10 = sVar.c(gVar, j7, this);
                            if (c10 != aVar) {
                                c10 = a0Var;
                            }
                            if (c10 == aVar) {
                                return aVar;
                            }
                        }
                    }
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                v1 v1Var = (v1) this.V;
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                c8.a0 a0Var2 = c8.a0.f1343a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            za.b.H(obj);
                            v1Var.A = true;
                            return a0Var2;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    za.b.H(obj);
                } else {
                    za.b.H(obj);
                    this.U = 1;
                    if (v1Var.s(this) == aVar2) {
                        return aVar2;
                    }
                }
                c8.j a10 = v1.a(v1Var);
                if (a10 != null) {
                    String str = (String) a10.P;
                    long j9 = ((i4.o0) a10.Q).f4778a;
                    s sVar2 = v1Var.f2770i;
                    if (sVar2 != null) {
                        this.U = 2;
                        Object c11 = sVar2.c(str, j9, this);
                        if (c11 != aVar2) {
                            c11 = a0Var2;
                        }
                        if (c11 == aVar2) {
                            return aVar2;
                        }
                    }
                }
                v1Var.A = true;
                return a0Var2;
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
                    j8 j8Var = (j8) this.V;
                    this.U = 1;
                    d9.k kVar = new d9.k(1, f2.f.B(this));
                    kVar.s();
                    b1.p0 p0Var = j8Var.f4199b;
                    p0Var.f656c.setValue(Boolean.TRUE);
                    j8Var.f4200c = kVar;
                    if (kVar.r() == aVar3) {
                        return aVar3;
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
