package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class yi implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final yi f2407a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.yi] */
    static {
        ?? obj = new Object();
        f2407a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Pressure", obj, 2);
        s0Var.l("t", false);
        s0Var.l("hPa", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        aj ajVar = (aj) obj;
        s8.j.f("value", ajVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        a10.o(eVar, 0, ajVar.f1453a);
        a10.g(eVar, 1, ajVar.f1454b);
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        return new m9.a[]{q9.l0.f7754a, q9.r.f7782a};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        long j7 = 0;
        double d10 = 0.0d;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 == 1) {
                        d10 = n9.m(eVar, 1);
                        i10 |= 2;
                    } else {
                        throw new m9.c(x10);
                    }
                } else {
                    j7 = n9.d(eVar, 0);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new aj(j7, i10, d10);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
