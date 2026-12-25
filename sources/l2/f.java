package l2;

import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final f f6128c = new j0(0, 2, 1);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        int i10;
        l0.a aVar2;
        s2.e eVar = (s2.e) aVar.e(1);
        if (eVar != null) {
            i10 = eVar.f8472a;
        } else {
            i10 = 0;
        }
        a aVar3 = (a) aVar.e(0);
        if (i10 > 0) {
            cVar = new b1.j2(cVar, i10);
        }
        if (k0Var != null) {
            aVar2 = new l0.a(1, k0Var, j2Var);
        } else {
            aVar2 = null;
        }
        aVar3.V(cVar, j2Var, jVar, aVar2);
    }
}
