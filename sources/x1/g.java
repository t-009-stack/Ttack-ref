package x1;

import android.view.View;
import com.oxprobabillity.hardtack.gk;
import com.oxprobabillity.hardtack.zn;
import d2.c0;
import j1.q;
import k2.j1;
import k2.o1;
import k2.s;
import k2.s1;
import k2.t1;
import k2.z0;
import v3.n0;
import y2.r;
import y3.k0;
import y4.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final s2.d f9246a = new s2.d(new t1.a(1), false, 636288403);

    /* renamed from: b, reason: collision with root package name */
    public static final s2.d f9247b = new s2.d(new t1.a(2), false, -1357803046);

    public static final void a(r rVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        rVar2.d0(790527681);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(dVar)) {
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
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                j1 j1Var = new j1(null, k2.f.S);
                rVar2.m0(j1Var);
                Q = j1Var;
            }
            z0 z0Var = (z0) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = new zn(z0Var, 11);
                rVar2.m0(Q2);
            }
            r8.a aVar = (r8.a) Q2;
            z zVar = i.f9248a;
            z1.c h6 = f2.d.h(f9247b, rVar2, 6);
            s.b(new s1[]{z1.g.f10581b.a(e(aVar, rVar2, 2)), z1.g.f10580a.a(h6)}, s2.i.c(1070596993, new gk(rVar, z0Var, dVar, h6, aVar), rVar2), rVar2, 56);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new c0(rVar, dVar, i10, 5, (byte) 0);
        }
    }

    public static final void b(r rVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        rVar2.d0(155925518);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(dVar)) {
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
        if (rVar2.T(i11 & 1, z3)) {
            if (rVar2.k(z1.g.f10580a) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (rVar2.k(z1.g.f10581b) != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                rVar2.c0(-1977187922);
                n0 d10 = q.d(y2.c.P, true);
                int hashCode = Long.hashCode(rVar2.T);
                o1 m10 = rVar2.m();
                r c10 = y2.a.c(rVar2, rVar);
                x3.h.O.getClass();
                x3.f fVar = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar);
                } else {
                    rVar2.p0();
                }
                s.D(d10, rVar2, x3.g.f9320f);
                s.D(m10, rVar2, x3.g.e);
                s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                s.z(rVar2, x3.g.f9322h);
                s.D(c10, rVar2, x3.g.f9319d);
                dVar.e(rVar2, Integer.valueOf((i11 >> 3) & 14));
                rVar2.q(true);
                rVar2.q(false);
            } else if (z10) {
                rVar2.c0(-1976997706);
                c(rVar, dVar, rVar2, i11 & 126);
                rVar2.q(false);
            } else if (z11) {
                rVar2.c0(-1976846922);
                i.d(rVar, dVar, rVar2, i11 & 126);
                rVar2.q(false);
            } else {
                rVar2.c0(-1976716505);
                a(rVar, dVar, rVar2, i11 & 126);
                rVar2.q(false);
            }
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new c0(rVar, dVar, i10, 4, (byte) 0);
        }
    }

    public static final void c(r rVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        rVar2.d0(2064964257);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(dVar)) {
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
        if (rVar2.T(i11 & 1, z3)) {
            d(rVar, dVar, rVar2, ((i11 << 3) & 896) | (i11 & 14) | 48);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new c0(rVar, dVar, i10, 1, (byte) 0);
        }
    }

    public static final void d(r rVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar2.d0(771959668);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(null)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                j1 j1Var = new j1(null, k2.f.S);
                rVar2.m0(j1Var);
                Q = j1Var;
            }
            z0 z0Var = (z0) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = new zn(z0Var, 10);
                rVar2.m0(Q2);
            }
            s.a(z1.g.f10581b.a(e((r8.a) Q2, rVar2, 0)), s2.i.c(-291176396, new com.oxprobabillity.hardtack.k(rVar, z0Var, dVar, 11), rVar2), rVar2, 56);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new c0(rVar, dVar, i10, 2, (byte) 0);
        }
    }

    public static final f e(r8.a aVar, k2.r rVar, int i10) {
        View view = (View) rVar.k(k0.f9749f);
        boolean g5 = rVar.g(view);
        Object Q = rVar.Q();
        Object obj = k2.m.f5607a;
        if (g5 || Q == obj) {
            Q = new f(view, null, aVar);
            rVar.m0(Q);
        }
        f fVar = (f) Q;
        boolean i11 = rVar.i(fVar);
        Object Q2 = rVar.Q();
        if (i11 || Q2 == obj) {
            Q2 = new a(fVar, 3);
            rVar.m0(Q2);
        }
        s.d(fVar, (r8.c) Q2, rVar);
        return fVar;
    }
}
