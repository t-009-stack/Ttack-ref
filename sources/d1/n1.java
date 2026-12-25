package d1;

import com.oxprobabillity.hardtack.cm;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class n1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.c0 f2557a = new k2.c0(new cm(18));

    public static final i a(k2.r rVar) {
        rVar.c0(282942128);
        j jVar = (j) rVar.k(f2557a);
        if (jVar == null) {
            rVar.q(false);
            return null;
        }
        boolean g5 = rVar.g(jVar);
        Object Q = rVar.Q();
        if (g5 || Q == k2.m.f5607a) {
            Object iVar = new i(jVar.f2518a, jVar.f2519b, jVar.f2520c, jVar.f2521d);
            rVar.m0(iVar);
            Q = iVar;
        }
        i iVar2 = (i) Q;
        rVar.q(false);
        return iVar2;
    }
}
