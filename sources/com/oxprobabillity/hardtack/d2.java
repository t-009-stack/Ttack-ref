package com.oxprobabillity.hardtack;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d2 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final d2 f1553a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.d2, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1553a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Chat.Saved", obj, 3);
        s0Var.l("people", false);
        s0Var.l("threads", false);
        s0Var.l("read", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        f2 f2Var = (f2) obj;
        s8.j.f("value", f2Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = f2.f1614d;
        a10.r(eVar, 0, (m9.a) gVarArr[0].getValue(), f2Var.f1615a);
        a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), f2Var.f1616b);
        a10.r(eVar, 2, (m9.a) gVarArr[2].getValue(), f2Var.f1617c);
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = f2.f1614d;
        return new m9.a[]{gVarArr[0].getValue(), gVarArr[1].getValue(), gVarArr[2].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = f2.f1614d;
        Map map = null;
        boolean z3 = true;
        int i10 = 0;
        Map map2 = null;
        Map map3 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 == 2) {
                            map3 = (Map) n9.l(eVar, 2, (m9.a) gVarArr[2].getValue(), map3);
                            i10 |= 4;
                        } else {
                            throw new m9.c(x10);
                        }
                    } else {
                        map2 = (Map) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), map2);
                        i10 |= 2;
                    }
                } else {
                    map = (Map) n9.l(eVar, 0, (m9.a) gVarArr[0].getValue(), map);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new f2(i10, map, map2, map3);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
