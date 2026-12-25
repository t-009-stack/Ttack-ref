package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class p implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final p f10129a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, y7.p, java.lang.Object] */
    static {
        ?? obj = new Object();
        f10129a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.atlas.GeoBounds", obj, 4);
        s0Var.l("west", false);
        s0Var.l("south", false);
        s0Var.l("east", false);
        s0Var.l("north", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        r rVar = (r) obj;
        s8.j.f("value", rVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        a10.g(eVar, 0, rVar.f10161a);
        a10.g(eVar, 1, rVar.f10162b);
        a10.g(eVar, 2, rVar.f10163c);
        a10.g(eVar, 3, rVar.f10164d);
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.r rVar = q9.r.f7782a;
        return new m9.a[]{rVar, rVar, rVar, rVar};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        double d10 = 0.0d;
        double d11 = 0.0d;
        double d12 = 0.0d;
        double d13 = 0.0d;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 == 3) {
                                d13 = n9.m(eVar, 3);
                                i10 |= 8;
                            } else {
                                throw new m9.c(x10);
                            }
                        } else {
                            d12 = n9.m(eVar, 2);
                            i10 |= 4;
                        }
                    } else {
                        d11 = n9.m(eVar, 1);
                        i10 |= 2;
                    }
                } else {
                    d10 = n9.m(eVar, 0);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new r(i10, d10, d11, d12, d13);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
