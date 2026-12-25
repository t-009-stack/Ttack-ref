package l2;

import k2.g2;
import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final t f6157c = new j0(0, 3, 1);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        l0.a aVar2;
        g2 g2Var = (g2) aVar.e(1);
        k2.a aVar3 = (k2.a) aVar.e(0);
        c cVar2 = (c) aVar.e(2);
        j2 d10 = g2Var.d();
        if (k0Var != null) {
            try {
                aVar2 = new l0.a(1, k0Var, j2Var);
            } catch (Throwable th) {
                d10.e(false);
                throw th;
            }
        } else {
            aVar2 = null;
        }
        if (!cVar2.f6122i.X()) {
            k2.u.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        cVar2.f6121h.W(cVar, d10, jVar, aVar2);
        d10.e(true);
        j2Var.d();
        aVar3.getClass();
        j2Var.A(g2Var, g2Var.a(aVar3));
        j2Var.k();
    }
}
