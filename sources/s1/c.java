package s1;

import java.util.List;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.j f8290a;

    static {
        d8.v vVar = d8.v.P;
        f8290a = new c8.j(vVar, vVar);
    }

    public static final void a(i4.g gVar, List list, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        rVar.d0(-1794596951);
        if ((i10 & 6) == 0) {
            if (rVar.g(gVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(list)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                i4.e eVar = (i4.e) list.get(i14);
                r8.f fVar = (r8.f) eVar.f4692a;
                int i15 = eVar.f4693b;
                int i16 = eVar.f4694c;
                Object Q = rVar.Q();
                if (Q == k2.m.f5607a) {
                    Q = b.f8285b;
                    rVar.m0(Q);
                }
                v3.n0 n0Var = (v3.n0) Q;
                int hashCode = Long.hashCode(rVar.T);
                k2.o1 m10 = rVar.m();
                y2.r c10 = y2.a.c(rVar, y2.o.f9663a);
                x3.h.O.getClass();
                x3.f fVar2 = x3.g.f9317b;
                rVar.f0();
                if (rVar.S) {
                    rVar.l(fVar2);
                } else {
                    rVar.p0();
                }
                k2.s.D(n0Var, rVar, x3.g.f9320f);
                k2.s.D(m10, rVar, x3.g.e);
                k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                k2.s.z(rVar, x3.g.f9322h);
                k2.s.D(c10, rVar, x3.g.f9319d);
                fVar.c(gVar.subSequence(i15, i16).Q, rVar, 0);
                rVar.q(true);
            }
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b1.j1(gVar, list, i10, 15);
        }
    }
}
