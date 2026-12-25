package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c1 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ ab Q;

    public /* synthetic */ c1(ab abVar, int i10) {
        this.P = i10;
        this.Q = abVar;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        ab abVar = this.Q;
        switch (i10) {
            case 0:
                of ofVar = abVar.f1444a;
                lf lfVar = ofVar.f1995b;
                String str = ofVar.f1994a;
                if (lfVar == lf.T) {
                    k2.j1 j1Var = l8.f1892a;
                    l8.i();
                }
                nb nbVar = nb.f1948a;
                s8.j.f("id", str);
                ab j7 = nb.j(str);
                if (j7 != null) {
                    nb.c(str);
                    List d10 = nb.d();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : d10) {
                        if (!s8.j.b(((ab) obj).f1444a.f1994a, str)) {
                            arrayList.add(obj);
                        }
                    }
                    nb.o(arrayList);
                    g1.a(str);
                    nb.n();
                    k2.j1 j1Var2 = ui.f2238a;
                    ui.d(j7.e, "Modules/" + j7.f1444a.f2001i);
                }
                t3.e.remove(str);
                return a0Var;
            default:
                k2.j1 j1Var3 = l8.f1892a;
                l8.g(abVar.f1444a.f1994a);
                return a0Var;
        }
    }
}
