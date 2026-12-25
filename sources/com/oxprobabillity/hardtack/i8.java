package com.oxprobabillity.hardtack;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i8 extends j8.i implements r8.f {
    public final /* synthetic */ int T = 0;
    public int U;
    public /* synthetic */ g9.g V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Serializable X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(StringBuilder sb2, h8.c cVar) {
        super(3, cVar);
        this.X = sb2;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [j8.i, r8.e] */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        g9.g gVar = (g9.g) obj;
        switch (this.T) {
            case 0:
                i8 i8Var = new i8((StringBuilder) this.X, (h8.c) obj3);
                i8Var.V = gVar;
                i8Var.W = (String) obj2;
                return i8Var.o(c8.a0.f1343a);
            default:
                i8 i8Var2 = new i8((r8.e) this.X, (h8.c) obj3);
                i8Var2.V = gVar;
                i8Var2.W = obj2;
                return i8Var2.o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [j8.i, r8.e] */
    @Override // j8.a
    public final Object o(Object obj) {
        boolean z3;
        g9.g gVar;
        switch (this.T) {
            case 0:
                StringBuilder sb2 = (StringBuilder) this.X;
                g9.g gVar2 = this.V;
                String str = (String) this.W;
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
                    this.V = null;
                    this.W = str;
                    this.U = 1;
                    if (gVar2.k(str, this) == aVar) {
                        return aVar;
                    }
                }
                sb2.append(str);
                if (c8.b(sb2) == null && c8.a(sb2) == null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                return Boolean.valueOf(!z3);
            default:
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            za.b.H(obj);
                            return c8.a0.f1343a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    gVar = this.V;
                    za.b.H(obj);
                } else {
                    za.b.H(obj);
                    gVar = this.V;
                    Object obj2 = this.W;
                    ?? r4 = (j8.i) this.X;
                    this.V = gVar;
                    this.U = 1;
                    obj = r4.e(obj2, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                }
                this.V = null;
                this.U = 2;
                if (gVar.k(obj, this) == aVar2) {
                    return aVar2;
                }
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i8(r8.e eVar, h8.c cVar) {
        super(3, cVar);
        this.X = (j8.i) eVar;
    }
}
