package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o9 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final o9 f1988a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.o9, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1988a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Guide.Source", obj, 2);
        s0Var.l("name", false);
        s0Var.l("url", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        q9 q9Var = (q9) obj;
        s8.j.f("value", q9Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        a10.v(eVar, 0, q9Var.f2061a);
        a10.v(eVar, 1, q9Var.f2062b);
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        String str = null;
        boolean z3 = true;
        int i10 = 0;
        String str2 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 == 1) {
                        str2 = n9.w(eVar, 1);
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
        return new q9(i10, str, str2);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
