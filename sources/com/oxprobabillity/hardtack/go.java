package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class go {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f1682a = k2.s.x(fo.P);

    public static void a() {
        fo foVar = (fo) d8.o.k0(fo.V, d().ordinal() - 1);
        if (foVar != null) {
            f1682a.setValue(foVar);
        }
    }

    public static void b() {
        uk.f2252a.getClass();
        cc.a aVar = uk.f2254c;
        y8.d[] dVarArr = uk.f2253b;
        aVar.E(dVarArr[0], Boolean.TRUE);
        uk.f2255d.E(dVarArr[1], Boolean.FALSE);
        f1682a.setValue(fo.P);
    }

    public static boolean c() {
        uk.f2252a.getClass();
        return ((Boolean) uk.f2255d.u(uk.f2253b[1])).booleanValue();
    }

    public static fo d() {
        return (fo) f1682a.getValue();
    }

    public static void e() {
        if (d() == fo.S && c()) {
            b();
            return;
        }
        fo foVar = (fo) d8.o.k0(fo.V, d().ordinal() + 1);
        if (foVar != null) {
            f1682a.setValue(foVar);
        }
    }
}
