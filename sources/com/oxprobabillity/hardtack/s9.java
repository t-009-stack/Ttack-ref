package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class s9 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final s9 f2173a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.s9, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2173a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.GuideCategory", obj, 3);
        s0Var.l("id", false);
        s0Var.l("title", false);
        s0Var.l("symbol", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        u9 u9Var = (u9) obj;
        s8.j.f("value", u9Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        a10.v(eVar, 0, u9Var.f2232a);
        a10.v(eVar, 1, u9Var.f2233b);
        a10.v(eVar, 2, u9Var.f2234c);
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        String str = null;
        boolean z3 = true;
        int i10 = 0;
        String str2 = null;
        String str3 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 == 2) {
                            str3 = n9.w(eVar, 2);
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
        return new u9(i10, str, str2, str3);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
