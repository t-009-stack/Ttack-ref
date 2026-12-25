package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class qn {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f2078a = k2.s.x(Boolean.TRUE);

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f2079b = k2.s.x(Boolean.FALSE);

    public static q a() {
        Object obj;
        k8.b bVar = q.V;
        bVar.getClass();
        c8.r rVar = new c8.r(4, bVar);
        while (true) {
            if (rVar.hasNext()) {
                obj = rVar.next();
                String name = ((q) obj).name();
                uk.f2252a.getClass();
                if (s8.j.b(name, (String) uk.f2256f.u(uk.f2253b[3]))) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        q qVar = (q) obj;
        if (qVar == null) {
            return q.S;
        }
        return qVar;
    }

    public static void b(q qVar) {
        s8.j.f("v", qVar);
        uk ukVar = uk.f2252a;
        String name = qVar.name();
        ukVar.getClass();
        s8.j.f("<set-?>", name);
        uk.f2256f.E(uk.f2253b[3], name);
    }
}
