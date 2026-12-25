package com.oxprobabillity.hardtack;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class pm implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final pm f2048a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.pm, q9.z, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2048a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.StarChart.Chart", obj, 4);
        s0Var.l("stars", false);
        s0Var.l("names", false);
        s0Var.l("constellations", false);
        s0Var.l("glow", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        rm rmVar = (rm) obj;
        s8.j.f("value", rmVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = rm.e;
        a10.r(eVar, 0, (m9.a) gVarArr[0].getValue(), rmVar.f2147a);
        a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), rmVar.f2148b);
        a10.r(eVar, 2, (m9.a) gVarArr[2].getValue(), rmVar.f2149c);
        a10.r(eVar, 3, (m9.a) gVarArr[3].getValue(), rmVar.f2150d);
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = rm.e;
        return new m9.a[]{gVarArr[0].getValue(), gVarArr[1].getValue(), gVarArr[2].getValue(), gVarArr[3].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = rm.e;
        int i10 = 0;
        List list = null;
        Map map = null;
        List list2 = null;
        List list3 = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 == 3) {
                                list3 = (List) n9.l(eVar, 3, (m9.a) gVarArr[3].getValue(), list3);
                                i10 |= 8;
                            } else {
                                throw new m9.c(x10);
                            }
                        } else {
                            list2 = (List) n9.l(eVar, 2, (m9.a) gVarArr[2].getValue(), list2);
                            i10 |= 4;
                        }
                    } else {
                        map = (Map) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), map);
                        i10 |= 2;
                    }
                } else {
                    list = (List) n9.l(eVar, 0, (m9.a) gVarArr[0].getValue(), list);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new rm(i10, list, map, list2, list3);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
