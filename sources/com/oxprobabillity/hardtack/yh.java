package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class yh implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final yh f2406a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.yh] */
    static {
        ?? obj = new Object();
        f2406a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Phrasebook", obj, 2);
        s0Var.l("languages", true);
        s0Var.l("groups", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        ji jiVar = (ji) obj;
        s8.j.f("value", jiVar);
        List list = jiVar.f1838b;
        List list2 = jiVar.f1837a;
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = ji.f1835c;
        boolean x10 = a10.x(eVar);
        d8.v vVar = d8.v.P;
        if (x10 || !s8.j.b(list2, vVar)) {
            a10.r(eVar, 0, (m9.a) gVarArr[0].getValue(), list2);
        }
        if (a10.x(eVar) || !s8.j.b(list, vVar)) {
            a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), list);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = ji.f1835c;
        return new m9.a[]{gVarArr[0].getValue(), gVarArr[1].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = ji.f1835c;
        List list = null;
        boolean z3 = true;
        int i10 = 0;
        List list2 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 == 1) {
                        list2 = (List) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), list2);
                        i10 |= 2;
                    } else {
                        throw new m9.c(x10);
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
        return new ji(i10, list, list2);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
