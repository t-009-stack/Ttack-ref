package l2;

import k2.b2;
import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e f6126c = new j0(0, 2, 1);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        k2.a aVar2 = (k2.a) aVar.e(0);
        Object e = aVar.e(1);
        if (e instanceof b2) {
            b2 b2Var = (b2) e;
            ((m2.e) jVar.f8478d).b(b2Var);
            ((y0.i0) jVar.f8480g).a(b2Var);
        }
        if (j2Var.f5580n != 0) {
            k2.u.a("Can only append a slot if not current inserting");
        }
        int i10 = j2Var.f5575i;
        int i11 = j2Var.f5576j;
        int c10 = j2Var.c(aVar2);
        int g5 = j2Var.g(j2Var.r(c10 + 1), j2Var.f5569b);
        j2Var.f5575i = g5;
        j2Var.f5576j = g5;
        j2Var.x(1, c10);
        if (i10 >= g5) {
            i10++;
            i11++;
        }
        j2Var.f5570c[g5] = e;
        j2Var.f5575i = i10;
        j2Var.f5576j = i11;
    }
}
