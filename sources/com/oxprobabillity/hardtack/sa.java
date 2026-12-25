package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class sa implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ ag Q;

    public /* synthetic */ sa(ag agVar, int i10) {
        this.P = i10;
        this.Q = agVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        int i10;
        boolean z10;
        int i11 = this.P;
        Object obj3 = this.Q;
        k2.r rVar = (k2.r) obj;
        switch (i11) {
            case 0:
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    ArrayList arrayList = z9.f2438c;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj4 = arrayList.get(i12);
                        i12++;
                        u9 u9Var = (u9) obj4;
                        String str = u9Var.f2234c;
                        String a10 = u9Var.a();
                        ArrayList arrayList2 = z9.f2436a;
                        List list = (List) ((LinkedHashMap) z9.f2437b.f1400a).get(u9Var.f2232a);
                        if (list != null) {
                            i10 = list.size();
                        } else {
                            i10 = 0;
                        }
                        String F1 = e9.F1("{0} guides", new Object[]{Integer.valueOf(i10)}, null, null, 28);
                        long j7 = pn.b().f1930i;
                        boolean g5 = rVar.g(obj3) | rVar.g(u9Var);
                        Object Q = rVar.Q();
                        if (g5 || Q == k2.m.f5607a) {
                            Q = new a8.u(23, obj3, u9Var);
                            rVar.m0(Q);
                        }
                        w5.E(str, a10, F1, j7, null, (r8.a) Q, rVar, 0, 16);
                    }
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar.T(intValue2 & 1, z10)) {
                    for (vk vkVar : wk.f2347a) {
                        String str2 = vkVar.f2312c;
                        String F12 = e9.F1(vkVar.f2311b, new Object[0], null, null, 28);
                        uk.f2252a.getClass();
                        c8.j a11 = vkVar.a(uk.g());
                        String F13 = e9.F1("{0} books", new Object[]{Integer.valueOf(((List) a11.Q).size() + ((List) a11.P).size())}, null, null, 28);
                        long j9 = pn.b().f1934m;
                        boolean g10 = rVar.g(obj3) | rVar.i(vkVar);
                        Object Q2 = rVar.Q();
                        if (g10 || Q2 == k2.m.f5607a) {
                            Q2 = new a8.u(26, obj3, vkVar);
                            rVar.m0(Q2);
                        }
                        w5.E(str2, F12, F13, j9, null, (r8.a) Q2, rVar, 0, 16);
                    }
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
        }
    }
}
