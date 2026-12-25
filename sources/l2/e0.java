package l2;

import k2.b2;
import k2.j2;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f6127c = new j0(1, 0, 2);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        int d10 = aVar.d(0);
        int i10 = j2Var.f5588v;
        int N = j2Var.N(j2Var.r(i10), j2Var.f5569b);
        int g5 = j2Var.g(j2Var.r(i10 + 1), j2Var.f5569b);
        for (int max = Math.max(N, g5 - d10); max < g5; max++) {
            Object obj = j2Var.f5570c[j2Var.h(max)];
            if (obj instanceof b2) {
                jVar.e((b2) obj);
            } else if (obj instanceof t1) {
                ((t1) obj).d();
            }
        }
        if (d10 <= 0) {
            k2.u.a("Check failed");
        }
        int i11 = j2Var.f5588v;
        int N2 = j2Var.N(j2Var.r(i11), j2Var.f5569b);
        int g10 = j2Var.g(j2Var.r(i11 + 1), j2Var.f5569b) - d10;
        if (g10 < N2) {
            k2.u.a("Check failed");
        }
        j2Var.J(g10, d10, i11);
        int i12 = j2Var.f5575i;
        if (i12 >= N2) {
            j2Var.f5575i = i12 - d10;
        }
    }
}
