package com.oxprobabillity.hardtack;

import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ep implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final ep f1609a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.ep, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1609a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Words.Little", obj, 4);
        s0Var.l("stop", true);
        s0Var.l("openers", true);
        s0Var.l("pointers", true);
        s0Var.l("back", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        gp gpVar = (gp) obj;
        s8.j.f("value", gpVar);
        Set set = gpVar.f1686d;
        Set set2 = gpVar.f1685c;
        Set set3 = gpVar.f1684b;
        Set set4 = gpVar.f1683a;
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = gp.e;
        boolean x10 = a10.x(eVar);
        d8.x xVar = d8.x.P;
        if (x10 || !s8.j.b(set4, xVar)) {
            a10.r(eVar, 0, (m9.a) gVarArr[0].getValue(), set4);
        }
        if (a10.x(eVar) || !s8.j.b(set3, xVar)) {
            a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), set3);
        }
        if (a10.x(eVar) || !s8.j.b(set2, xVar)) {
            a10.r(eVar, 2, (m9.a) gVarArr[2].getValue(), set2);
        }
        if (a10.x(eVar) || !s8.j.b(set, xVar)) {
            a10.r(eVar, 3, (m9.a) gVarArr[3].getValue(), set);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = gp.e;
        return new m9.a[]{gVarArr[0].getValue(), gVarArr[1].getValue(), gVarArr[2].getValue(), gVarArr[3].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = gp.e;
        int i10 = 0;
        Set set = null;
        Set set2 = null;
        Set set3 = null;
        Set set4 = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 == 3) {
                                set4 = (Set) n9.l(eVar, 3, (m9.a) gVarArr[3].getValue(), set4);
                                i10 |= 8;
                            } else {
                                throw new m9.c(x10);
                            }
                        } else {
                            set3 = (Set) n9.l(eVar, 2, (m9.a) gVarArr[2].getValue(), set3);
                            i10 |= 4;
                        }
                    } else {
                        set2 = (Set) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), set2);
                        i10 |= 2;
                    }
                } else {
                    set = (Set) n9.l(eVar, 0, (m9.a) gVarArr[0].getValue(), set);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new gp(i10, set, set2, set3, set4);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
