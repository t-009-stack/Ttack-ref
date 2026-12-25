package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class wj implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final wj f2346a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.wj] */
    static {
        ?? obj = new Object();
        f2346a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.RepoInfo", obj, 4);
        s0Var.l("full_name", false);
        s0Var.l("default_branch", false);
        s0Var.l("description", true);
        s0Var.l("license", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        bk bkVar = (bk) obj;
        s8.j.f("value", bkVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        String str = bkVar.f1492a;
        ak akVar = bkVar.f1495d;
        String str2 = bkVar.f1494c;
        a10.v(eVar, 0, str);
        a10.v(eVar, 1, bkVar.f1493b);
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 2, q9.c1.f7711a, str2);
        }
        if (a10.x(eVar) || akVar != null) {
            a10.q(eVar, 3, yj.f2408a, akVar);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, f2.d.q(c1Var), f2.d.q(yj.f2408a)};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        ak akVar = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 == 3) {
                                akVar = (ak) n9.a(eVar, 3, yj.f2408a, akVar);
                                i10 |= 8;
                            } else {
                                throw new m9.c(x10);
                            }
                        } else {
                            str3 = (String) n9.a(eVar, 2, q9.c1.f7711a, str3);
                            i10 |= 4;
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
        return new bk(i10, str, str2, str3, akVar);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
