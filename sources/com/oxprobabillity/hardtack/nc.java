package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class nc extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ rc U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nc(rc rcVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = rcVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                nc ncVar = (nc) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                ncVar.o(a0Var);
                return a0Var;
            default:
                return ((nc) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new nc(this.U, cVar, 0);
            default:
                return new nc(this.U, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        switch (this.T) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                rc rcVar = this.U;
                synchronized (rcVar.e) {
                    try {
                        if (rcVar.f2108b != 0) {
                            LlamaNative.INSTANCE.free(rcVar.f2108b);
                        }
                        rcVar.f2108b = 0L;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                byte[] template = LlamaNative.INSTANCE.template(this.U.f2108b);
                if (template != null) {
                    return a9.u.H(template);
                }
                return null;
        }
    }
}
