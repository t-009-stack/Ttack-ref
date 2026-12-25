package com.oxprobabillity.hardtack;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t4 implements r8.f {
    public final /* synthetic */ int P;

    public /* synthetic */ t4(int i10) {
        this.P = i10;
    }

    private final Object A(Object obj, Object obj2, Object obj3) {
        boolean z3;
        double h6;
        String F1;
        char c10;
        String F12;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new k2.e1(0.0d);
                rVar.m0(Q);
            }
            k2.e1 e1Var = (k2.e1) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = k2.s.x(null);
                rVar.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            int[] iArr = {9, 1};
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = new a8.m(7, e1Var);
                rVar.m0(Q3);
            }
            boolean z12 = e9.z1(iArr, (r8.c) Q3, rVar);
            Double d10 = (Double) z0Var.getValue();
            if (d10 != null) {
                h6 = d10.doubleValue();
            } else {
                h6 = e1Var.h();
            }
            final double d11 = h6;
            uk.f2252a.getClass();
            final boolean b10 = s8.j.b(uk.k(), "metric");
            String str = u8.b.H(d11) + "°";
            if (z12) {
                F1 = e9.F1("above the horizon", new Object[0], null, null, 28);
            } else {
                F1 = e9.F1("This phone has no motion sensor", new Object[0], null, null, 28);
            }
            w5.c(str, null, F1, 0L, null, rVar, 0, 26);
            w5.P(s2.i.c(1025056168, new r8.e() { // from class: com.oxprobabillity.hardtack.z5
                @Override // r8.e
                public final Object e(Object obj4, Object obj5) {
                    boolean z10;
                    k2.r rVar2 = (k2.r) obj4;
                    int intValue2 = ((Integer) obj5).intValue();
                    if ((intValue2 & 3) != 2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (rVar2.T(intValue2 & 1, z10)) {
                        j1.d0 d0Var = j1.u1.f5062a;
                        Object Q4 = rVar2.Q();
                        if (Q4 == k2.m.f5607a) {
                            Q4 = new s4(5);
                            rVar2.m0(Q4);
                        }
                        y2.r a10 = f4.p.a(d0Var, (r8.c) Q4);
                        y2.j jVar = y2.c.T;
                        v3.n0 d12 = j1.q.d(jVar, false);
                        int hashCode = Long.hashCode(rVar2.T);
                        k2.o1 m10 = rVar2.m();
                        y2.r c11 = y2.a.c(rVar2, a10);
                        x3.h.O.getClass();
                        x3.f fVar2 = x3.g.f9317b;
                        rVar2.f0();
                        if (rVar2.S) {
                            rVar2.l(fVar2);
                        } else {
                            rVar2.p0();
                        }
                        x3.e eVar = x3.g.f9320f;
                        k2.s.D(d12, rVar2, eVar);
                        x3.e eVar2 = x3.g.e;
                        k2.s.D(m10, rVar2, eVar2);
                        Integer valueOf = Integer.valueOf(hashCode);
                        x3.e eVar3 = x3.g.f9321g;
                        k2.s.u(rVar2, valueOf, eVar3);
                        x3.d dVar = x3.g.f9322h;
                        k2.s.z(rVar2, dVar);
                        x3.e eVar4 = x3.g.f9319d;
                        k2.s.D(c11, rVar2, eVar4);
                        y2.o oVar = y2.o.f9663a;
                        y2.r m11 = j1.u1.m(oVar, 230);
                        long j7 = pn.b().f1924b;
                        r1.d dVar2 = r1.e.f7867a;
                        y2.r f10 = d1.n.f(m11, j7, dVar2);
                        v3.n0 d13 = j1.q.d(jVar, false);
                        int hashCode2 = Long.hashCode(rVar2.T);
                        k2.o1 m12 = rVar2.m();
                        y2.r c12 = y2.a.c(rVar2, f10);
                        rVar2.f0();
                        if (rVar2.S) {
                            rVar2.l(fVar2);
                        } else {
                            rVar2.p0();
                        }
                        k2.s.D(d13, rVar2, eVar);
                        k2.s.D(m12, rVar2, eVar2);
                        a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
                        k2.s.D(c12, rVar2, eVar4);
                        j1.q.a(d1.n.f(j1.u1.f(d0Var, 2), pn.b().f1926d, f3.y.f3602b), rVar2, 0);
                        j1.q.a(d1.n.f(j1.u1.n(c3.h.g(oVar, -((float) d11)), 210, 6), pn.b().f1928g, dVar2), rVar2, 0);
                        rVar2.q(true);
                        rVar2.q(true);
                    } else {
                        rVar2.W();
                    }
                    return c8.a0.f1343a;
                }
            }, rVar), rVar, 6);
            if (((Double) z0Var.getValue()) == null) {
                c10 = 28;
                F12 = e9.F1("Hold this angle", new Object[0], null, null, 28);
            } else {
                c10 = 28;
                F12 = e9.F1("Measure again", new Object[0], null, null, 28);
            }
            Object Q4 = rVar.Q();
            if (Q4 == fVar) {
                Q4 = new a8.u(16, z0Var, e1Var);
                rVar.m0(Q4);
            }
            w5.d(F12, null, 0L, 0L, false, false, false, null, null, (r8.a) Q4, rVar, 805306368, 510);
            w5.e(null, 0L, 14, s2.i.c(-1300993334, new r8.f() { // from class: com.oxprobabillity.hardtack.a6
                @Override // r8.f
                public final Object c(Object obj4, Object obj5, Object obj6) {
                    boolean z10;
                    double d12;
                    final double d13;
                    String F13;
                    String str2;
                    k2.r rVar2 = (k2.r) obj5;
                    int intValue2 = ((Integer) obj6).intValue();
                    s8.j.f("$this$Card", (j1.y) obj4);
                    if ((intValue2 & 17) != 16) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (rVar2.T(intValue2 & 1, z10)) {
                        w5.Q(e9.F1("Height of a tree or wall", new Object[0], null, null, 28), q8.j(22, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
                        w5.i(e9.F1("Look along the long edge of the phone at the top of the tree or wall. Count your steps to its foot to know the distance.", new Object[0], null, null, 28), null, null, 0, null, rVar2, 0, 30);
                        boolean z11 = b10;
                        if (z11) {
                            d12 = 1.0d;
                        } else {
                            d12 = 0.9144d;
                        }
                        uk.f2252a.getClass();
                        cc.a aVar = uk.f2275y;
                        y8.d[] dVarArr = uk.f2253b;
                        final double doubleValue = ((Number) aVar.u(dVarArr[22])).doubleValue();
                        double doubleValue2 = ((Number) uk.f2276z.u(dVarArr[23])).doubleValue();
                        String F14 = e9.F1("Distance {0}", new Object[]{x5.G(doubleValue)}, null, null, 28);
                        boolean c11 = rVar2.c(doubleValue) | rVar2.c(d12);
                        Object Q5 = rVar2.Q();
                        k2.f fVar2 = k2.m.f5607a;
                        if (c11 || Q5 == fVar2) {
                            final int i10 = 0;
                            final double d14 = d12;
                            Q5 = new r8.a() { // from class: com.oxprobabillity.hardtack.f6
                                @Override // r8.a
                                public final Object a() {
                                    switch (i10) {
                                        case 0:
                                            uk ukVar = uk.f2252a;
                                            double max = Math.max(2.0d, doubleValue - d14);
                                            ukVar.getClass();
                                            uk.f2275y.E(uk.f2253b[22], Double.valueOf(max));
                                            break;
                                        default:
                                            uk ukVar2 = uk.f2252a;
                                            double min = Math.min(200.0d, doubleValue + d14);
                                            ukVar2.getClass();
                                            uk.f2275y.E(uk.f2253b[22], Double.valueOf(min));
                                            break;
                                    }
                                    return c8.a0.f1343a;
                                }
                            };
                            rVar2.m0(Q5);
                        }
                        r8.a aVar2 = (r8.a) Q5;
                        boolean c12 = rVar2.c(doubleValue) | rVar2.c(d12);
                        Object Q6 = rVar2.Q();
                        if (!c12 && Q6 != fVar2) {
                            d13 = doubleValue;
                        } else {
                            final int i11 = 1;
                            final double d15 = d12;
                            d13 = doubleValue;
                            Q6 = new r8.a() { // from class: com.oxprobabillity.hardtack.f6
                                @Override // r8.a
                                public final Object a() {
                                    switch (i11) {
                                        case 0:
                                            uk ukVar = uk.f2252a;
                                            double max = Math.max(2.0d, d13 - d15);
                                            ukVar.getClass();
                                            uk.f2275y.E(uk.f2253b[22], Double.valueOf(max));
                                            break;
                                        default:
                                            uk ukVar2 = uk.f2252a;
                                            double min = Math.min(200.0d, d13 + d15);
                                            ukVar2.getClass();
                                            uk.f2275y.E(uk.f2253b[22], Double.valueOf(min));
                                            break;
                                    }
                                    return c8.a0.f1343a;
                                }
                            };
                            rVar2.m0(Q6);
                        }
                        w5.I(F14, null, aVar2, (r8.a) Q6, rVar2, 0);
                        if (z11) {
                            F13 = e9.F1("{0} m", new Object[]{e9.q1(doubleValue2, 1)}, null, null, 28);
                        } else {
                            F13 = e9.F1("{0} ft", new Object[]{e9.q1(3.28084d * doubleValue2, 1)}, null, null, 28);
                        }
                        String F15 = e9.F1("Eye height {0}", new Object[]{F13}, null, null, 28);
                        boolean c13 = rVar2.c(doubleValue2);
                        Object Q7 = rVar2.Q();
                        if (c13 || Q7 == fVar2) {
                            Q7 = new g6(doubleValue2, 0);
                            rVar2.m0(Q7);
                        }
                        r8.a aVar3 = (r8.a) Q7;
                        boolean c14 = rVar2.c(doubleValue2);
                        Object Q8 = rVar2.Q();
                        if (c14 || Q8 == fVar2) {
                            Q8 = new g6(doubleValue2, 1);
                            rVar2.m0(Q8);
                        }
                        w5.I(F15, null, aVar3, (r8.a) Q8, rVar2, 0);
                        double d16 = d11;
                        if (d16 < 85.0d) {
                            str2 = x5.G(Math.max(0.0d, (Math.tan((d16 * 3.141592653589793d) / 180) * d13) + doubleValue2));
                        } else {
                            str2 = "--";
                        }
                        w5.c(str2, null, e9.F1("tall", new Object[0], "measured height", null, 24), 0L, null, rVar2, 0, 26);
                    } else {
                        rVar2.W();
                    }
                    return c8.a0.f1343a;
                }
            }, rVar), rVar, 3456, 3);
            w5.i(e9.F1("Snow slopes between 30° and 45° are where most avalanches start. Lay the phone on a ski pole on the slope to check.", new Object[0], null, null, 28), null, null, 0, null, rVar, 0, 30);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object B(Object obj, Object obj2, Object obj3) {
        boolean z3;
        double d10;
        double d11;
        String F1;
        String F12;
        long j7;
        long j9;
        String F13;
        long j10;
        String F14;
        long j11;
        String F15;
        long j12;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new k2.h1(0L);
                rVar.m0(Q);
            }
            k2.h1 h1Var = (k2.h1) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = new w2.p();
                rVar.m0(Q2);
            }
            w2.p pVar = (w2.p) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = new k2.h1(0L);
                rVar.m0(Q3);
            }
            k2.h1 h1Var2 = (k2.h1) Q3;
            Long valueOf = Long.valueOf(h1Var.h());
            Object Q4 = rVar.Q();
            if (Q4 == fVar) {
                Q4 = new b2.c(h1Var, h1Var2, (h8.c) null, 6);
                rVar.m0(Q4);
            }
            k2.s.h(valueOf, rVar, (r8.e) Q4);
            if (h1Var.h() > 0) {
                d10 = Math.max(0L, h1Var2.h() - h1Var.h()) / 1000.0d;
            } else {
                Double d12 = (Double) d8.o.q0(pVar);
                if (d12 != null) {
                    d10 = d12.doubleValue();
                } else {
                    d10 = 0.0d;
                }
            }
            uk.f2252a.getClass();
            if (s8.j.b(uk.k(), "metric")) {
                d11 = 0.343d;
            } else {
                d11 = 0.2131d;
            }
            String q12 = e9.q1(d11 * d10, 1);
            if (s8.j.b(uk.k(), "metric")) {
                F1 = e9.F1("km", new Object[0], null, null, 28);
            } else {
                F1 = e9.F1("mi", new Object[0], null, null, 28);
            }
            if (h1Var.h() == 0) {
                if (pVar.isEmpty()) {
                    F12 = e9.F1("Tap when you see the flash", new Object[0], null, null, 28);
                } else {
                    F12 = e9.F1("away", new Object[0], "distance to the storm", null, 24);
                }
            } else {
                F12 = e9.F1("Tap when you hear thunder", new Object[0], null, null, 28);
            }
            if (d10 > 0.0d && d10 < 30.0d && h1Var.h() == 0) {
                j7 = pn.b().f1931j;
            } else {
                j7 = pn.b().e;
            }
            w5.c(q12, F1, F12, j7, null, rVar, 0, 16);
            j1.d0 d0Var = j1.u1.f5062a;
            Object Q5 = rVar.Q();
            if (Q5 == fVar) {
                Q5 = new a8.e1(pVar, h1Var, h1Var2, 1);
                rVar.m0(Q5);
            }
            y2.r X = w5.X(d0Var, false, null, null, null, (r8.a) Q5, rVar, 15);
            if (h1Var.h() == 0) {
                j9 = pn.b().f1928g;
            } else {
                j9 = pn.b().f1931j;
            }
            y2.r f10 = j1.u1.f(w5.S(X, j9, 24), 200);
            v3.n0 d13 = j1.q.d(y2.c.T, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, f10);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(d13, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            if (h1Var.h() == 0) {
                F13 = e9.F1("Flash", new Object[0], "lightning", null, 24);
            } else {
                F13 = e9.F1("Thunder", new Object[0], null, null, 28);
            }
            m4.z zVar = q8.f2058a;
            i4.p0 j13 = q8.j(54, q8.f2060c);
            if (h1Var.h() == 0) {
                j10 = pn.b().f1929h;
            } else {
                j10 = pn.b().f1932k;
            }
            w5.Q(F13, j13, j10, null, 0, null, false, 0.0f, rVar, 0, 248);
            k2.r rVar2 = rVar;
            rVar2.q(true);
            if (h1Var.h() > 0) {
                rVar2.c0(-31354594);
                String F16 = e9.F1("I heard nothing", new Object[0], null, null, 28);
                Object Q6 = rVar2.Q();
                if (Q6 == fVar) {
                    Q6 = new d6(h1Var, 0);
                    rVar2.m0(Q6);
                }
                w5.y(F16, null, false, false, null, (r8.a) Q6, rVar2, 196608, 30);
            } else {
                rVar2.c0(-971952050);
            }
            rVar2.q(false);
            Double d14 = (Double) d8.o.q0(pVar);
            if (d14 == null) {
                rVar2.c0(-971919253);
            } else {
                rVar2.c0(-971919252);
                double doubleValue = d14.doubleValue();
                if (doubleValue < 30.0d) {
                    F14 = e9.F1("Under 30 seconds is close enough to hit you. Get into a building or a closed car now, and stay 30 minutes after the last thunder.", new Object[0], null, null, 28);
                } else {
                    F14 = e9.F1("Not on top of you yet, but lightning can strike 16 km (10 miles) from the storm. Move towards shelter.", new Object[0], null, null, 28);
                }
                if (doubleValue < 30.0d) {
                    j11 = pn.b().f1931j;
                } else {
                    j11 = pn.b().e;
                }
                w5.Q(F14, null, j11, null, 0, null, false, 0.0f, rVar2, 0, 250);
                rVar2 = rVar2;
            }
            rVar2.q(false);
            if (pVar.size() > 1) {
                rVar2.c0(-971580484);
                double doubleValue2 = ((Number) pVar.get(pVar.size() - 1)).doubleValue() - ((Number) pVar.get(pVar.size() - 2)).doubleValue();
                if (Math.abs(doubleValue2) < 1.5d) {
                    F15 = e9.F1("Holding its distance.", new Object[0], null, null, 28);
                } else if (doubleValue2 < 0.0d) {
                    F15 = e9.F1("Coming closer.", new Object[0], null, null, 28);
                } else {
                    F15 = e9.F1("Moving away.", new Object[0], null, null, 28);
                }
                i4.p0 j14 = q8.j(22, q8.f2059b);
                if (doubleValue2 < -1.5d) {
                    j12 = pn.b().f1931j;
                } else {
                    j12 = pn.b().f1927f;
                }
                k2.r rVar3 = rVar2;
                w5.Q(F15, j14, j12, null, 0, null, false, 0.0f, rVar3, 0, 248);
                rVar2 = rVar3;
            } else {
                rVar2.c0(-971378674);
            }
            rVar2.q(false);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object C(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Sheet", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            y2.r D = j1.d.D(j1.d.B(d1.n.r(j1.u1.c(y2.o.f9663a, 0.9f), d1.n.q(rVar), true), jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 28, 7);
            j1.x a10 = j1.w.a(j1.j.g(22), y2.c.f9650b0, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, D);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            String F1 = e9.F1("Risks and responsibility", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.Q(F1, q8.j(30, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            nn.r(0, rVar);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object D(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Sheet", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            y2.r D = j1.d.D(j1.d.B(d1.n.r(j1.u1.c(y2.o.f9663a, 0.9f), d1.n.q(rVar), true), jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 28, 7);
            j1.x a10 = j1.w.a(j1.j.g(16), y2.c.f9650b0, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, D);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            String F1 = e9.F1("App language", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.Q(F1, q8.j(28, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            e9.P(0, rVar);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v53 */
    private final Object E(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.g1 g1Var;
        k2.h1 h1Var;
        k2.z0 z0Var;
        k2.r rVar;
        b1.d dVar;
        k2.z0 z0Var2;
        k2.g1 g1Var2;
        int i10;
        Object obj4;
        String F1;
        int i11;
        int i12;
        boolean z10;
        String F12;
        boolean z11;
        long j7;
        int i13;
        k2.r rVar2 = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(intValue & 1, z3)) {
            ag agVar = (ag) rVar2.k(w5.f2323a);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new k2.g1(0);
                rVar2.m0(Q);
            }
            k2.g1 g1Var3 = (k2.g1) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q2);
            }
            k2.z0 z0Var3 = (k2.z0) Q2;
            Object Q3 = rVar2.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q3);
            }
            k2.z0 z0Var4 = (k2.z0) Q3;
            Object Q4 = rVar2.Q();
            if (Q4 == fVar) {
                Q4 = new k2.g1(0);
                rVar2.m0(Q4);
            }
            k2.g1 g1Var4 = (k2.g1) Q4;
            Object Q5 = rVar2.Q();
            if (Q5 == fVar) {
                Q5 = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q5);
            }
            k2.z0 z0Var5 = (k2.z0) Q5;
            Object Q6 = rVar2.Q();
            if (Q6 == fVar) {
                Q6 = new k2.h1(0L);
                rVar2.m0(Q6);
            }
            k2.h1 h1Var2 = (k2.h1) Q6;
            w5.o(0, 0, rVar2, x5.N(z0Var4));
            Boolean bool = (Boolean) z0Var4.getValue();
            bool.getClass();
            Object Q7 = rVar2.Q();
            if (Q7 == fVar) {
                Q7 = new p6(z0Var4, g1Var4, z0Var5, h1Var2, z0Var3, (h8.c) null);
                g1Var = g1Var4;
                h1Var = h1Var2;
                z0Var = z0Var3;
                rVar2.m0(Q7);
            } else {
                g1Var = g1Var4;
                h1Var = h1Var2;
                z0Var = z0Var3;
            }
            k2.s.h(bool, rVar2, (r8.e) Q7);
            if (!((Boolean) z0Var4.getValue()).booleanValue()) {
                rVar2.c0(-1818435901);
                nn.f(6, 0, rVar2, true);
                List K = z.c.K(e9.F1("Adult", new Object[0], null, null, 28), e9.F1("Child", new Object[0], null, null, 28), e9.F1("Baby", new Object[0], null, null, 28));
                int h6 = g1Var3.h();
                Object Q8 = rVar2.Q();
                if (Q8 == fVar) {
                    Q8 = new h6(g1Var3, 1);
                    rVar2.m0(Q8);
                }
                w5.C(K, h6, null, null, (r8.c) Q8, rVar2, 24576, 12);
                rVar = rVar2;
                String F13 = e9.F1("With rescue breaths, 30 to 2", new Object[0], null, null, 28);
                boolean booleanValue = ((Boolean) z0Var.getValue()).booleanValue();
                Object Q9 = rVar.Q();
                if (Q9 == fVar) {
                    Q9 = new x(z0Var, 17);
                    rVar.m0(Q9);
                }
                w5.N(F13, booleanValue, null, (r8.c) Q9, rVar, 3072);
            } else {
                rVar = rVar2;
                rVar.c0(-1818268687);
            }
            rVar.q(false);
            j1.d0 d0Var = j1.u1.f5062a;
            y2.j jVar = y2.c.T;
            v3.n0 d10 = j1.q.d(jVar, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, d0Var);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(d10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar2 = x3.g.f9322h;
            k2.s.z(rVar, dVar2);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            Object Q10 = rVar.Q();
            if (Q10 == fVar) {
                Q10 = b1.e.a(0.6f);
                rVar.m0(Q10);
            }
            b1.d dVar3 = (b1.d) Q10;
            Boolean bool2 = (Boolean) z0Var4.getValue();
            bool2.getClass();
            Boolean bool3 = (Boolean) z0Var5.getValue();
            bool3.booleanValue();
            Integer valueOf2 = Integer.valueOf(g1Var.h());
            boolean i14 = rVar.i(dVar3);
            Object Q11 = rVar.Q();
            if (!i14 && Q11 != fVar) {
                dVar = dVar3;
                g1Var2 = g1Var3;
                z0Var2 = z0Var4;
            } else {
                Q11 = new a1.e0((Object) dVar3, z0Var4, z0Var5, (h8.c) null, 3);
                dVar = dVar3;
                z0Var2 = z0Var4;
                g1Var2 = g1Var3;
                rVar.m0(Q11);
            }
            k2.s.f(bool2, bool3, valueOf2, (r8.e) Q11, rVar);
            Object Q12 = rVar.Q();
            if (Q12 == fVar) {
                Q12 = new u(25, z0Var2, false);
                rVar.m0(Q12);
            }
            r8.a aVar = (r8.a) Q12;
            y2.o oVar = y2.o.f9663a;
            k2.z0 z0Var6 = z0Var2;
            k2.g1 g1Var5 = g1Var;
            y2.r m11 = j1.u1.m(w5.X(oVar, false, null, null, null, aVar, rVar, 15), 290);
            long j9 = pn.b().f1924b;
            r1.d dVar4 = r1.e.f7867a;
            y2.r f10 = d1.n.f(m11, j9, dVar4);
            Object Q13 = rVar.Q();
            if (Q13 == fVar) {
                Q13 = new x(z0Var6, 18);
                rVar.m0(Q13);
            }
            y2.r a10 = f4.p.a(f10, (r8.c) Q13);
            v3.n0 d11 = j1.q.d(jVar, false);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m12 = rVar.m();
            y2.r c11 = y2.a.c(rVar, a10);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(d11, rVar, eVar);
            k2.s.D(m12, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar2);
            k2.s.D(c11, rVar, eVar4);
            j1.d0 d0Var2 = j1.u1.f5064c;
            b1.d dVar5 = dVar;
            boolean i15 = rVar.i(dVar5);
            Object Q14 = rVar.Q();
            if (!i15 && Q14 != fVar) {
                i10 = 0;
            } else {
                i10 = 0;
                Q14 = new m6(dVar5, 0);
                rVar.m0(Q14);
            }
            j1.q.a(d1.n.f(f3.y.n(d0Var2, (r8.c) Q14), pn.b().f1931j, dVar4), rVar, i10);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9651c0, rVar, 48);
            int hashCode3 = Long.hashCode(rVar.T);
            k2.o1 m13 = rVar.m();
            y2.r c12 = y2.a.c(rVar, oVar);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m13, rVar, eVar2);
            a1.a.q(hashCode3, rVar, eVar3, rVar, dVar2);
            k2.s.D(c12, rVar, eVar4);
            if (((Boolean) z0Var6.getValue()).booleanValue()) {
                if (((Boolean) z0Var5.getValue()).booleanValue()) {
                    obj4 = null;
                    F1 = e9.F1("2 breaths", new Object[0], null, null, 28);
                } else {
                    F1 = String.valueOf(((Math.max(1, g1Var5.h()) - 1) % 30) + 1);
                    obj4 = null;
                }
            } else {
                obj4 = null;
                F1 = e9.F1("Start", new Object[0], null, null, 28);
            }
            m4.z zVar = q8.f2058a;
            if (((Boolean) z0Var6.getValue()).booleanValue() && !((Boolean) z0Var5.getValue()).booleanValue()) {
                i11 = 92;
            } else {
                i11 = 46;
            }
            ?? r23 = obj4;
            k2.r rVar3 = rVar;
            k2.g1 g1Var6 = g1Var2;
            w5.Q(F1, q8.j(i11, q8.f2060c), pn.b().f1932k, null, 1, null, false, 0.0f, rVar3, 24576, 232);
            if (((Boolean) z0Var6.getValue()).booleanValue() && !((Boolean) z0Var5.getValue()).booleanValue()) {
                rVar3.c0(72384374);
                i12 = 26;
                w5.Q(e9.F1("Push", new Object[0], r23, r23, 28), q8.j(26, q8.f2059b), pn.b().f1932k, null, 0, null, false, 0.0f, rVar3, 0, 248);
                z10 = false;
            } else {
                i12 = 26;
                z10 = false;
                rVar3.c0(-2051014221);
            }
            rVar3.q(z10);
            rVar3.q(true);
            rVar3.q(true);
            rVar3.q(true);
            if (((Boolean) z0Var6.getValue()).booleanValue()) {
                rVar3.c0(-1817136629);
                int W = (int) ((w5.W(500L, rVar3) - h1Var.h()) / 1000);
                if (W < 0) {
                    W = 0;
                }
                if (W % 120 > 110) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                String e = h7.e("%d:%02d", Integer.valueOf(W / 60), Integer.valueOf(W % 60));
                i4.p0 b10 = q8.b(i12, false);
                mh b11 = pn.b();
                if (z11) {
                    j7 = b11.f1931j;
                } else {
                    j7 = b11.f1927f;
                }
                w5.Q(e, b10, j7, d0Var, 0, new t4.k(3), false, 0.0f, rVar3, 3072, 208);
                if (z11) {
                    rVar3.c0(1742505178);
                    w5.Q(e9.F1("Swap with someone now", new Object[0], null, null, 28), q8.j(i12, q8.f2059b), pn.b().f1931j, d0Var, 0, new t4.k(3), false, 0.0f, rVar3, 3072, 208);
                    i13 = 0;
                } else {
                    i13 = 0;
                    rVar3.c0(-1816813423);
                }
                rVar3.q(i13);
                String F14 = e9.F1("Stop", new Object[i13], null, null, 28);
                Object Q15 = rVar3.Q();
                if (Q15 == fVar) {
                    Q15 = new u(21, z0Var6, i13);
                    rVar3.m0(Q15);
                }
                w5.y(F14, null, false, false, null, (r8.a) Q15, rVar3, 196608, 30);
                rVar3.q(false);
            } else {
                rVar3.c0(-1816761839);
                rVar3.q(false);
            }
            j1.x a12 = j1.w.a(j1.j.g(8), y2.c.f9650b0, rVar3, 6);
            int hashCode4 = Long.hashCode(rVar3.T);
            k2.o1 m14 = rVar3.m();
            y2.r c13 = y2.a.c(rVar3, oVar);
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar2);
            } else {
                rVar3.p0();
            }
            k2.s.D(a12, rVar3, eVar);
            k2.s.D(m14, rVar3, eVar2);
            a1.a.q(hashCode4, rVar3, eVar3, rVar3, dVar2);
            k2.s.D(c13, rVar3, eVar4);
            int h10 = g1Var6.h();
            if (h10 != 0) {
                if (h10 != 1) {
                    F12 = e9.F1("Centre of the chest, two thumbs or two fingers just below the nipples. Push about 4 cm (1.5 inches). Start with rescue breaths if you can.", new Object[0], null, null, 28);
                } else {
                    F12 = e9.F1("Middle of the chest, one or two hands. Push about 5 cm (2 inches), a third of the chest.", new Object[0], null, null, 28);
                }
            } else {
                F12 = e9.F1("Middle of the chest, two hands, arms straight. Push 5 to 6 cm (2 inches) deep.", new Object[0], null, null, 28);
            }
            w5.Q(F12, null, 0L, null, 0, null, false, 0.0f, rVar3, 0, 254);
            w5.Q(e9.F1("Let the chest come all the way back up. Don't stop until help takes over, a defibrillator says so, or they breathe normally.", new Object[0], null, null, 28), null, 0L, null, 0, null, false, 0.0f, rVar3, 0, 254);
            rVar3.q(true);
            String F15 = e9.F1("Full CPR guide", new Object[0], null, null, 28);
            boolean g5 = rVar3.g(agVar);
            Object Q16 = rVar3.Q();
            if (g5 || Q16 == fVar) {
                Q16 = new a8.u(18, agVar, g1Var6);
                rVar3.m0(Q16);
            }
            w5.y(F15, null, false, false, null, (r8.a) Q16, rVar3, 0, 30);
        } else {
            rVar2.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.String, java.lang.Number] */
    private final Object F(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.z0 z0Var;
        k2.g1 g1Var;
        float f10;
        int i10;
        Object obj4;
        String F1;
        long j7;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        boolean z10 = false;
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            Object obj5 = k2.m.f5607a;
            if (Q == obj5) {
                Q = z.c.K(new c8.j(e9.F1("Even, 4-4-4-4", new Object[0], null, null, 28), z.c.K(new c8.j(e9.F1("Breathe in", new Object[0], null, null, 28), 4), new c8.j(e9.F1("Hold", new Object[0], "breath", null, 24), 4), new c8.j(e9.F1("Breathe out", new Object[0], null, null, 28), 4), new c8.j(e9.F1("Hold", new Object[0], "breath", null, 24), 4))), new c8.j(e9.F1("Long breath out, 4-6", new Object[0], null, null, 28), z.c.K(new c8.j(e9.F1("Breathe in", new Object[0], null, null, 28), 4), new c8.j(e9.F1("Breathe out", new Object[0], null, null, 28), 6))));
                rVar.m0(Q);
            }
            List list = (List) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj5) {
                Q2 = new k2.g1(0);
                rVar.m0(Q2);
            }
            k2.g1 g1Var2 = (k2.g1) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == obj5) {
                Q3 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q3);
            }
            k2.z0 z0Var2 = (k2.z0) Q3;
            Object Q4 = rVar.Q();
            if (Q4 == obj5) {
                Q4 = new k2.g1(0);
                rVar.m0(Q4);
            }
            k2.g1 g1Var3 = (k2.g1) Q4;
            w5.o(0, 0, rVar, ((Boolean) z0Var2.getValue()).booleanValue());
            Boolean bool = (Boolean) z0Var2.getValue();
            bool.getClass();
            Integer valueOf = Integer.valueOf(g1Var2.h());
            boolean i11 = rVar.i(list);
            Object Q5 = rVar.Q();
            if (!i11 && Q5 != obj5) {
                z0Var = z0Var2;
                g1Var = g1Var2;
            } else {
                Q5 = new q6(list, g1Var3, z0Var2, g1Var2, null);
                z0Var = z0Var2;
                g1Var = g1Var2;
                rVar.m0(Q5);
            }
            k2.s.g(bool, valueOf, (r8.e) Q5, rVar);
            List list2 = (List) ((c8.j) list.get(g1Var.h())).Q;
            int h6 = g1Var3.h();
            int v10 = z.c.v(list2);
            if (h6 > v10) {
                h6 = v10;
            }
            c8.j jVar = (c8.j) list2.get(h6);
            ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((c8.j) it.next()).P);
            }
            int h10 = g1Var.h();
            Object Q6 = rVar.Q();
            if (Q6 == obj5) {
                Q6 = new b1.k0(11, g1Var, z0Var);
                rVar.m0(Q6);
            }
            w5.C(arrayList, h10, null, null, (r8.c) Q6, rVar, 24576, 12);
            y2.r B = j1.d.B(j1.u1.f5062a, 0.0f, 20, 1);
            y2.j jVar2 = y2.c.T;
            v3.n0 d10 = j1.q.d(jVar2, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, B);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(d10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf2 = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf2, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            if (((Boolean) z0Var.getValue()).booleanValue() && (g1Var3.h() == 0 || (list2.size() > 2 && g1Var3.h() == 1))) {
                f10 = 1.0f;
            } else {
                f10 = 0.45f;
            }
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                i10 = ((Number) jVar.Q).intValue() * 1000;
            } else {
                i10 = 350;
            }
            k2.u2 b10 = b1.h.b(f10, b1.e.p(i10, 2, b1.a0.f561a), "breath", rVar, 3072, 20);
            Object Q7 = rVar.Q();
            if (Q7 == obj5) {
                Q7 = new u(24, z0Var, z10);
                rVar.m0(Q7);
            }
            long j9 = pn.b().f1926d;
            r1.d dVar2 = r1.e.f7867a;
            y2.r h11 = d1.n.h(j1.u1.m(w5.X(y2.o.f9663a, false, null, null, null, (r8.a) Q7, rVar, 15), 300), 2, j9, dVar2);
            boolean g5 = rVar.g(jVar);
            Object Q8 = rVar.Q();
            if (g5 || Q8 == obj5) {
                Q8 = new b1.k0(12, jVar, z0Var);
                rVar.m0(Q8);
            }
            y2.r a10 = f4.p.a(h11, (r8.c) Q8);
            v3.n0 d11 = j1.q.d(jVar2, false);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, a10);
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            j1.d0 d0Var = j1.u1.f5064c;
            float floatValue = ((Number) b10.getValue()).floatValue();
            j1.q.a(d1.n.f(c3.h.h(d0Var, floatValue, floatValue), f3.s.b(0.85f, pn.b().f1936o), dVar2), rVar, 0);
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                F1 = (String) jVar.P;
                obj4 = null;
            } else {
                obj4 = null;
                F1 = e9.F1("Start", new Object[0], null, null, 28);
            }
            String str = F1;
            m4.z zVar = q8.f2058a;
            i4.p0 j10 = q8.j(36, q8.f2060c);
            if (((Boolean) z0Var.getValue()).booleanValue() && ((Number) b10.getValue()).floatValue() > 0.6f) {
                j7 = pn.b().f1923a;
            } else {
                j7 = pn.b().e;
            }
            ?? r02 = obj4;
            w5.Q(str, j10, j7, null, 0, null, false, 0.0f, rVar, 0, 248);
            rVar.q(true);
            rVar.q(true);
            w5.i(e9.F1("Panic makes you waste air, warmth and good decisions. Two minutes of slow breathing brings your heart rate down. Then look at what you have, and pick one next thing to do.", new Object[0], r02, r02, 28), null, q8.c(), 0, null, rVar, 0, 26);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x059c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0543  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object G(java.lang.Object r43, java.lang.Object r44, java.lang.Object r45) {
        /*
            Method dump skipped, instructions count: 1601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.t4.G(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    private final Object d(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$TextButton", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            w5.Q(e9.F1("OK", new Object[0], null, null, 28), q8.j(20, q8.f2059b), pn.b().f1930i, null, 0, null, false, 0.0f, rVar, 0, 248);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("<this>", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!rVar.T(intValue & 1, z3)) {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("<this>", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!rVar.T(intValue & 1, z3)) {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("<this>", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!rVar.T(intValue & 1, z3)) {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("<this>", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!rVar.T(intValue & 1, z3)) {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("<this>", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!rVar.T(intValue & 1, z3)) {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        r8.a aVar = (r8.a) obj;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("it", aVar);
        if ((intValue & 6) == 0) {
            if (rVar.i(aVar)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            intValue |= i10;
        }
        if ((intValue & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            e9.y(aVar, rVar, intValue & 14);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        boolean z3;
        String F1;
        float f10;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$PageFrame", (j1.y) obj);
        int i10 = 1;
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            String F12 = e9.F1("The AI reads your books and guides and answers with the page it used. Nothing you type leaves the phone.", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.i(F12, null, q8.c(), 0, null, rVar, 0, 26);
            rVar.c0(1725160219);
            for (a aVar : a.f1423n) {
                nb nbVar = nb.f1948a;
                boolean g5 = nb.g(aVar.a().f1994a);
                if (x5.E() >= aVar.f1434k || g5) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.55f;
                }
                w5.e(w5.T(y2.o.f9663a, f10), 0L, 0.0f, s2.i.c(1483662045, new l4(aVar, g5, i10), rVar), rVar, 3072, 6);
            }
            rVar.q(false);
            nb nbVar2 = nb.f1948a;
            ArrayList l10 = nb.l(lf.T);
            ArrayList arrayList = new ArrayList();
            int size = l10.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj4 = l10.get(i11);
                i11++;
                List list = a.f1423n;
                if (x5.W(((ab) obj4).f1444a.f1994a) == null) {
                    arrayList.add(obj4);
                }
            }
            if (!arrayList.isEmpty()) {
                rVar.c0(1941240631);
                w5.B(e9.F1("Your own AI files", new Object[0], null, null, 28), null, null, null, rVar, 0, 14);
                rVar = rVar;
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    int i13 = i12 + 1;
                    ab abVar = (ab) arrayList.get(i12);
                    e9.M(abVar, rVar, 0);
                    k2.j1 j1Var = l8.f1892a;
                    boolean b10 = s8.j.b(l8.e(), abVar.f1444a.f1994a);
                    if (b10) {
                        F1 = e9.F1("In use", new Object[0], null, null, 28);
                    } else {
                        F1 = e9.F1("Use this one", new Object[0], null, null, 28);
                    }
                    boolean z10 = !b10;
                    boolean g10 = rVar.g(abVar);
                    Object Q = rVar.Q();
                    if (g10 || Q == k2.m.f5607a) {
                        Q = new c1(abVar, 1);
                        rVar.m0(Q);
                    }
                    k2.r rVar2 = rVar;
                    w5.y(F1, null, true, z10, null, (r8.a) Q, rVar2, 384, 18);
                    rVar = rVar2;
                    i12 = i13;
                }
            } else {
                rVar.c0(1941452051);
            }
            rVar.q(false);
            String F13 = e9.F1("The AI makes mistakes. For anything medical, trust the guides and the sources first. If you know your way around, you can add your own AI file (GGUF) in the Library tab.", new Object[0], null, null, 28);
            m4.z zVar2 = q8.f2058a;
            w5.i(F13, null, q8.e(), 0, null, rVar, 0, 26);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("<this>", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!rVar.T(intValue & 1, z3)) {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Card", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Y, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c10 = y2.a.c(rVar, oVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            e9.z(0.0f, rVar, 0, 1);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.g(2), y2.c.f9650b0, rVar, 6);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, b1Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            String F1 = e9.F1("Made by {0}", new Object[]{"0xProbability"}, null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.Q(F1, q8.j(22, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            w5.i(e9.F1("Follow me on X for new versions, and tell me what to add next.", new Object[0], null, null, 28), null, q8.g(), 0, null, rVar, 0, 26);
            rVar.q(true);
            String F12 = e9.F1("Close", new Object[0], null, null, 28);
            long j7 = pn.b().f1927f;
            float f10 = 18;
            y2.r V = w5.V(j1.d.x(oVar, 8, -8), "maker-close");
            Object Q = rVar.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (Q == fVar2) {
                Q = new i3(8);
                rVar.m0(Q);
            }
            w5.n("xmark", F12, j7, 0.0f, 0L, false, f10, V, (r8.a) Q, rVar, 102236166, 56);
            rVar.q(true);
            String F13 = e9.F1("Follow {0}", new Object[]{"@0xProbabillity"}, null, null, 28);
            y2.r V2 = w5.V(oVar, "maker-follow");
            Object Q2 = rVar.Q();
            if (Q2 == fVar2) {
                Q2 = new i3(9);
                rVar.m0(Q2);
            }
            w5.y(F13, null, false, false, V2, (r8.a) Q2, rVar, 196608, 14);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$item", (l1.d) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            w5.i(e9.F1("Search works offline inside the areas you saved. City names work everywhere.", new Object[0], null, null, 28), j1.d.z(y2.o.f9663a, 16), null, 0, null, rVar, 48, 28);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$item", (l1.d) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            w5.i(e9.F1("No match in your saved areas.", new Object[0], null, null, 28), j1.d.z(y2.o.f9663a, 16), null, 0, null, rVar, 48, 28);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Panel", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            w5.Q(e9.F1("Save your area", new Object[0], null, null, 28), q8.j(24, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            w5.i(e9.F1("Streets, paths, hospitals, water and routes that work with no signal. A city is usually under 100 MB.", new Object[0], null, null, 28), null, null, 0, null, rVar, 0, 30);
            String F1 = e9.F1("Choose an area", new Object[0], null, null, 28);
            y2.r V = w5.V(y2.o.f9663a, "choose-area");
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new i3(10);
                rVar.m0(Q);
            }
            w5.d(F1, null, 0L, 0L, false, false, false, null, V, (r8.a) Q, rVar, 805306368, 254);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object v(java.lang.Object r23, java.lang.Object r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.t4.v(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        j1.v vVar = (j1.v) obj;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$BoxWithConstraints", vVar);
        if ((intValue & 6) == 0) {
            if (rVar.g(vVar)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            intValue |= i10;
        }
        if ((intValue & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            u4.c cVar = (u4.c) rVar.k(y3.e1.f9699h);
            WeakHashMap weakHashMap = j1.f2.f4969w;
            int i11 = j1.u.f(rVar).f4974f.e().f3068b;
            final long j7 = pn.b().f1923a;
            final long j9 = pn.b().f1935n;
            float min = Math.min(cVar.z(vVar.b()) - cVar.z(44), cVar.z(380));
            float z10 = cVar.z(40) + i11;
            float z11 = (cVar.z(vVar.b()) - min) / 2;
            final e3.c cVar2 = new e3.c(z11, z10, min + z11, Math.max(cVar.z(130), Math.min(1.12f * min, (cVar.z(vVar.a()) - z10) - cVar.z(400))) + z10);
            boolean g5 = rVar.g(cVar2);
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (g5 || Q == fVar) {
                Q = new n1(cVar2, null, 5);
                rVar.m0(Q);
            }
            k2.s.h(cVar2, rVar, (r8.e) Q);
            j1.d0 d0Var = j1.u1.f5064c;
            boolean g10 = rVar.g(cVar2) | rVar.f(j7) | rVar.f(j9);
            Object Q2 = rVar.Q();
            if (g10 || Q2 == fVar) {
                r8.c cVar3 = new r8.c() { // from class: com.oxprobabillity.hardtack.y5
                    @Override // r8.c
                    public final Object g(Object obj4) {
                        h3.e eVar = (h3.e) obj4;
                        s8.j.f("$this$Canvas", eVar);
                        float z12 = eVar.z(26);
                        long floatToRawIntBits = (Float.floatToRawIntBits(z12) << 32) | (Float.floatToRawIntBits(z12) & 4294967295L);
                        f3.i a10 = f3.l.a();
                        a10.j(1);
                        f3.i.b(a10, g0.d.a(0L, eVar.c()));
                        float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
                        e3.c cVar4 = cVar2;
                        long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
                        f3.i.c(a10, new e3.d(cVar4.f3042a, cVar4.f3043b, cVar4.f3044c, cVar4.f3045d, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits2));
                        h3.e.S(eVar, a10, f3.s.b(0.62f, j7), null, 60);
                        long e = cVar4.e();
                        float f10 = cVar4.f3044c - cVar4.f3042a;
                        float f11 = cVar4.f3045d - cVar4.f3043b;
                        long floatToRawIntBits3 = Float.floatToRawIntBits(f10);
                        long floatToRawIntBits4 = Float.floatToRawIntBits(f11);
                        h3.e.p0(eVar, j9, e, (floatToRawIntBits3 << 32) | (floatToRawIntBits4 & 4294967295L), floatToRawIntBits, new h3.i(eVar.z(3), 0.0f, 0, 0, null, 30), 224);
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(cVar3);
                Q2 = cVar3;
            }
            d1.n.a(d0Var, (r8.c) Q2, rVar, 6);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0324  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object x(java.lang.Object r45, java.lang.Object r46, java.lang.Object r47) {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.t4.x(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    private final Object y(Object obj, Object obj2, Object obj3) {
        boolean z3;
        final y7.u uVar;
        double d10;
        String F1;
        k2.r rVar;
        Long l10;
        long j7;
        String str;
        k2.r rVar2;
        String H;
        long j9;
        int i10;
        int i11;
        String str2;
        long j10;
        String str3;
        k2.r rVar3;
        y2.r rVar4;
        k2.r rVar5 = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean T = rVar5.T(intValue & 1, z3);
        c8.a0 a0Var = c8.a0.f1343a;
        if (T) {
            e9.U0(0, 1, rVar5, false);
            Object Q = rVar5.Q();
            Object obj4 = k2.m.f5607a;
            if (Q == obj4) {
                Q = new a0(2, null, 2);
                rVar5.m0(Q);
            }
            k2.s.h(a0Var, rVar5, (r8.e) Q);
            wc wcVar = wc.f2330a;
            y7.u i12 = wc.i();
            long W = w5.W(30000L, rVar5);
            if (i12 == null) {
                rVar5.c0(1434443385);
                if (wc.d()) {
                    rVar5.c0(1985935889);
                    w5.i(e9.F1("Waiting for a position. GPS needs a view of the sky.", new Object[0], null, null, 28), null, null, 0, null, rVar5, 0, 30);
                } else {
                    rVar5.c0(1985938098);
                    e9.m0(e9.F1("Sunrise and sunset depend on where you are.", new Object[0], null, null, 28), rVar5, 0);
                }
                rVar5.q(false);
                rVar5.q(false);
                return a0Var;
            }
            rVar5.c0(1434619248);
            rVar5.q(false);
            long G = nn.G(W);
            boolean f10 = rVar5.f(G) | rVar5.g(i12);
            Object Q2 = rVar5.Q();
            if (f10 || Q2 == obj4) {
                Q2 = e9.f1(W, i12);
                rVar5.m0(Q2);
            }
            zk zkVar = (zk) Q2;
            boolean f11 = rVar5.f(G) | rVar5.g(i12);
            Object Q3 = rVar5.Q();
            if (f11 || Q3 == obj4) {
                Q3 = e9.f1(86400000 + W, i12);
                rVar5.m0(Q3);
            }
            zk zkVar2 = (zk) Q3;
            double c10 = (new il(W, new y7.u(0.0d, 0.0d)).c() / 360) * 29.530588853d;
            Long l11 = zkVar.f2444b;
            Long l12 = zkVar.f2445c;
            if (l11 != null && l12 != null) {
                rVar5.c0(1434943601);
                if (W < l11.longValue()) {
                    rVar5.c0(1985951014);
                    String H2 = x5.H(W, l11.longValue());
                    str2 = e9.F1("until sunrise", new Object[0], null, null, 28);
                    i10 = 0;
                    i11 = 26;
                    l10 = l12;
                    H = H2;
                    str3 = null;
                    j7 = G;
                    j10 = 0;
                    rVar3 = rVar5;
                    rVar4 = null;
                    d10 = c10;
                } else {
                    l10 = l12;
                    j7 = G;
                    d10 = c10;
                    if (W < l10.longValue()) {
                        rVar5.c0(1985953351);
                        H = x5.H(W, l10.longValue());
                        String F12 = e9.F1("of daylight left", new Object[0], null, null, 28);
                        if (l10.longValue() - W < 5400000) {
                            j9 = pn.b().f1931j;
                        } else {
                            j9 = pn.b().f1930i;
                        }
                        i10 = 0;
                        i11 = 18;
                        str2 = F12;
                        j10 = j9;
                        str3 = null;
                        rVar3 = rVar5;
                        rVar4 = null;
                    } else {
                        rVar5.c0(1985957506);
                        Long l13 = zkVar2.f2444b;
                        if (l13 == null || (str = x5.H(W, l13.longValue())) == null) {
                            str = "--";
                        }
                        w5.c(str, null, e9.F1("until sunrise", new Object[0], null, null, 28), 0L, null, rVar5, 0, 26);
                        rVar2 = rVar5;
                        rVar2.q(false);
                        k2.r rVar6 = rVar2;
                        e9.J(z.c.K(new a9(Math.max(0.0d, (l11.longValue() - j7) / 8.64E7d), pn.b().f1926d), new a9((l10.longValue() - l11.longValue()) / 8.64E7d, pn.b().f1928g)), null, 24, 3, 0.0f, 0L, rVar6, 3456, 50);
                        rVar = rVar6;
                        b1 b1Var = new b1(zkVar, l11, i12, l10, 2);
                        uVar = i12;
                        w5.e(null, 0L, 12, s2.i.c(1465663280, b1Var, rVar), rVar, 3456, 3);
                        w5.i(e9.F1("Stop and set up camp two hours before sunset. One hand width between the sun and the horizon at arm's length is about an hour.", new Object[0], null, null, 28), null, null, 0, null, rVar, 0, 30);
                        rVar.q(false);
                    }
                }
                w5.c(H, str3, str2, j10, rVar4, rVar3, i10, i11);
                rVar2 = rVar3;
                rVar2.q(false);
                k2.r rVar62 = rVar2;
                e9.J(z.c.K(new a9(Math.max(0.0d, (l11.longValue() - j7) / 8.64E7d), pn.b().f1926d), new a9((l10.longValue() - l11.longValue()) / 8.64E7d, pn.b().f1928g)), null, 24, 3, 0.0f, 0L, rVar62, 3456, 50);
                rVar = rVar62;
                b1 b1Var2 = new b1(zkVar, l11, i12, l10, 2);
                uVar = i12;
                w5.e(null, 0L, 12, s2.i.c(1465663280, b1Var2, rVar), rVar, 3456, 3);
                w5.i(e9.F1("Stop and set up camp two hours before sunset. One hand width between the sun and the horizon at arm's length is about an hour.", new Object[0], null, null, 28), null, null, 0, null, rVar, 0, 30);
                rVar.q(false);
            } else {
                uVar = i12;
                d10 = c10;
                rVar5.c0(1985980155);
                if (zkVar.f2447f) {
                    F1 = e9.F1("Sun stays up", new Object[0], null, null, 28);
                } else {
                    F1 = e9.F1("No sunrise today", new Object[0], null, null, 28);
                }
                w5.c(F1, null, null, 0L, null, rVar5, 0, 30);
                rVar = rVar5;
                rVar.q(false);
            }
            final double d11 = d10;
            w5.e(null, 0L, 0.0f, s2.i.c(-783729982, new r8.f() { // from class: com.oxprobabillity.hardtack.e6
                @Override // r8.f
                public final Object c(Object obj5, Object obj6, Object obj7) {
                    boolean z10;
                    boolean z11;
                    String F13;
                    k2.r rVar7 = (k2.r) obj6;
                    int intValue2 = ((Integer) obj7).intValue();
                    s8.j.f("$this$Card", (j1.y) obj5);
                    if ((intValue2 & 17) != 16) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (rVar7.T(intValue2 & 1, z10)) {
                        j1.p1 a10 = j1.n1.a(j1.j.g(18), y2.c.Z, rVar7, 54);
                        int hashCode = Long.hashCode(rVar7.T);
                        k2.o1 m10 = rVar7.m();
                        y2.o oVar = y2.o.f9663a;
                        y2.r c11 = y2.a.c(rVar7, oVar);
                        x3.h.O.getClass();
                        x3.f fVar = x3.g.f9317b;
                        rVar7.f0();
                        if (rVar7.S) {
                            rVar7.l(fVar);
                        } else {
                            rVar7.p0();
                        }
                        x3.e eVar = x3.g.f9320f;
                        k2.s.D(a10, rVar7, eVar);
                        x3.e eVar2 = x3.g.e;
                        k2.s.D(m10, rVar7, eVar2);
                        Integer valueOf = Integer.valueOf(hashCode);
                        x3.e eVar3 = x3.g.f9321g;
                        k2.s.u(rVar7, valueOf, eVar3);
                        x3.d dVar = x3.g.f9322h;
                        k2.s.z(rVar7, dVar);
                        x3.e eVar4 = x3.g.f9319d;
                        k2.s.D(c11, rVar7, eVar4);
                        if (uVar.f10210a < 0.0d) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        y2.r m11 = j1.u1.m(oVar, 52);
                        double d12 = d11;
                        e9.j0(d12, z11, m11, rVar7, 384);
                        j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar7, 0);
                        int hashCode2 = Long.hashCode(rVar7.T);
                        k2.o1 m12 = rVar7.m();
                        y2.r c12 = y2.a.c(rVar7, oVar);
                        rVar7.f0();
                        if (rVar7.S) {
                            rVar7.l(fVar);
                        } else {
                            rVar7.p0();
                        }
                        k2.s.D(a11, rVar7, eVar);
                        k2.s.D(m12, rVar7, eVar2);
                        a1.a.q(hashCode2, rVar7, eVar3, rVar7, dVar);
                        k2.s.D(c12, rVar7, eVar4);
                        w5.Q(e9.p1(d12), q8.j(24, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar7, 0, 252);
                        double d13 = 2;
                        String F14 = e9.F1("{0}% lit.", new Object[]{Integer.valueOf(u8.b.H(((1 - Math.cos(((d12 / 29.530588853d) * d13) * 3.141592653589793d)) / d13) * 100))}, null, null, 28);
                        List list = jb.f1817a;
                        String c13 = jb.c();
                        int H3 = u8.b.H((44.295883d - d12) % 29.530588853d);
                        if (H3 != 0) {
                            if (H3 != 1) {
                                if (H3 != 30) {
                                    F13 = e9.F1("Full moon in {0} days", new Object[]{Integer.valueOf(H3)}, null, null, 28);
                                }
                            } else {
                                F13 = e9.F1("Full moon tomorrow", new Object[0], null, null, 28);
                            }
                            w5.i(F14 + c13 + F13 + jb.i(), null, null, 0, null, rVar7, 0, 30);
                            rVar7.q(true);
                            rVar7.q(true);
                        }
                        F13 = e9.F1("Full moon tonight", new Object[0], null, null, 28);
                        w5.i(F14 + c13 + F13 + jb.i(), null, null, 0, null, rVar7, 0, 30);
                        rVar7.q(true);
                        rVar7.q(true);
                    } else {
                        rVar7.W();
                    }
                    return c8.a0.f1343a;
                }
            }, rVar), rVar, 3072, 7);
            return a0Var;
        }
        rVar5.W();
        return a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object z(Object obj, Object obj2, Object obj3) {
        boolean z3;
        Object obj4;
        c8.j jVar;
        String str;
        Double valueOf;
        double d10;
        double d11;
        Double valueOf2;
        double d12;
        String str2;
        String F1;
        Object d13;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        boolean z10 = false;
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                c8.o oVar = ym.f2412a;
                try {
                    r9.q qVar = h7.f1719c;
                    String X = o8.j.X(new File(ym.b(), "pressure.json"));
                    qVar.getClass();
                    d13 = qVar.a(X, new q9.d(aj.Companion.serializer(), 0));
                } catch (Throwable th) {
                    d13 = za.b.d(th);
                }
                if (d13 instanceof c8.l) {
                    d13 = null;
                }
                Object obj5 = (List) d13;
                if (obj5 == null) {
                    obj5 = d8.v.P;
                }
                Q2 = k2.s.x(obj5);
                rVar.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.x(null);
                rVar.m0(Q3);
            }
            k2.z0 z0Var3 = (k2.z0) Q3;
            int[] iArr = {6};
            Object Q4 = rVar.Q();
            if (Q4 == fVar) {
                Q4 = new b6(z0Var, z0Var3, z0Var2, 0);
                rVar.m0(Q4);
            }
            if (!e9.z1(iArr, (r8.c) Q4, rVar)) {
                rVar.c0(-2140701281);
                w5.j("barometer", e9.F1("No barometer", new Object[0], null, null, 28), e9.F1("This device doesn't have a pressure sensor.", new Object[0], null, null, 28), null, null, rVar, 6, 56);
                rVar.q(false);
            } else {
                rVar.c0(-2140591727);
                rVar.q(false);
                long currentTimeMillis = System.currentTimeMillis();
                List list = (List) z0Var2.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj4 = listIterator.previous();
                        long j7 = currentTimeMillis - ((aj) obj4).f1453a;
                        if (j7 > 8640000 && j7 < 18000000) {
                            break;
                        }
                    } else {
                        obj4 = null;
                        break;
                    }
                }
                aj ajVar = (aj) obj4;
                Double d14 = (Double) z0Var.getValue();
                if (d14 != null && ajVar != null) {
                    double doubleValue = d14.doubleValue() - ajVar.f1454b;
                    if (doubleValue < 0.0d) {
                        str2 = "−";
                    } else {
                        str2 = "+";
                    }
                    String F12 = e9.F1("{0} hPa in 3 hours.", new Object[]{str2.concat(e9.q1(Math.abs(doubleValue), 1))}, null, null, 28);
                    List list2 = jb.f1817a;
                    String i10 = e2.a.i(F12, jb.c());
                    if (doubleValue < -6.0d) {
                        jVar = new c8.j(e2.a.i(i10, e9.F1("Storm likely.", new Object[0], null, null, 28)), new f3.s(pn.b().f1931j));
                    } else if (doubleValue < -3.0d) {
                        jVar = new c8.j(e2.a.i(i10, e9.F1("Weather is getting worse.", new Object[0], null, null, 28)), new f3.s(pn.b().f1931j));
                    } else {
                        if (doubleValue > 1.5d) {
                            F1 = e9.F1("Getting better.", new Object[0], null, null, 28);
                        } else {
                            F1 = e9.F1("Steady.", new Object[0], null, null, 28);
                        }
                        jVar = new c8.j(e2.a.i(i10, F1), new f3.s(pn.b().f1933l));
                    }
                } else {
                    jVar = new c8.j(e9.F1("Collecting history", new Object[0], null, null, 28), new f3.s(pn.b().e));
                }
                String str3 = (String) jVar.P;
                long j9 = ((f3.s) jVar.Q).f3588a;
                if (d14 != null) {
                    str = e9.q1(d14.doubleValue(), 1);
                } else {
                    str = "--";
                }
                w5.c(str, e9.F1("hPa", new Object[0], null, null, 28), str3, j9, null, rVar, 0, 16);
                List D0 = d8.o.D0((List) z0Var2.getValue(), 48);
                Iterator it = D0.iterator();
                if (!it.hasNext()) {
                    valueOf = null;
                } else {
                    double d15 = ((aj) it.next()).f1454b;
                    while (it.hasNext()) {
                        d15 = Math.min(d15, ((aj) it.next()).f1454b);
                    }
                    valueOf = Double.valueOf(d15);
                }
                if (valueOf != null) {
                    d10 = valueOf.doubleValue();
                } else {
                    d10 = 0.0d;
                }
                double d16 = 0.5d;
                double d17 = d10 - 0.5d;
                Iterator it2 = D0.iterator();
                if (!it2.hasNext()) {
                    d11 = 0.5d;
                    valueOf2 = null;
                } else {
                    double d18 = ((aj) it2.next()).f1454b;
                    while (it2.hasNext()) {
                        d18 = Math.max(d18, ((aj) it2.next()).f1454b);
                        d16 = d16;
                    }
                    d11 = d16;
                    valueOf2 = Double.valueOf(d18);
                }
                if (valueOf2 != null) {
                    d12 = valueOf2.doubleValue();
                } else {
                    d12 = 1.0d;
                }
                double d19 = d12 + d11;
                y2.r f10 = j1.u1.f(j1.u1.f5062a, 90);
                Object Q5 = rVar.Q();
                if (Q5 == fVar) {
                    Q5 = new s4(4);
                    rVar.m0(Q5);
                }
                y2.r a10 = f4.p.a(f10, (r8.c) Q5);
                j1.p1 a11 = j1.n1.a(j1.j.g(3), y2.c.f9649a0, rVar, 54);
                int hashCode = Long.hashCode(rVar.T);
                k2.o1 m10 = rVar.m();
                y2.r c10 = y2.a.c(rVar, a10);
                x3.h.O.getClass();
                x3.f fVar2 = x3.g.f9317b;
                rVar.f0();
                if (rVar.S) {
                    rVar.l(fVar2);
                } else {
                    rVar.p0();
                }
                k2.s.D(a11, rVar, x3.g.f9320f);
                k2.s.D(m10, rVar, x3.g.e);
                k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                k2.s.z(rVar, x3.g.f9322h);
                k2.s.D(c10, rVar, x3.g.f9319d);
                rVar.c0(1277409729);
                Iterator it3 = D0.iterator();
                while (it3.hasNext()) {
                    aj ajVar2 = (aj) it3.next();
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    double d20 = d17;
                    j1.q.a(d1.n.f(j1.u1.f(j1.u1.q(new j1.b1(1.0f, z10), 14), (float) ((((ajVar2.f1454b - d20) * 80) / Math.max(0.1d, d19 - d20)) + 10)), pn.b().f1928g, r1.e.f7867a), rVar, 0);
                    it3 = it3;
                    z10 = false;
                    d17 = d20;
                }
                int i11 = z10;
                rVar.q(i11);
                rVar.q(true);
                w5.e(null, 0L, 0.0f, s2.i.c(-1109557087, new c6((Object) d14, (Object) z0Var3, (Object) z0Var, i11), rVar), rVar, 3072, 7);
                w5.i(e9.F1("A drop of more than 3 hPa in three hours, while you stay at the same height, means wind and rain are coming. A drop of 6 or more means a storm. Open this screen every hour or so to build the history.", new Object[i11], null, null, 28), null, null, 0, null, rVar, 0, 30);
            }
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x042d, code lost:
    
        if (r4 == r3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x04ee, code lost:
    
        if (r4 > com.oxprobabillity.hardtack.ui.k(r10)) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x058f  */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v57 */
    @Override // r8.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.Object r54, java.lang.Object r55, java.lang.Object r56) {
        /*
            Method dump skipped, instructions count: 3952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.t4.c(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
