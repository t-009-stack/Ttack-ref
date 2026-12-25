package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class yj implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final yj f2408a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.yj] */
    static {
        ?? obj = new Object();
        f2408a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.RepoInfo.L", obj, 1);
        s0Var.l("spdx_id", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        ak akVar = (ak) obj;
        s8.j.f("value", akVar);
        String str = akVar.f1455a;
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        if (a10.x(eVar) || str != null) {
            a10.q(eVar, 0, q9.c1.f7711a, str);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        return new m9.a[]{f2.d.q(q9.c1.f7711a)};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        String str = null;
        boolean z3 = true;
        int i10 = 0;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 == 0) {
                    str = (String) n9.a(eVar, 0, q9.c1.f7711a, str);
                    i10 = 1;
                } else {
                    throw new m9.c(x10);
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new ak(i10, str);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
