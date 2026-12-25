package com.oxprobabillity.hardtack;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class gi implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final gi f1674a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.gi] */
    static {
        ?? obj = new Object();
        f1674a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Phrasebook.Phrase", obj, 3);
        s0Var.l("en", false);
        s0Var.l("tr", false);
        s0Var.l("say", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        ii iiVar = (ii) obj;
        s8.j.f("value", iiVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = ii.f1788d;
        String str = iiVar.f1789a;
        Map map = iiVar.f1791c;
        a10.v(eVar, 0, str);
        a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), iiVar.f1790b);
        if (a10.x(eVar) || map != null) {
            a10.q(eVar, 2, (m9.a) gVarArr[2].getValue(), map);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = ii.f1788d;
        return new m9.a[]{q9.c1.f7711a, gVarArr[1].getValue(), f2.d.q((m9.a) gVarArr[2].getValue())};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = ii.f1788d;
        String str = null;
        boolean z3 = true;
        int i10 = 0;
        Map map = null;
        Map map2 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 == 2) {
                            map2 = (Map) n9.a(eVar, 2, (m9.a) gVarArr[2].getValue(), map2);
                            i10 |= 4;
                        } else {
                            throw new m9.c(x10);
                        }
                    } else {
                        map = (Map) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), map);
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
        return new ii(i10, str, map, map2);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
