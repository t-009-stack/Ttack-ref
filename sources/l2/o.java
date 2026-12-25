package l2;

import java.util.ArrayList;
import k2.j2;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final o f6149c = new j0(0, 1, 1);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        m2.e eVar;
        t1 t1Var = (t1) aVar.e(0);
        y0.h0 h0Var = (y0.h0) jVar.f8483j;
        if (h0Var != null && ((s2.f) h0Var.g(t1Var)) != null) {
            ArrayList arrayList = (ArrayList) jVar.f8484k;
            if (arrayList != null && (eVar = (m2.e) arrayList.remove(arrayList.size() - 1)) != null) {
                jVar.f8478d = eVar;
            }
            h0Var.k(t1Var);
        }
    }
}
