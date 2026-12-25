package d2;

import android.view.MotionEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.oxprobabillity.hardtack.a4;
import com.oxprobabillity.hardtack.cn;
import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.l4;
import com.oxprobabillity.hardtack.nj;
import com.oxprobabillity.hardtack.o6;
import com.oxprobabillity.hardtack.wn;
import com.oxprobabillity.hardtack.z2;
import com.oxprobabillity.hardtack.z3;
import f1.b3;
import java.util.ArrayList;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f1 {

    /* renamed from: a, reason: collision with root package name */
    public static final e3.c f2675a = new e3.c(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: b, reason: collision with root package name */
    public static f3.f f2676b;

    /* renamed from: c, reason: collision with root package name */
    public static f3.a f2677c;

    /* renamed from: d, reason: collision with root package name */
    public static h3.b f2678d;

    public static final e3.c A(v3.u uVar) {
        e3.c f10 = v3.x.f(uVar, true);
        long g5 = uVar.g(f10.e());
        float f11 = f10.f3044c;
        float f12 = f10.f3045d;
        long g10 = uVar.g((Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L));
        return new e3.c(Float.intBitsToFloat((int) (g5 >> 32)), Float.intBitsToFloat((int) (g5 & 4294967295L)), Float.intBitsToFloat((int) (g10 >> 32)), Float.intBitsToFloat((int) (g10 & 4294967295L)));
    }

    public static final void a(p pVar, y2.e eVar, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        int i12;
        int i13;
        boolean i14;
        int i15;
        rVar.d0(-1090171650);
        if ((i10 & 6) == 0) {
            if ((i10 & 8) == 0) {
                i14 = rVar.g(pVar);
            } else {
                i14 = rVar.i(pVar);
            }
            if (i14) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(eVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(dVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        boolean z11 = true;
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            if ((i11 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !rVar.g(pVar))) {
                z11 = false;
            }
            boolean z12 = z10 | z11;
            Object Q = rVar.Q();
            if (z12 || Q == k2.m.f5607a) {
                Q = new l(eVar, pVar);
                rVar.m0(Q);
            }
            y4.l.a((l) Q, null, new y4.z(false, y4.a0.P, false), dVar, rVar, ((i11 << 3) & 7168) | 384, 2);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(pVar, eVar, dVar, i10, 2);
        }
    }

    public static final void b(y2.r rVar, x xVar, r8.c cVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        boolean z3;
        r8.c cVar2;
        int i13;
        int i14;
        rVar2.d0(-917932944);
        int i15 = 2;
        int i16 = 4;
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
        if (rVar2.g(xVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i17 = i11 | i12;
        if ((i10 & 3072) == 0) {
            if (rVar2.i(dVar)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i17 |= i13;
        }
        int i18 = 0;
        int i19 = 1;
        if ((i17 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i17 & 1, z3)) {
            Object[] objArr = new Object[0];
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            Object obj2 = Q;
            if (Q == obj) {
                Object cnVar = new cn(27);
                rVar2.m0(cnVar);
                obj2 = cnVar;
            }
            h1 h1Var = (h1) v2.m.e(objArr, h1.f2685l, (r8.a) obj2, rVar2, 384);
            Object Q2 = rVar2.Q();
            Object obj3 = Q2;
            if (Q2 == obj) {
                Object d1Var = new d1(h1Var);
                rVar2.m0(d1Var);
                obj3 = d1Var;
            }
            d1 d1Var2 = (d1) obj3;
            Object obj4 = (y3.z0) rVar2.k(y3.e1.f9697f);
            Object Q3 = rVar2.Q();
            Object obj5 = Q3;
            if (Q3 == obj) {
                Object n9 = k2.s.n(rVar2);
                rVar2.m0(n9);
                obj5 = n9;
            }
            d9.x xVar2 = (d9.x) obj5;
            d1Var2.e = (m3.a) rVar2.k(y3.e1.f9703l);
            boolean g5 = rVar2.g(xVar2) | rVar2.g(obj4);
            Object Q4 = rVar2.Q();
            Object obj6 = Q4;
            if (g5 || Q4 == obj) {
                Object d0Var = new d0(i18, xVar2, obj4);
                rVar2.m0(d0Var);
                obj6 = d0Var;
            }
            d1Var2.f2655f = (r8.c) obj6;
            cVar2 = cVar;
            d1Var2.f2654d = new d0(i19, d1Var2, cVar2);
            d1Var2.l(xVar);
            rVar2.c0(-82280708);
            d1Var2.f2672w = t.b(v.Q, null, rVar2, 54);
            d1Var2.f2671v = xVar2;
            rVar2.q(false);
            d1Var2.h();
            c1 c1Var = new c1(i18, d1Var2, new b0(d1Var2, i15));
            y2.r rVar3 = y2.o.f9663a;
            y2.r s10 = d3.d.s(d3.d.j(v3.x.m(r3.h0.b(rVar3, c8.a0.f1343a, c1Var), new f0(d1Var2, i16)), d1Var2.f2657h), new f0(d1Var2, 5));
            boolean z10 = true;
            y2.r d10 = p3.c.d(r3.h0.b(d1.n.n(s10, true, null), 8675309, new a2.d(3, new f0(d1Var2, 6))), new z2(true ? 1 : 0, d1Var2));
            if (d1Var2.e() != null && d1Var2.g()) {
                x f10 = d1Var2.f();
                if (f10 != null) {
                    z10 = s8.j.b(f10.f2793a, f10.f2794b);
                }
                if (!z10) {
                    f4.z zVar = d1.f1.f2502a;
                    rVar3 = y2.a.a(rVar3, new b2.k(11, d1Var2));
                }
            }
            f(rVar.e(y1.h.a(d10.e(rVar3), new a9.v(19, d1Var2))), s2.i.c(-1799563674, new e0(d1Var2, h1Var, dVar), rVar2), rVar2, 48);
            boolean i20 = rVar2.i(d1Var2);
            Object Q5 = rVar2.Q();
            Object obj7 = Q5;
            if (i20 || Q5 == obj) {
                Object f0Var = new f0(d1Var2, 0);
                rVar2.m0(f0Var);
                obj7 = f0Var;
            }
            k2.s.d(d1Var2, (r8.c) obj7, rVar2);
        } else {
            cVar2 = cVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new z3(rVar, xVar, cVar2, dVar, i10);
        }
    }

    public static final void c(y2.r rVar, s2.d dVar, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        boolean z3;
        s2.d dVar2;
        k2.r rVar3;
        rVar2.d0(1949207773);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i13 = i10 | 6;
        } else {
            if (rVar2.g(rVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i13 = i12 | i10;
        }
        if ((i13 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            if (i14 != 0) {
                rVar = y2.o.f9663a;
            }
            y2.r rVar4 = rVar;
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(null);
                rVar2.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            x xVar = (x) z0Var.getValue();
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = new nj(z0Var, 7);
                rVar2.m0(Q2);
            }
            dVar2 = dVar;
            rVar3 = rVar2;
            b(rVar4, xVar, (r8.c) Q2, dVar2, rVar3, (i13 & 14) | 3456);
            rVar = rVar4;
        } else {
            dVar2 = dVar;
            rVar3 = rVar2;
            rVar3.W();
        }
        k2.t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new c0(rVar, dVar2, i10, i11);
        }
    }

    public static final void d(final p pVar, final boolean z3, final t4.j jVar, final boolean z10, long j7, final float f10, final y2.r rVar, k2.r rVar2, final int i10) {
        int i11;
        boolean z11;
        final long j9;
        int i12;
        long j10;
        boolean z12;
        final boolean z13;
        y2.g gVar;
        boolean z14;
        boolean z15;
        boolean z16;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean i17;
        int i18;
        rVar2.d0(-466280168);
        if ((i10 & 6) == 0) {
            if ((i10 & 8) == 0) {
                i17 = rVar2.g(pVar);
            } else {
                i17 = rVar2.i(pVar);
            }
            if (i17) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i11 = i18 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.h(z3)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i11 |= i16;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.e(jVar.ordinal())) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.h(z10)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i10 & 24576) == 0) {
            i11 |= 8192;
        }
        if ((1572864 & i10) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i11 |= i13;
        }
        if ((533651 & i11) != 533650) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (rVar2.T(i11 & 1, z11)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i12 = i11 & (-57345);
                j10 = j7;
            } else {
                i12 = i11 & (-57345);
                j10 = 9205357640488583168L;
            }
            rVar2.r();
            if (z3) {
                float f11 = s0.f2739a;
                if ((jVar == t4.j.P && !z10) || (jVar == t4.j.Q && z10)) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z13 = z16;
            } else {
                float f12 = s0.f2739a;
                if ((jVar == t4.j.P && !z10) || (jVar == t4.j.Q && z10)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            if (z13) {
                gVar = y2.a.f9645b;
            } else {
                gVar = y2.a.f9644a;
            }
            int i19 = i12 & 14;
            if (i19 != 4 && ((i12 & 8) == 0 || !rVar2.i(pVar))) {
                z14 = false;
            } else {
                z14 = true;
            }
            if ((i12 & 112) == 32) {
                z15 = true;
            } else {
                z15 = false;
            }
            boolean h6 = z14 | z15 | rVar2.h(z13);
            Object Q = rVar2.Q();
            if (h6 || Q == k2.m.f5607a) {
                Q = new r8.c() { // from class: d2.b
                    @Override // r8.c
                    public final Object g(Object obj) {
                        s1.e0 e0Var;
                        q0 q0Var;
                        boolean z17;
                        f4.a0 a0Var = (f4.a0) obj;
                        long a10 = p.this.a();
                        f4.z zVar = s0.f2741c;
                        if (z3) {
                            e0Var = s1.e0.Q;
                        } else {
                            e0Var = s1.e0.R;
                        }
                        if (z13) {
                            q0Var = q0.P;
                        } else {
                            q0Var = q0.R;
                        }
                        q0 q0Var2 = q0Var;
                        if ((9223372034707292159L & a10) != 9205357640488583168L) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        a0Var.a(zVar, new r0(e0Var, a10, q0Var2, z17));
                        return c8.a0.f1343a;
                    }
                };
                rVar2.m0(Q);
            }
            final y2.r b10 = f4.p.b(rVar, false, (r8.c) Q);
            final l2 l2Var = (l2) rVar2.k(y3.e1.f9710s);
            long j11 = j10;
            y2.g gVar2 = gVar;
            j9 = j11;
            a(pVar, gVar2, s2.i.c(1365123137, new r8.e() { // from class: d2.c
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    boolean z17;
                    k2.r rVar3 = (k2.r) obj;
                    int intValue = ((Integer) obj2).intValue();
                    if ((intValue & 3) != 2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (rVar3.T(intValue & 1, z17)) {
                        k2.s.a(y3.e1.f9710s.a(l2.this), s2.i.c(1260045569, new wn(j9, z13, b10, pVar), rVar3), rVar3, 56);
                    } else {
                        rVar3.W();
                    }
                    return c8.a0.f1343a;
                }
            }, rVar2), rVar2, i19 | 384);
        } else {
            rVar2.W();
            j9 = j7;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            final long j12 = j9;
            u10.f5679d = new r8.e() { // from class: d2.d
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f1.d(p.this, z3, jVar, z10, j12, f10, rVar, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void e(y2.r rVar, r8.a aVar, boolean z3, k2.r rVar2, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z10;
        int i14;
        rVar2.d0(2111672474);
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
        if (rVar2.i(aVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i11 | i12;
        if (rVar2.h(z3)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i16 = i15 | i13;
        if ((i16 & 147) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i16 & 1, z10)) {
            j1.d.g(rVar2, y2.a.a(j1.u1.n(rVar, s0.f2739a, s0.f2740b), new l4(aVar, z3, 3)));
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a4(rVar, aVar, z3, i10);
        }
    }

    public static final void f(y2.r rVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        rVar2.d0(-1854833411);
        if (rVar2.g(rVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i12 & 1, z3)) {
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = j1.f2698a;
                rVar2.m0(Q);
            }
            v3.n0 n0Var = (v3.n0) Q;
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, rVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(n0Var, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            dVar.e(rVar2, 6);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(rVar, dVar, i10, 22);
        }
    }

    public static final void g(boolean z3, t4.j jVar, v1 v1Var, k2.r rVar, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        long j7;
        float f10;
        s1.h1 d10;
        int i12;
        int i13;
        int i14;
        rVar.d0(-1344558920);
        if ((i10 & 6) == 0) {
            if (rVar.h(z3)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.e(jVar.ordinal())) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(v1Var)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        boolean z12 = false;
        if ((i11 & 147) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            int i15 = i11 & 14;
            if (i15 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean g5 = z11 | rVar.g(v1Var);
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (g5 || Q == obj) {
                Q = new b1(v1Var, z3);
                rVar.m0(Q);
            }
            s1.w0 w0Var = (s1.w0) Q;
            boolean i16 = rVar.i(v1Var);
            if (i15 == 4) {
                z12 = true;
            }
            boolean z13 = i16 | z12;
            Object Q2 = rVar.Q();
            if (z13 || Q2 == obj) {
                Q2 = new w1(v1Var, z3);
                rVar.m0(Q2);
            }
            p pVar = (p) Q2;
            boolean g10 = i4.o0.g(v1Var.n().f6872b);
            if (z3) {
                j7 = v1Var.n().f6872b >> 32;
            } else {
                j7 = v1Var.n().f6872b & 4294967295L;
            }
            int i17 = (int) j7;
            s1.q0 q0Var = v1Var.f2766d;
            if (q0Var != null && (d10 = q0Var.d()) != null) {
                f10 = s1.m0.w(d10.f8323a, i17);
            } else {
                f10 = 0.0f;
            }
            float f11 = f10;
            boolean i18 = rVar.i(w0Var);
            Object Q3 = rVar.Q();
            if (i18 || Q3 == obj) {
                Q3 = new h0(w0Var, 1);
                rVar.m0(Q3);
            }
            d(pVar, z3, jVar, g10, 0L, f11, r3.h0.b(y2.o.f9663a, w0Var, (PointerInputEventHandler) Q3), rVar, (i11 << 3) & 1008);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a4(z3, jVar, v1Var, i10, 3);
        }
    }

    public static final x h(t0 t0Var, g gVar) {
        boolean z3;
        if (t0Var.k() == i.P) {
            z3 = true;
        } else {
            z3 = false;
        }
        return new x(l(t0Var.f(), z3, true, t0Var.g(), gVar), l(t0Var.j(), z3, false, t0Var.i(), gVar), z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(r3.k0 r7, j8.a r8) {
        /*
            boolean r0 = r8 instanceof d2.k0
            if (r0 == 0) goto L13
            r0 = r8
            d2.k0 r0 = (d2.k0) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            d2.k0 r0 = new d2.k0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            r3.k0 r7 = r0.S
            za.b.H(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            za.b.H(r8)
        L34:
            r3.m r8 = r3.m.Q
            r0.S = r7
            r0.U = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            r3.l r8 = (r3.l) r8
            java.lang.Object r2 = r8.f7911a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            r3.u r6 = (r3.u) r6
            boolean r6 = r3.t.a(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.f1.i(r3.k0, j8.a):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
    
        if (r15 == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097 A[Catch: CancellationException -> 0x0032, TryCatch #0 {CancellationException -> 0x0032, blocks: (B:12:0x002d, B:13:0x00c7, B:15:0x00cf, B:17:0x00dc, B:19:0x00e8, B:21:0x00eb, B:24:0x00ee, B:27:0x00f2, B:35:0x0093, B:37:0x0097, B:38:0x0099, B:40:0x009d, B:42:0x00a1, B:44:0x00a5, B:46:0x00a9, B:48:0x00ad, B:49:0x00b2, B:58:0x0053, B:60:0x0061, B:61:0x0066, B:64:0x0064), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d A[Catch: CancellationException -> 0x0032, TryCatch #0 {CancellationException -> 0x0032, blocks: (B:12:0x002d, B:13:0x00c7, B:15:0x00cf, B:17:0x00dc, B:19:0x00e8, B:21:0x00eb, B:24:0x00ee, B:27:0x00f2, B:35:0x0093, B:37:0x0097, B:38:0x0099, B:40:0x009d, B:42:0x00a1, B:44:0x00a5, B:46:0x00a9, B:48:0x00ad, B:49:0x00b2, B:58:0x0053, B:60:0x0061, B:61:0x0066, B:64:0x0064), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1 A[Catch: CancellationException -> 0x0032, TryCatch #0 {CancellationException -> 0x0032, blocks: (B:12:0x002d, B:13:0x00c7, B:15:0x00cf, B:17:0x00dc, B:19:0x00e8, B:21:0x00eb, B:24:0x00ee, B:27:0x00f2, B:35:0x0093, B:37:0x0097, B:38:0x0099, B:40:0x009d, B:42:0x00a1, B:44:0x00a5, B:46:0x00a9, B:48:0x00ad, B:49:0x00b2, B:58:0x0053, B:60:0x0061, B:61:0x0066, B:64:0x0064), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, s8.t] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(r3.k0 r11, s1.w0 r12, r3.l r13, int r14, j8.a r15) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.f1.j(r3.k0, s1.w0, r3.l, int, j8.a):java.lang.Object");
    }

    public static final w k(t0 t0Var, u uVar, w wVar) {
        int i10;
        int i11;
        int i12;
        boolean z3;
        if (t0Var.a()) {
            i10 = uVar.f2750c;
        } else {
            i10 = uVar.f2751d;
        }
        int i13 = i10;
        if (t0Var.a()) {
            i11 = t0Var.g();
        } else {
            i11 = t0Var.i();
        }
        int i14 = uVar.f2749b;
        i4.l0 l0Var = uVar.f2752f;
        int i15 = uVar.e;
        if (i11 != i14) {
            return uVar.a(i13);
        }
        c8.h hVar = c8.h.Q;
        c8.g H = z.c.H(hVar, new o6(uVar, i13, 2));
        if (t0Var.a()) {
            i12 = uVar.f2751d;
        } else {
            i12 = uVar.f2750c;
        }
        c8.g H2 = z.c.H(hVar, new a0(uVar, i13, i12, t0Var, H));
        if (uVar.f2748a != wVar.f2790c) {
            return (w) H2.getValue();
        }
        if (i13 == i15) {
            return wVar;
        }
        if (((Number) H.getValue()).intValue() != l0Var.f4762b.d(i15)) {
            return (w) H2.getValue();
        }
        int i16 = wVar.f2789b;
        long k10 = l0Var.k(i16);
        boolean a10 = t0Var.a();
        if (i15 != -1) {
            if (i13 != i15) {
                if (uVar.b() == i.P) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!(a10 ^ z3)) {
                }
            }
            return uVar.a(i13);
        }
        int i17 = i4.o0.f4777c;
        if (i16 != ((int) (k10 >> 32)) && i16 != ((int) (k10 & 4294967295L))) {
            return uVar.a(i13);
        }
        return (w) H2.getValue();
    }

    public static final w l(u uVar, boolean z3, boolean z10, int i10, g gVar) {
        int i11;
        long j7;
        if (z10) {
            i11 = uVar.f2750c;
        } else {
            i11 = uVar.f2751d;
        }
        if (i10 != uVar.f2749b) {
            return uVar.a(i11);
        }
        long a10 = gVar.a(uVar, i11);
        if (z3 ^ z10) {
            int i12 = i4.o0.f4777c;
            j7 = a10 >> 32;
        } else {
            int i13 = i4.o0.f4777c;
            j7 = 4294967295L & a10;
        }
        return uVar.a((int) j7);
    }

    public static final j m(j jVar, j jVar2, u0 u0Var, long j7, w wVar) {
        if (wVar != null) {
            int compare = u0Var.f2757f.compare(Long.valueOf(wVar.f2790c), Long.valueOf(j7));
            if (compare < 0) {
                return j.P;
            }
            if (compare > 0) {
                return j.R;
            }
            return j.Q;
        }
        return y(jVar, jVar2);
    }

    public static final Object n(r3.y yVar, m mVar, s1.w0 w0Var, h8.c cVar) {
        r3.l0 l0Var = (r3.l0) yVar;
        l0Var.getClass();
        Object f10 = b3.f(yVar, new a2.c(new h(x3.l.v(l0Var).f9307q0), mVar, w0Var, null), cVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    public static final w o(w wVar, u uVar, int i10) {
        return new w(uVar.f2752f.a(i10), i10, wVar.f2790c);
    }

    public static final boolean p(e3.c cVar, long j7) {
        float f10 = cVar.f3042a;
        float f11 = cVar.f3044c;
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        if (f10 <= intBitsToFloat && intBitsToFloat <= f11) {
            float f12 = cVar.f3043b;
            float f13 = cVar.f3045d;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
            if (f12 <= intBitsToFloat2 && intBitsToFloat2 <= f13) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= r6.getHeight()) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final f3.f q(c3.d r27, float r28) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.f1.q(c3.d, float):f3.f");
    }

    public static final long r(d1 d1Var, long j7, w wVar) {
        v3.u uVar;
        int b10;
        long b11;
        long j9;
        float f10;
        i4.p pVar;
        int d10;
        float g5;
        float k10;
        i4.p pVar2;
        int d11;
        i4.p pVar3;
        int d12;
        float b12;
        i4.p pVar4;
        int d13;
        o c10 = d1Var.c(wVar);
        if (c10 != null && (uVar = d1Var.f2661l) != null) {
            c2.j jVar = c10.f2721c;
            v3.u c11 = c10.c();
            if (c11 != null) {
                int i10 = wVar.f2789b;
                i4.l0 l0Var = (i4.l0) jVar.a();
                if (l0Var == null) {
                    b10 = 0;
                } else {
                    b10 = c10.b(l0Var);
                }
                if (i10 <= b10) {
                    e3.b bVar = (e3.b) d1Var.f2668s.getValue();
                    s8.j.c(bVar);
                    float intBitsToFloat = Float.intBitsToFloat((int) (c11.t(uVar, bVar.f3041a) >> 32));
                    i4.l0 l0Var2 = (i4.l0) jVar.a();
                    if (l0Var2 == null) {
                        b11 = i4.o0.f4776b;
                    } else {
                        i4.p pVar5 = l0Var2.f4762b;
                        int b13 = c10.b(l0Var2);
                        if (b13 < 1) {
                            b11 = i4.o0.f4776b;
                        } else {
                            int d14 = pVar5.d(f2.e.l(i10, 0, b13 - 1));
                            b11 = i4.f0.b(l0Var2.h(d14), pVar5.c(d14, true));
                        }
                    }
                    if (i4.o0.c(b11)) {
                        i4.l0 l0Var3 = (i4.l0) jVar.a();
                        if (l0Var3 == null || (d13 = (pVar4 = l0Var3.f4762b).d(i10)) >= pVar4.f4783f) {
                            k10 = -1.0f;
                        } else {
                            k10 = l0Var3.f(d13);
                        }
                        j9 = 4294967295L;
                    } else {
                        j9 = 4294967295L;
                        int i11 = (int) (b11 >> 32);
                        i4.l0 l0Var4 = (i4.l0) jVar.a();
                        if (l0Var4 == null || (d11 = (pVar2 = l0Var4.f4762b).d(i11)) >= pVar2.f4783f) {
                            f10 = -1.0f;
                        } else {
                            f10 = l0Var4.f(d11);
                        }
                        int i12 = ((int) (b11 & 4294967295L)) - 1;
                        i4.l0 l0Var5 = (i4.l0) jVar.a();
                        if (l0Var5 == null || (d10 = (pVar = l0Var5.f4762b).d(i12)) >= pVar.f4783f) {
                            g5 = -1.0f;
                        } else {
                            g5 = l0Var5.g(d10);
                        }
                        k10 = f2.e.k(intBitsToFloat, Math.min(f10, g5), Math.max(f10, g5));
                    }
                    if (k10 != -1.0f) {
                        if (u4.l.a(j7, 0L) || Math.abs(intBitsToFloat - k10) <= ((int) (j7 >> 32)) / 2) {
                            i4.l0 l0Var6 = (i4.l0) jVar.a();
                            if (l0Var6 == null || (d12 = (pVar3 = l0Var6.f4762b).d(i10)) >= pVar3.f4783f) {
                                b12 = -1.0f;
                            } else {
                                float f11 = pVar3.f(d12);
                                b12 = ((pVar3.b(d12) - f11) / 2) + f11;
                            }
                            if (b12 == -1.0f) {
                                return 9205357640488583168L;
                            }
                            return uVar.t(c11, (Float.floatToRawIntBits(k10) << 32) | (Float.floatToRawIntBits(b12) & j9));
                        }
                        return 9205357640488583168L;
                    }
                    return 9205357640488583168L;
                }
                return 9205357640488583168L;
            }
            return 9205357640488583168L;
        }
        return 9205357640488583168L;
    }

    public static final int s(long j7, i4.l0 l0Var) {
        int i10 = (int) (4294967295L & j7);
        if (Float.intBitsToFloat(i10) <= 0.0f) {
            return 0;
        }
        float intBitsToFloat = Float.intBitsToFloat(i10);
        i4.p pVar = l0Var.f4762b;
        if (intBitsToFloat >= pVar.e) {
            return l0Var.f4761a.f4750a.Q.length();
        }
        return pVar.g(j7);
    }

    public static final long t(i4.l0 l0Var, int i10, boolean z3, boolean z10) {
        int max;
        boolean z11;
        int d10;
        float i11;
        i4.p pVar = l0Var.f4762b;
        long j7 = l0Var.f4763c;
        int d11 = pVar.d(i10);
        if (d11 >= pVar.f4783f) {
            return 9205357640488583168L;
        }
        if ((z3 && !z10) || (!z3 && z10)) {
            max = i10;
        } else {
            max = Math.max(i10 - 1, 0);
        }
        if (l0Var.a(max) == l0Var.i(i10)) {
            z11 = true;
        } else {
            z11 = false;
        }
        ArrayList arrayList = pVar.f4785h;
        pVar.l(i10);
        if (i10 == ((i4.g) pVar.f4779a.f1400a).Q.length()) {
            d10 = z.c.v(arrayList);
        } else {
            d10 = i4.f0.d(arrayList, i10);
        }
        i4.r rVar = (i4.r) arrayList.get(d10);
        i4.a aVar = rVar.f4791a;
        int d12 = rVar.d(i10);
        j4.j jVar = aVar.f4686d;
        if (z11) {
            i11 = jVar.h(d12, false);
        } else {
            i11 = jVar.i(d12, false);
        }
        float k10 = f2.e.k(i11, 0.0f, (int) (j7 >> 32));
        float k11 = f2.e.k(pVar.b(d11), 0.0f, (int) (j7 & 4294967295L));
        return (Float.floatToRawIntBits(k10) << 32) | (Float.floatToRawIntBits(k11) & 4294967295L);
    }

    public static final t4.j u(i4.l0 l0Var, int i10) {
        i4.k0 k0Var = l0Var.f4761a;
        i4.p pVar = l0Var.f4762b;
        if (k0Var.f4750a.Q.length() != 0) {
            int d10 = pVar.d(i10);
            if ((i10 != 0 && d10 == pVar.d(i10 - 1)) || (i10 != k0Var.f4750a.Q.length() && d10 == pVar.d(i10 + 1))) {
                return l0Var.a(i10);
            }
        }
        return l0Var.i(i10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public static final boolean v(r3.l lVar) {
        MotionEvent a10;
        ?? r02 = lVar.f7911a;
        int size = r02.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (((r3.u) r02.get(i10)).f7940i == 2) {
                i10++;
            } else {
                MotionEvent a11 = lVar.a();
                if ((a11 == null || !a11.isFromSource(8194)) && ((a10 = lVar.a()) == null || !a10.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean w(v1 v1Var, boolean z3) {
        v3.u c10;
        s1.q0 q0Var = v1Var.f2766d;
        if (q0Var != null && (c10 = q0Var.c()) != null) {
            return p(A(c10), v1Var.l(z3));
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00fd A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:13:0x00e5, B:15:0x00ed, B:17:0x00f1, B:19:0x00fd, B:21:0x0109, B:62:0x00be), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:34:0x0043, B:35:0x007a, B:37:0x0082, B:39:0x008e, B:41:0x009a, B:52:0x0061), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, s8.q] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object x(r3.k0 r10, d2.m r11, d2.h r12, r3.l r13, j8.a r14) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.f1.x(r3.k0, d2.m, d2.h, r3.l, j8.a):java.lang.Object");
    }

    public static final j y(j jVar, j jVar2) {
        int ordinal = jVar2.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return j.R;
                }
                throw new RuntimeException();
            }
            int ordinal2 = jVar.ordinal();
            if (ordinal2 != 0) {
                if (ordinal2 != 1) {
                    if (ordinal2 == 2) {
                        return j.R;
                    }
                    throw new RuntimeException();
                }
                return j.Q;
            }
            return j.P;
        }
        return j.P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 == r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00a3, B:15:0x00ab, B:17:0x00b7, B:19:0x00c3, B:21:0x00c6, B:24:0x00c9, B:28:0x00cd, B:32:0x0041, B:34:0x0064, B:36:0x0068, B:40:0x0086, B:45:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object z(r3.k0 r11, s1.w0 r12, r3.l r13, j8.a r14) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.f1.z(r3.k0, s1.w0, r3.l, j8.a):java.lang.Object");
    }
}
