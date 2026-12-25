package j1;

import com.oxprobabillity.hardtack.j5;
import com.oxprobabillity.hardtack.u4;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final u f4944a = new u(1);

    /* renamed from: b, reason: collision with root package name */
    public static final u f4945b = new u(2);

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f4946c = new f0(0);

    /* renamed from: d, reason: collision with root package name */
    public static final int f4947d = 9;
    public static final int e = 6;

    /* renamed from: f, reason: collision with root package name */
    public static final int f4948f = 10;

    /* renamed from: g, reason: collision with root package name */
    public static final int f4949g = 5;

    /* renamed from: h, reason: collision with root package name */
    public static final int f4950h = 15;

    public static final y2.r A(y2.r rVar, float f10, float f11) {
        return rVar.e(new g1(f10, f11, f10, f11));
    }

    public static y2.r B(y2.r rVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return A(rVar, f10, f11);
    }

    public static final y2.r C(y2.r rVar, float f10, float f11, float f12, float f13) {
        return rVar.e(new g1(f10, f11, f12, f13));
    }

    public static y2.r D(y2.r rVar, float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return C(rVar, f10, f11, f12, f13);
    }

    public static final y2.r E(y2.r rVar) {
        return rVar.e(new w1(new i4.z(29)));
    }

    public static final y2.r F(y2.r rVar) {
        return rVar.e(new w1(new g2(0)));
    }

    public static final long G(long j7) {
        a1 a1Var = a1.P;
        return u4.b.a(u4.a.j(j7), u4.a.h(j7), u4.a.i(j7), u4.a.g(j7));
    }

    public static final w0 H(e5.b bVar) {
        return new w0(bVar.f3067a, bVar.f3068b, bVar.f3069c, bVar.f3070d);
    }

    public static final void I(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y2.r] */
    public static final y2.r J(y2.r rVar) {
        x0 x0Var = x0.P;
        return rVar.e(new Object());
    }

    public static final y2.r K(y2.r rVar, e2 e2Var) {
        return rVar.e(new u0(e2Var));
    }

    public static final void a(y2.r rVar, y2.e eVar, s2.d dVar, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        boolean z3;
        int i14;
        int i15;
        rVar2.d0(380139498);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i12 = i15 | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            if (rVar2.g(eVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i12 |= i13;
        }
        int i17 = i12 | 384;
        if ((i10 & 3072) == 0) {
            if (rVar2.i(dVar)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i17 |= i14;
        }
        boolean z10 = false;
        if ((i17 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i17 & 1, z3)) {
            if (i16 != 0) {
                eVar = y2.c.P;
            }
            v3.n0 d10 = q.d(eVar, false);
            if ((i17 & 7168) == 2048) {
                z10 = true;
            }
            boolean g5 = rVar2.g(d10) | z10;
            Object Q = rVar2.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new a8.t(28, d10, dVar);
                rVar2.m0(Q);
            }
            v3.x.b(rVar, (r8.e) Q, rVar2, i17 & 14);
        } else {
            rVar2.W();
        }
        y2.e eVar2 = eVar;
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new j5(rVar, eVar2, dVar, i10, i11, 3);
        }
    }

    /* JADX WARN: Type inference failed for: r6v18, types: [j1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v19 */
    public static final void b(y2.r rVar, g gVar, i iVar, n0 n0Var, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Object obj;
        boolean z15;
        boolean z16;
        ?? r72;
        Object obj2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Object obj3 = y2.c.Y;
        rVar2.d0(-1956591841);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i11 = i18 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(gVar)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i11 |= i17;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(iVar)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i11 |= i16;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(obj3)) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i11 |= i15;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.e(Integer.MAX_VALUE)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i11 |= i14;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.e(Integer.MAX_VALUE)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i11 |= i13;
        }
        if ((12582912 & i10) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i11 |= i12;
        }
        int i19 = i11;
        if ((i19 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i19 & 1, z3)) {
            Object Q = rVar2.Q();
            Object obj4 = k2.m.f5607a;
            if (Q == obj4) {
                n0Var.getClass();
                i0 i0Var = i0.P;
                Q = new Object();
                rVar2.m0(Q);
            }
            k0 k0Var = (k0) Q;
            int i20 = i19 >> 3;
            if ((((i20 & 14) ^ 6) > 4 && rVar2.g(gVar)) || (i20 & 6) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((((i20 & 112) ^ 48) > 32 && rVar2.g(iVar)) || (i20 & 48) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z17 = z10 | z11;
            if ((((i20 & 896) ^ 384) > 256 && rVar2.g(obj3)) || (i20 & 384) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z18 = z12 | z17;
            if ((((i20 & 7168) ^ 3072) > 2048 && rVar2.e(Integer.MAX_VALUE)) || (i20 & 3072) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z19 = z18 | z13;
            if ((((57344 & i20) ^ 24576) > 16384 && rVar2.e(Integer.MAX_VALUE)) || (i20 & 24576) == 16384) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean g5 = z19 | z14 | rVar2.g(k0Var);
            Object Q2 = rVar2.Q();
            if (!g5 && Q2 != obj4) {
                obj = obj4;
            } else {
                obj = obj4;
                Object m0Var = new m0(gVar, iVar, gVar.a(), new Object(), iVar.a(), k0Var);
                rVar2.m0(m0Var);
                Q2 = m0Var;
            }
            m0 m0Var2 = (m0) Q2;
            if ((i19 & 29360128) == 8388608) {
                z15 = true;
            } else {
                z15 = false;
            }
            if ((i19 & 458752) == 131072) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z20 = z15 | z16;
            Object Q3 = rVar2.Q();
            if (!z20 && Q3 != obj) {
                r72 = 1;
                obj2 = Q3;
            } else {
                ArrayList arrayList = new ArrayList();
                r72 = 1;
                arrayList.add(new s2.d(new u4(dVar), true, -1192950673));
                n0Var.getClass();
                i0 i0Var2 = i0.P;
                rVar2.m0(arrayList);
                obj2 = arrayList;
            }
            s2.d dVar2 = new s2.d(new a1.i(r72, (List) obj2), r72, 1271844412);
            boolean g10 = rVar2.g(m0Var2);
            Object Q4 = rVar2.Q();
            if (g10 || Q4 == obj) {
                Q4 = new v3.s0(m0Var2);
                rVar2.m0(Q4);
            }
            v3.n0 n0Var2 = (v3.n0) Q4;
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, rVar);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(aVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(n0Var2, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            dVar2.e(rVar2, 0);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b1.u1(rVar, gVar, iVar, n0Var, dVar, i10, 4);
        }
    }

    public static final void c(y2.r rVar, final g gVar, final i iVar, y2.i iVar2, int i10, int i11, final s2.d dVar, k2.r rVar2, final int i12) {
        boolean z3;
        final y2.r rVar3;
        final y2.i iVar3;
        final int i13;
        final int i14;
        rVar2.d0(-1303174015);
        int i15 = i12 | 224262;
        if ((599187 & i15) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            y2.i iVar4 = y2.c.Y;
            n0 n0Var = n0.f5036i;
            y2.o oVar = y2.o.f9663a;
            b(oVar, gVar, iVar, n0Var, dVar, rVar2, 14380470);
            rVar3 = oVar;
            i13 = Integer.MAX_VALUE;
            i14 = Integer.MAX_VALUE;
            iVar3 = iVar4;
        } else {
            rVar2.W();
            rVar3 = rVar;
            iVar3 = iVar2;
            i13 = i10;
            i14 = i11;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(gVar, iVar, iVar3, i13, i14, dVar, i12) { // from class: j1.h0
                public final /* synthetic */ g Q;
                public final /* synthetic */ i R;
                public final /* synthetic */ y2.i S;
                public final /* synthetic */ int T;
                public final /* synthetic */ int U;
                public final /* synthetic */ s2.d V;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1573297);
                    d.c(y2.r.this, this.Q, this.R, this.S, this.T, this.U, this.V, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static j1 d(float f10, int i10) {
        float f11 = 0;
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return new j1(f11, f10, f11, f10);
    }

    public static final j1 e(float f10, float f11, float f12, float f13) {
        return new j1(f10, f11, f12, f13);
    }

    public static j1 f(float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return new j1(f10, f11, f12, f13);
    }

    public static final void g(k2.r rVar, y2.r rVar2) {
        p pVar = p.f5040c;
        int hashCode = Long.hashCode(rVar.T);
        y2.r c10 = y2.a.c(rVar, rVar2);
        k2.o1 m10 = rVar.m();
        x3.h.O.getClass();
        x3.f fVar = x3.g.f9317b;
        x3.b2 b2Var = rVar.f5632a;
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
        } else {
            rVar.p0();
        }
        k2.s.D(pVar, rVar, x3.g.f9320f);
        k2.s.D(m10, rVar, x3.g.e);
        k2.s.z(rVar, x3.g.f9322h);
        k2.s.D(c10, rVar, x3.g.f9319d);
        k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
        rVar.q(true);
    }

    public static final y2.r h(y2.r rVar, float f10, float f11) {
        return rVar.e(new e1(f10, f11, false));
    }

    public static y2.r j(y2.r rVar, float f10) {
        return rVar.e(new k(f10));
    }

    public static final float l(j1 j1Var, u4.m mVar) {
        if (mVar == u4.m.P) {
            return j1Var.c(mVar);
        }
        return j1Var.b(mVar);
    }

    public static final float m(j1 j1Var, u4.m mVar) {
        if (mVar == u4.m.P) {
            return j1Var.b(mVar);
        }
        return j1Var.c(mVar);
    }

    public static long n(long j7, a1 a1Var) {
        int i10;
        int g5;
        int j9;
        int h6;
        a1 a1Var2 = a1.P;
        if (a1Var == a1Var2) {
            i10 = u4.a.j(j7);
        } else {
            i10 = u4.a.i(j7);
        }
        if (a1Var == a1Var2) {
            g5 = u4.a.h(j7);
        } else {
            g5 = u4.a.g(j7);
        }
        if (a1Var == a1Var2) {
            j9 = u4.a.i(j7);
        } else {
            j9 = u4.a.j(j7);
        }
        if (a1Var == a1Var2) {
            h6 = u4.a.g(j7);
        } else {
            h6 = u4.a.h(j7);
        }
        return u4.b.a(i10, g5, j9, h6);
    }

    public static final y2.r o(y2.r rVar, f0 f0Var) {
        return rVar.e(new z1(f0Var));
    }

    public static long p(long j7, int i10) {
        int i11;
        int h6 = u4.a.h(j7);
        if ((i10 & 4) != 0) {
            i11 = u4.a.i(j7);
        } else {
            i11 = 0;
        }
        return u4.b.a(0, h6, i11, u4.a.g(j7));
    }

    public static final m1 q(v3.m0 m0Var) {
        Object i10 = m0Var.i();
        if (i10 instanceof m1) {
            return (m1) i10;
        }
        return null;
    }

    public static final float r(m1 m1Var) {
        if (m1Var != null) {
            return m1Var.f5032a;
        }
        return 0.0f;
    }

    public static final y2.r s(y2.r rVar) {
        return rVar.e(new w1(new i4.z(27)));
    }

    public static final boolean t(long j7, int i10, int i11) {
        int j9 = u4.a.j(j7);
        if (i10 <= u4.a.h(j7) && j9 <= i10) {
            int i12 = u4.a.i(j7);
            if (i11 <= u4.a.g(j7) && i12 <= i11) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final v3.o0 u(j1.l1 r25, int r26, int r27, int r28, int r29, int r30, v3.p0 r31, java.util.List r32, v3.c1[] r33, int r34, int r35, int[] r36, int r37) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.d.u(j1.l1, int, int, int, int, int, v3.p0, java.util.List, v3.c1[], int, int, int[], int):v3.o0");
    }

    public static final void v(v3.m0 m0Var, m0 m0Var2, long j7, r8.c cVar) {
        if (r(q(m0Var)) == 0.0f) {
            q(m0Var);
            v3.c1 e10 = m0Var.e(j7);
            cVar.g(e10);
            m0Var2.getClass();
            e10.h0();
            e10.e0();
            return;
        }
        m0Var2.getClass();
        m0Var.a0(m0Var.O(Integer.MAX_VALUE));
    }

    public static final y2.r w(y2.r rVar) {
        return rVar.e(new w1(new i4.z(28)));
    }

    public static final y2.r x(y2.r rVar, float f10, float f11) {
        return rVar.e(new e1(f10, f11, true));
    }

    public static final y2.r y(y2.r rVar, j1 j1Var) {
        return rVar.e(new i1(j1Var));
    }

    public static final y2.r z(y2.r rVar, float f10) {
        return rVar.e(new g1(f10, f10, f10, f10));
    }

    public abstract int i(int i10, int i11, u4.m mVar, v3.c1 c1Var, int i12);

    public Integer k(v3.c1 c1Var) {
        return null;
    }
}
