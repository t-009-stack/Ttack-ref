package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ai implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final ai f1452a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.ai, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1452a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Phrasebook.Group", obj, 3);
        s0Var.l("title", false);
        s0Var.l("symbol", false);
        s0Var.l("phrases", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        ci ciVar = (ci) obj;
        s8.j.f("value", ciVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = ci.f1534d;
        a10.v(eVar, 0, ciVar.f1535a);
        a10.v(eVar, 1, ciVar.f1536b);
        a10.r(eVar, 2, (m9.a) gVarArr[2].getValue(), ciVar.f1537c);
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = ci.f1534d;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, gVarArr[2].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = ci.f1534d;
        String str = null;
        boolean z3 = true;
        int i10 = 0;
        String str2 = null;
        List list = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 == 2) {
                            list = (List) n9.l(eVar, 2, (m9.a) gVarArr[2].getValue(), list);
                            i10 |= 4;
                        } else {
                            throw new m9.c(x10);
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
        return new ci(i10, str, str2, list);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
