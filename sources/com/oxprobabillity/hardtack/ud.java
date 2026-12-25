package com.oxprobabillity.hardtack;

import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ud extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ y7.g V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ud(y7.g gVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = gVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((ud) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((ud) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                ud udVar = new ud(this.V, cVar, 0);
                udVar.U = obj;
                return udVar;
            default:
                ud udVar2 = new ud(this.V, cVar, 1);
                udVar2.U = obj;
                return udVar2;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        Object obj2 = null;
        Object obj3 = c8.a0.f1343a;
        y7.g gVar = this.V;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                UUID uuid = gVar.f10010a;
                try {
                    fe feVar = fe.f1630a;
                    y7.i o10 = fe.o();
                    if (o10 != null) {
                        o10.g(uuid);
                    }
                } catch (Throwable th) {
                    za.b.d(th);
                }
                try {
                    y7.i iVar = fe.f1636h;
                    if (iVar != null) {
                        iVar.g(uuid);
                        obj2 = obj3;
                    }
                } catch (Throwable th2) {
                    obj2 = za.b.d(th2);
                }
                return new c8.m(obj2);
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                try {
                    y7.i iVar2 = fe.f1636h;
                    if (iVar2 != null) {
                        iVar2.g(gVar.f10010a);
                        obj2 = obj3;
                    }
                } catch (Throwable th3) {
                    obj2 = za.b.d(th3);
                }
                return new c8.m(obj2);
        }
    }
}
