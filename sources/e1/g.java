package e1;

import a8.v;
import c3.h;
import com.oxprobabillity.hardtack.j2;
import d1.n;
import f3.s;
import f3.y;
import i4.p0;
import j1.b1;
import j1.j;
import j1.n1;
import j1.p1;
import j1.q;
import j1.u;
import j1.u1;
import j1.w;
import j1.x;
import j1.x0;
import k2.c0;
import k2.m;
import k2.o1;
import k2.t1;
import s1.m0;
import s2.i;
import v3.n0;
import y2.o;
import y2.r;
import y4.a0;
import y4.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final c f3036a;

    static {
        a0 a0Var = a0.P;
        c0 c0Var = l.f9885a;
        a0 a0Var2 = a0.P;
        a0 a0Var3 = a0.P;
        long j7 = s.f3583c;
        long j9 = s.f3582b;
        f3036a = new c(j7, j9, j9, s.b(0.38f, j9), s.b(0.38f, j9));
    }

    public static final void a(c cVar, r rVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar2.d0(-527864079);
        if ((i10 & 6) == 0) {
            if (rVar2.g(cVar)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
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
            r f10 = n.f(h.i(rVar, e.f3024d, r1.e.a(e.e)), cVar.f3016a, y.f3602b);
            x0 x0Var = x0.P;
            r r4 = n.r(j1.d.B(j1.d.J(f10), 0.0f, e.f3028i, 1), n.q(rVar2), true);
            int i15 = (i11 << 3) & 7168;
            x a10 = w.a(j.f5013c, y2.c.f9650b0, rVar2, 0);
            int hashCode = Long.hashCode(rVar2.T);
            o1 m10 = rVar2.m();
            r c10 = y2.a.c(rVar2, r4);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            dVar.c(j1.y.f5088a, rVar2, Integer.valueOf(((i15 >> 6) & 112) | 6));
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new j2(cVar, rVar, dVar, i10, 4);
        }
    }

    public static final void b(r rVar, c cVar, r8.c cVar2, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z3;
        rVar2.d0(-625529233);
        int i17 = i11 & 1;
        if (i17 != 0) {
            i13 = i10 | 6;
        } else {
            if (rVar2.g(rVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i13 = i12 | i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i15 = i13 | 48;
        } else {
            if (rVar2.g(cVar)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i15 = i13 | i14;
        }
        if (rVar2.i(cVar2)) {
            i16 = 256;
        } else {
            i16 = 128;
        }
        int i19 = i15 | i16;
        if ((i19 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i19 & 1, z3)) {
            if (i17 != 0) {
                rVar = o.f9663a;
            }
            if (i18 != 0) {
                cVar = f3036a;
            }
            a(cVar, rVar, i.c(-250345048, new com.oxprobabillity.hardtack.e(24, cVar2, cVar), rVar2), rVar2, ((i19 << 3) & 112) | ((i19 >> 3) & 14) | 384);
        } else {
            rVar2.W();
        }
        r rVar3 = rVar;
        c cVar3 = cVar;
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new j2(rVar3, cVar3, cVar2, i10, i11);
        }
    }

    public static final void c(String str, boolean z3, c cVar, r rVar, r8.f fVar, r8.a aVar, k2.r rVar2, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        long j7;
        long j9;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        k2.r rVar3 = rVar2;
        rVar3.d0(-2001167027);
        if ((i10 & 6) == 0) {
            if (rVar3.g(str)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i11 = i17 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar3.h(z3)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i11 |= i16;
        }
        if ((i10 & 384) == 0) {
            if (rVar3.g(cVar)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar3.g(rVar)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (rVar3.i(fVar)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i11 |= i13;
        }
        if ((196608 & i10) == 0) {
            if (rVar3.i(aVar)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i11 |= i12;
        }
        int i18 = i11;
        if ((74899 & i18) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar3.T(i18 & 1, z10)) {
            y2.i iVar = e.f3025f;
            u uVar = j.f5011a;
            float f10 = e.f3027h;
            j1.h g5 = j.g(f10);
            if ((i18 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((458752 & i18) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z13 = z11 | z12;
            Object Q = rVar3.Q();
            if (z13 || Q == m.f5607a) {
                Q = new v(z3, aVar, 5);
                rVar3.m0(Q);
            }
            r e = n.l(rVar, z3, str, null, (r8.a) Q, 12).e(u1.f5062a);
            float f11 = e.f3021a;
            float f12 = e.f3022b;
            float f13 = e.f3023c;
            r B = j1.d.B(u1.o(e, f11, f13, f12, f13), f10, 0.0f, 2);
            p1 a10 = n1.a(g5, iVar, rVar3, 54);
            int hashCode = Long.hashCode(rVar3.T);
            o1 m10 = rVar3.m();
            r c10 = y2.a.c(rVar3, B);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar2);
            } else {
                rVar3.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar3, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar3, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar3, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar3, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar3, eVar4);
            if (fVar == null) {
                rVar3.c0(-1597947094);
                rVar3.q(false);
            } else {
                rVar3.c0(-1597947093);
                float f14 = e.f3029j;
                r k10 = u1.k(o.f9663a, f14, 0.0f, f14, f14, 2);
                n0 d10 = q.d(y2.c.P, false);
                int hashCode2 = Long.hashCode(rVar3.T);
                o1 m11 = rVar3.m();
                r c11 = y2.a.c(rVar3, k10);
                rVar3.f0();
                if (rVar3.S) {
                    rVar3.l(fVar2);
                } else {
                    rVar3.p0();
                }
                k2.s.D(d10, rVar3, eVar);
                k2.s.D(m11, rVar3, eVar2);
                a1.a.q(hashCode2, rVar3, eVar3, rVar3, dVar);
                k2.s.D(c11, rVar3, eVar4);
                if (z3) {
                    j7 = cVar.f3018c;
                } else {
                    j7 = cVar.e;
                }
                fVar.c(new s(j7), rVar3, 0);
                rVar3.q(true);
                rVar3.q(false);
            }
            if (z3) {
                j9 = cVar.f3017b;
            } else {
                j9 = cVar.f3019d;
            }
            long j10 = j9;
            p0 p0Var = new p0(j10, e.f3032m, e.f3033n, null, e.f3035p, null, e.f3026g, e.f3034o, null, 16613240);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            m0.b(str, new b1(1.0f, true), p0Var, 0, false, 1, 0, null, rVar3, (i18 & 14) | 1572864, 952);
            rVar3 = rVar3;
            rVar3.q(true);
        } else {
            rVar3.W();
        }
        t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new f(str, z3, cVar, rVar, fVar, aVar, i10);
        }
    }
}
