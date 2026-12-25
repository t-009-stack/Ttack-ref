package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class pd extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ y7.i V;
    public final /* synthetic */ String W;
    public final /* synthetic */ y7.u X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pd(y7.i iVar, String str, y7.u uVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = iVar;
        this.W = str;
        this.X = uVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((pd) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((pd) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                pd pdVar = new pd(this.V, this.W, this.X, cVar, 0);
                pdVar.U = obj;
                return pdVar;
            default:
                pd pdVar2 = new pd(this.V, this.W, this.X, cVar, 1);
                pdVar2.U = obj;
                return pdVar2;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        Object d10;
        Object obj2;
        int i10 = this.T;
        d8.v vVar = d8.v.P;
        y7.u uVar = this.X;
        String str = this.W;
        y7.i iVar = this.V;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                try {
                    d10 = y7.l2.h(iVar, str, uVar, 25);
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (!(d10 instanceof c8.l)) {
                    return d10;
                }
                return vVar;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                Object obj3 = null;
                if (iVar != null) {
                    try {
                        obj2 = y7.l2.h(iVar, str, uVar, 6);
                    } catch (Throwable th2) {
                        obj2 = za.b.d(th2);
                    }
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof c8.l)) {
                    obj3 = obj2;
                }
                List list = (List) obj3;
                if (list != null) {
                    return list;
                }
                return vVar;
        }
    }
}
