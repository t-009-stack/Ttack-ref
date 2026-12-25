package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class sm implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final sm f2180a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.sm, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2180a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.StarChart.Con", obj, 5);
        s0Var.l("name", false);
        s0Var.l("plain", false);
        s0Var.l("rank", false);
        s0Var.l("at", false);
        s0Var.l("lines", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        um umVar = (um) obj;
        s8.j.f("value", umVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = um.f2277f;
        a10.v(eVar, 0, umVar.f2278a);
        a10.v(eVar, 1, umVar.f2279b);
        a10.m(2, umVar.f2280c, eVar);
        a10.r(eVar, 3, (m9.a) gVarArr[3].getValue(), umVar.f2281d);
        a10.r(eVar, 4, (m9.a) gVarArr[4].getValue(), umVar.e);
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = um.f2277f;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, q9.f0.f7724a, gVarArr[3].getValue(), gVarArr[4].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = um.f2277f;
        int i10 = 0;
        int i11 = 0;
        String str = null;
        String str2 = null;
        List list = null;
        List list2 = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 != 3) {
                                if (x10 == 4) {
                                    list2 = (List) n9.l(eVar, 4, (m9.a) gVarArr[4].getValue(), list2);
                                    i10 |= 16;
                                } else {
                                    throw new m9.c(x10);
                                }
                            } else {
                                list = (List) n9.l(eVar, 3, (m9.a) gVarArr[3].getValue(), list);
                                i10 |= 8;
                            }
                        } else {
                            i11 = n9.z(eVar, 2);
                            i10 |= 4;
                        }
                    } else {
                        str2 = n9.w(eVar, 1);
                        i10 |= 2;
                    }
                } else {
                    str = n9.w(eVar, 0);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new um(i10, str, str2, i11, list, list2);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
