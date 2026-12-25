package l2;

import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final j f6136c = new j0(0, 2, 1);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        int i10;
        int i11;
        s2.e eVar = (s2.e) aVar.e(0);
        int c10 = j2Var.c((k2.a) aVar.e(1));
        if (j2Var.f5586t >= c10) {
            k2.u.a("Check failed");
        }
        f2.a.G(j2Var, cVar, c10);
        int i12 = j2Var.f5586t;
        int i13 = j2Var.f5588v;
        while (i13 >= 0 && !j2Var.y(i13)) {
            i13 = j2Var.E(i13, j2Var.f5569b);
        }
        int i14 = i13 + 1;
        int i15 = 0;
        while (i14 < i12) {
            if (j2Var.v(i12, i14)) {
                if (j2Var.y(i14)) {
                    i15 = 0;
                }
                i14++;
            } else {
                if (j2Var.y(i14)) {
                    i11 = 1;
                } else {
                    i11 = j2Var.f5569b[(j2Var.r(i14) * 5) + 1] & 67108863;
                }
                i15 += i11;
                i14 += j2Var.u(i14);
            }
        }
        while (true) {
            i10 = j2Var.f5586t;
            if (i10 >= c10) {
                break;
            }
            if (j2Var.v(c10, i10)) {
                int i16 = j2Var.f5586t;
                if (i16 < j2Var.f5587u && (j2Var.f5569b[(j2Var.r(i16) * 5) + 1] & 1073741824) != 0) {
                    cVar.e(j2Var.D(j2Var.f5586t));
                    i15 = 0;
                }
                j2Var.P();
            } else {
                i15 += j2Var.L();
            }
        }
        if (i10 != c10) {
            k2.u.a("Check failed");
        }
        eVar.f8472a = i15;
    }
}
