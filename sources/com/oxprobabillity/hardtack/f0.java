package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends j8.i implements r8.e {
    public final /* synthetic */ int T = 1;
    public /* synthetic */ Object U;
    public final /* synthetic */ ArrayList V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ArrayList arrayList, h8.c cVar) {
        super(2, cVar);
        this.V = arrayList;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((f0) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                f0 f0Var = (f0) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                f0Var.o(a0Var);
                return a0Var;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        int i10 = this.T;
        ArrayList arrayList = this.V;
        switch (i10) {
            case 0:
                ?? r22 = this.U;
                nb nbVar = nb.f1948a;
                return new f0(arrayList, r22, cVar);
            default:
                f0 f0Var = new f0(arrayList, cVar);
                f0Var.U = obj;
                return f0Var;
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List, java.lang.Object] */
    @Override // j8.a
    public final Object o(Object obj) {
        m0 m0Var;
        int i10 = 0;
        switch (this.T) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                String F1 = e9.F1("Hardtack library", new Object[0], null, null, 28);
                ArrayList arrayList = this.V;
                nb nbVar = nb.f1948a;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    ab abVar = (ab) obj2;
                    b8.y0 a10 = nb.a(abVar.f1444a.f1994a);
                    if (a10 != null) {
                        of ofVar = abVar.f1444a;
                        m0Var = new m0(ofVar.f1994a, ofVar.b(), e9.F1(abVar.f1444a.f1997d, new Object[0], null, null, 28), a10);
                    } else {
                        m0Var = null;
                    }
                    if (m0Var != null) {
                        arrayList2.add(m0Var);
                    }
                }
                ?? r72 = this.U;
                ArrayList arrayList3 = z9.f2436a;
                ArrayList arrayList4 = (ArrayList) z9.f2437b.f1401b;
                ArrayList arrayList5 = z9.f2438c;
                ArrayList arrayList6 = new ArrayList(d8.p.T(arrayList5, 10));
                int size2 = arrayList5.size();
                while (i10 < size2) {
                    Object obj3 = arrayList5.get(i10);
                    i10++;
                    u9 u9Var = (u9) obj3;
                    ArrayList arrayList7 = z9.f2436a;
                    Object obj4 = (List) ((LinkedHashMap) z9.f2437b.f1400a).get(u9Var.f2232a);
                    if (obj4 == null) {
                        obj4 = d8.v.P;
                    }
                    arrayList6.add(new c8.j(u9Var, obj4));
                }
                return new s0(F1, arrayList2, r72, arrayList4, arrayList6);
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                ArrayList arrayList8 = this.V;
                int size3 = arrayList8.size();
                while (i10 < size3) {
                    Object obj5 = arrayList8.get(i10);
                    i10++;
                    try {
                        ((y7.i) obj5).close();
                    } catch (Throwable th) {
                        za.b.d(th);
                    }
                }
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ArrayList arrayList, List list, h8.c cVar) {
        super(2, cVar);
        nb nbVar = nb.f1948a;
        this.V = arrayList;
        this.U = list;
    }
}
