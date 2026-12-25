package l2;

import java.util.ArrayList;
import k2.i2;
import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final u f6158c = new j0(1, 0, 2);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        k2.a aVar2;
        int c10;
        int i10;
        int d10 = aVar.d(0);
        if (j2Var.f5580n != 0) {
            k2.u.a("Cannot move a group while inserting");
        }
        if (d10 < 0) {
            k2.u.a("Parameter offset is out of bounds");
        }
        if (d10 != 0) {
            int i11 = j2Var.f5586t;
            int i12 = j2Var.f5588v;
            int i13 = j2Var.f5587u;
            int i14 = i11;
            while (d10 > 0) {
                i14 += j2Var.f5569b[(j2Var.r(i14) * 5) + 3];
                if (i14 > i13) {
                    k2.u.a("Parameter offset is out of bounds");
                }
                d10--;
            }
            int i15 = j2Var.f5569b[(j2Var.r(i14) * 5) + 3];
            int g5 = j2Var.g(j2Var.r(j2Var.f5586t), j2Var.f5569b);
            int g10 = j2Var.g(j2Var.r(i14), j2Var.f5569b);
            int i16 = i14 + i15;
            int g11 = j2Var.g(j2Var.r(i16), j2Var.f5569b);
            int i17 = g11 - g10;
            j2Var.x(i17, Math.max(j2Var.f5586t - 1, 0));
            j2Var.w(i15);
            int[] iArr = j2Var.f5569b;
            int r4 = j2Var.r(i16) * 5;
            d8.l.S(j2Var.r(i11) * 5, r4, (i15 * 5) + r4, iArr, iArr);
            if (i17 > 0) {
                Object[] objArr = j2Var.f5570c;
                int h6 = j2Var.h(g10 + i17);
                System.arraycopy(objArr, h6, objArr, g5, j2Var.h(g11 + i17) - h6);
            }
            int i18 = g10 + i17;
            int i19 = i18 - g5;
            int i20 = j2Var.f5577k;
            int i21 = j2Var.f5578l;
            int length = j2Var.f5570c.length;
            int i22 = j2Var.f5579m;
            int i23 = i11 + i15;
            int i24 = i11;
            while (i24 < i23) {
                int r10 = j2Var.r(i24);
                int i25 = i19;
                int g12 = j2Var.g(r10, iArr) - i25;
                if (i22 < r10) {
                    i10 = 0;
                } else {
                    i10 = i20;
                }
                int[] iArr2 = iArr;
                iArr2[(r10 * 5) + 4] = j2.i(j2.i(g12, i10, i21, length), j2Var.f5577k, j2Var.f5578l, j2Var.f5570c.length);
                i24++;
                i19 = i25;
                iArr = iArr2;
                i20 = i20;
            }
            int i26 = i16 + i15;
            int p5 = j2Var.p();
            int b10 = i2.b(j2Var.f5571d, i16, p5);
            ArrayList arrayList = new ArrayList();
            if (b10 >= 0) {
                while (b10 < j2Var.f5571d.size() && (c10 = j2Var.c((aVar2 = (k2.a) j2Var.f5571d.get(b10)))) >= i16 && c10 < i26) {
                    arrayList.add(aVar2);
                }
            }
            int i27 = i11 - i16;
            int size = arrayList.size();
            for (int i28 = 0; i28 < size; i28++) {
                k2.a aVar3 = (k2.a) arrayList.get(i28);
                int c11 = j2Var.c(aVar3) + i27;
                if (c11 >= j2Var.f5573g) {
                    aVar3.f5535a = -(p5 - c11);
                } else {
                    aVar3.f5535a = c11;
                }
                j2Var.f5571d.add(i2.b(j2Var.f5571d, c11, p5), aVar3);
            }
            if (j2Var.I(i16, i15)) {
                k2.u.a("Unexpectedly removed anchors");
            }
            j2Var.m(i12, j2Var.f5587u, i11);
            if (i17 > 0) {
                j2Var.J(i18, i17, i16 - 1);
            }
        }
    }
}
