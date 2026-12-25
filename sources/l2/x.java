package l2;

import java.util.Set;
import k2.b2;
import k2.j2;
import k2.t1;
import y0.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final x f6161c = new j0(0, 1, 1);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        t1 t1Var = (t1) aVar.e(0);
        Set set = (Set) jVar.f8475a;
        if (set == null) {
            return;
        }
        s2.f fVar = new s2.f(set);
        y0.h0 h0Var = (y0.h0) jVar.f8483j;
        if (h0Var == null) {
            long[] jArr = o0.f9596a;
            h0Var = new y0.h0();
            jVar.f8483j = h0Var;
        }
        h0Var.m(t1Var, fVar);
        ((m2.e) jVar.f8478d).b(new b2(fVar, -1));
    }
}
