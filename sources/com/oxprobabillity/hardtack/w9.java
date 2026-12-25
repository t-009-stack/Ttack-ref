package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w9 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final w9 f2325a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.w9] */
    static {
        ?? obj = new Object();
        f2325a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.GuideStore.Pack", obj, 2);
        s0Var.l("category", false);
        s0Var.l("guides", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        y9 y9Var = (y9) obj;
        s8.j.f("value", y9Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = y9.f2397c;
        a10.r(eVar, 0, s9.f2173a, y9Var.f2398a);
        a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), y9Var.f2399b);
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        return new m9.a[]{s9.f2173a, y9.f2397c[1].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = y9.f2397c;
        u9 u9Var = null;
        boolean z3 = true;
        int i10 = 0;
        List list = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 == 1) {
                        list = (List) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), list);
                        i10 |= 2;
                    } else {
                        throw new m9.c(x10);
                    }
                } else {
                    u9Var = (u9) n9.l(eVar, 0, s9.f2173a, u9Var);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new y9(i10, u9Var, list);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
