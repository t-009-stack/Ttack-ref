package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ya implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final ya f2400a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.ya, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2400a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.InstalledModule", obj, 5);
        s0Var.l("source", false);
        s0Var.l("bytes", false);
        s0Var.l("installedAt", false);
        s0Var.l("imported", true);
        s0Var.l("place", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        ab abVar = (ab) obj;
        s8.j.f("value", abVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        mf mfVar = mf.f1918a;
        of ofVar = abVar.f1444a;
        String str = abVar.e;
        boolean z3 = abVar.f1447d;
        a10.r(eVar, 0, mfVar, ofVar);
        a10.o(eVar, 1, abVar.f1445b);
        a10.o(eVar, 2, abVar.f1446c);
        if (a10.x(eVar) || z3) {
            a10.c(eVar, 3, z3);
        }
        if (a10.x(eVar) || !s8.j.b(str, "phone")) {
            a10.v(eVar, 4, str);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.l0 l0Var = q9.l0.f7754a;
        return new m9.a[]{mf.f1918a, l0Var, l0Var, q9.g.f7728a, q9.c1.f7711a};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        boolean z3 = false;
        of ofVar = null;
        String str = null;
        long j7 = 0;
        long j9 = 0;
        boolean z10 = true;
        while (z10) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 != 3) {
                                if (x10 == 4) {
                                    str = n9.w(eVar, 4);
                                    i10 |= 16;
                                } else {
                                    throw new m9.c(x10);
                                }
                            } else {
                                z3 = n9.f(eVar, 3);
                                i10 |= 8;
                            }
                        } else {
                            j9 = n9.d(eVar, 2);
                            i10 |= 4;
                        }
                    } else {
                        j7 = n9.d(eVar, 1);
                        i10 |= 2;
                    }
                } else {
                    ofVar = (of) n9.l(eVar, 0, mf.f1918a, ofVar);
                    i10 |= 1;
                }
            } else {
                z10 = false;
            }
        }
        n9.y(eVar);
        return new ab(i10, ofVar, j7, j9, z3, str);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
