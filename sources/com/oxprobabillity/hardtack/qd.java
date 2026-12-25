package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class qd extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qd(Object obj, Object obj2, Object obj3, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((qd) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                qd qdVar = (qd) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                qdVar.o(a0Var);
                return a0Var;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                qd qdVar = new qd((y7.i) this.V, (bg) this.W, (y7.u) this.X, cVar, 0);
                qdVar.U = obj;
                return qdVar;
            default:
                qd qdVar2 = new qd((r3.y) this.V, (s1.w0) this.W, (d2.v1) this.X, cVar, 1);
                qdVar2.U = obj;
                return qdVar2;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        Object d10;
        Object d11;
        int i10 = this.T;
        Object obj2 = this.X;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                y7.i iVar = (y7.i) obj4;
                y7.u uVar = (y7.u) obj2;
                try {
                    d10 = y7.l2.f(iVar, d8.l.p0(((bg) obj3).R), uVar, 30, 60000.0d);
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (d10 instanceof c8.l) {
                    d10 = d8.v.P;
                }
                try {
                    d11 = Boolean.valueOf(iVar.e(uVar));
                } catch (Throwable th2) {
                    d11 = za.b.d(th2);
                }
                Boolean bool = Boolean.FALSE;
                if (d11 instanceof c8.l) {
                    d11 = bool;
                }
                return new c8.j(d10, d11);
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                d9.x xVar = (d9.x) this.U;
                d9.y yVar = d9.y.S;
                r3.y yVar2 = (r3.y) obj4;
                h8.c cVar = null;
                d9.z.r(xVar, null, yVar, new s1.c0(yVar2, (s1.w0) obj3, cVar, 0), 1);
                d9.z.r(xVar, null, yVar, new h9.e(yVar2, (d2.v1) obj2, cVar, 6), 1);
                return c8.a0.f1343a;
        }
    }
}
