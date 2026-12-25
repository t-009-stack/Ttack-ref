package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class oj implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final oj f2014a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.oj, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2014a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.ReleaseFeed", obj, 2);
        s0Var.l("direct", true);
        s0Var.l("play", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        qj qjVar = (qj) obj;
        s8.j.f("value", qjVar);
        uj ujVar = qjVar.f2075b;
        uj ujVar2 = qjVar.f2074a;
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        if (a10.x(eVar) || ujVar2 != null) {
            a10.q(eVar, 0, sj.f2179a, ujVar2);
        }
        if (a10.x(eVar) || ujVar != null) {
            a10.q(eVar, 1, sj.f2179a, ujVar);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        sj sjVar = sj.f2179a;
        return new m9.a[]{f2.d.q(sjVar), f2.d.q(sjVar)};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        uj ujVar = null;
        boolean z3 = true;
        int i10 = 0;
        uj ujVar2 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 == 1) {
                        ujVar2 = (uj) n9.a(eVar, 1, sj.f2179a, ujVar2);
                        i10 |= 2;
                    } else {
                        throw new m9.c(x10);
                    }
                } else {
                    ujVar = (uj) n9.a(eVar, 0, sj.f2179a, ujVar);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new qj(i10, ujVar, ujVar2);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
