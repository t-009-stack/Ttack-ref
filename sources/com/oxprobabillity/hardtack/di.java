package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class di implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final di f1565a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.di, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1565a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Phrasebook.Language", obj, 5);
        s0Var.l("code", false);
        s0Var.l("name", false);
        s0Var.l("native", false);
        s0Var.l("speech", false);
        s0Var.l("rtl", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        fi fiVar = (fi) obj;
        s8.j.f("value", fiVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        String str = fiVar.f1648a;
        boolean z3 = fiVar.e;
        a10.v(eVar, 0, str);
        a10.v(eVar, 1, fiVar.f1649b);
        a10.v(eVar, 2, fiVar.f1650c);
        a10.v(eVar, 3, fiVar.f1651d);
        if (a10.x(eVar) || z3) {
            a10.c(eVar, 4, z3);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, c1Var, c1Var, q9.g.f7728a};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        boolean z3 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z10 = true;
        while (z10) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 != 3) {
                                if (x10 == 4) {
                                    z3 = n9.f(eVar, 4);
                                    i10 |= 16;
                                } else {
                                    throw new m9.c(x10);
                                }
                            } else {
                                str4 = n9.w(eVar, 3);
                                i10 |= 8;
                            }
                        } else {
                            str3 = n9.w(eVar, 2);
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
                z10 = false;
            }
        }
        n9.y(eVar);
        return new fi(i10, str, str2, str3, str4, z3);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
