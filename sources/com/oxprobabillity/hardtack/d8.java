package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d8 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final d8 f1554a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.d8] */
    static {
        ?? obj = new Object();
        f1554a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.EmergencyNumbers.Entry", obj, 4);
        s0Var.l("any", true);
        s0Var.l("ambulance", true);
        s0Var.l("police", true);
        s0Var.l("fire", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        f8 f8Var = (f8) obj;
        s8.j.f("value", f8Var);
        String str = f8Var.f1624d;
        String str2 = f8Var.f1623c;
        String str3 = f8Var.f1622b;
        String str4 = f8Var.f1621a;
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        if (a10.x(eVar) || str4 != null) {
            a10.q(eVar, 0, q9.c1.f7711a, str4);
        }
        if (a10.x(eVar) || str3 != null) {
            a10.q(eVar, 1, q9.c1.f7711a, str3);
        }
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 2, q9.c1.f7711a, str2);
        }
        if (a10.x(eVar) || str != null) {
            a10.q(eVar, 3, q9.c1.f7711a, str);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{f2.d.q(c1Var), f2.d.q(c1Var), f2.d.q(c1Var), f2.d.q(c1Var)};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 == 3) {
                                str4 = (String) n9.a(eVar, 3, q9.c1.f7711a, str4);
                                i10 |= 8;
                            } else {
                                throw new m9.c(x10);
                            }
                        } else {
                            str3 = (String) n9.a(eVar, 2, q9.c1.f7711a, str3);
                            i10 |= 4;
                        }
                    } else {
                        str2 = (String) n9.a(eVar, 1, q9.c1.f7711a, str2);
                        i10 |= 2;
                    }
                } else {
                    str = (String) n9.a(eVar, 0, q9.c1.f7711a, str);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new f8(i10, str, str2, str3, str4);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
