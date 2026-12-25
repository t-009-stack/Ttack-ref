package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w8 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final w8 f2324a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.w8] */
    static {
        ?? obj = new Object();
        f2324a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.FamilyPlan.Task", obj, 2);
        s0Var.l("text", false);
        s0Var.l("done", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        y8 y8Var = (y8) obj;
        s8.j.f("value", y8Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        String str = y8Var.f2395a;
        boolean z3 = y8Var.f2396b;
        a10.v(eVar, 0, str);
        if (a10.x(eVar) || z3) {
            a10.c(eVar, 1, z3);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        return new m9.a[]{q9.c1.f7711a, q9.g.f7728a};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        String str = null;
        boolean z3 = true;
        int i10 = 0;
        boolean z10 = false;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 == 1) {
                        z10 = n9.f(eVar, 1);
                        i10 |= 2;
                    } else {
                        throw new m9.c(x10);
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
        return new y8(i10, str, z10);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
