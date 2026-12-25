package e1;

import a8.t;
import com.oxprobabillity.hardtack.b1;
import k2.r;
import k2.t1;
import w2.p;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final p f3020a = new p();

    public static void b(d dVar, r8.e eVar, s2.d dVar2, r8.a aVar, int i10) {
        if ((i10 & 8) != 0) {
            dVar2 = null;
        }
        dVar.f3020a.add(new s2.d(new b1(eVar, dVar, dVar2, aVar), true, -1789283891));
    }

    public final void a(c cVar, r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        rVar.d0(-798501095);
        if (rVar.g(cVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.g(this)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            p pVar = this.f3020a;
            int size = pVar.size();
            for (int i15 = 0; i15 < size; i15++) {
                ((r8.f) pVar.get(i15)).c(cVar, rVar, Integer.valueOf(i14 & 14));
            }
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new t(this, cVar, i10, 24);
        }
    }
}
