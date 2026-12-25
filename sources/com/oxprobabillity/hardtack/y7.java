package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y7 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ ArrayList U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7(ArrayList arrayList, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = arrayList;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                y7 y7Var = (y7) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                y7Var.o(a0Var);
                return a0Var;
            default:
                return ((y7) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new y7(this.U, cVar, 0);
            default:
                return new y7(this.U, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = 0;
        switch (this.T) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                b8 b8Var = b8.f1465a;
                ArrayList arrayList = this.U;
                synchronized (b8Var) {
                    c8.o oVar = ym.f2412a;
                    ym.c("downloads.json", h7.f1719c.b(new q9.d(o7.Companion.serializer(), 0), arrayList));
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                ArrayList arrayList2 = this.U;
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        nb nbVar = nb.f1948a;
                        if (nb.a((String) obj2) != null && (i10 = i10 + 1) < 0) {
                            z.c.O();
                            throw null;
                        }
                    }
                }
                return new Integer(i10);
        }
    }
}
