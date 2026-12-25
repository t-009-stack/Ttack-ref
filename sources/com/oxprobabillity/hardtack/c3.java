package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c3 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final c3 f1510a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.c3] */
    static {
        ?? obj = new Object();
        f1510a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.ChatTurn", obj, 2);
        s0Var.l("role", false);
        s0Var.l("text", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        f3 f3Var = (f3) obj;
        s8.j.f("value", f3Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        a10.r(eVar, 0, (m9.a) f3.f1618c[0].getValue(), f3Var.f1619a);
        a10.v(eVar, 1, f3Var.f1620b);
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        return new m9.a[]{f3.f1618c[0].getValue(), q9.c1.f7711a};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = f3.f1618c;
        e3 e3Var = null;
        boolean z3 = true;
        int i10 = 0;
        String str = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 == 1) {
                        str = n9.w(eVar, 1);
                        i10 |= 2;
                    } else {
                        throw new m9.c(x10);
                    }
                } else {
                    e3Var = (e3) n9.l(eVar, 0, (m9.a) gVarArr[0].getValue(), e3Var);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new f3(i10, e3Var, str);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
