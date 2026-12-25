package com.oxprobabillity.hardtack;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ho implements r8.f {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ List Q;
    public final /* synthetic */ b1.d R;
    public final /* synthetic */ d9.x S;
    public final /* synthetic */ k2.z0 T;

    public /* synthetic */ ho(d9.x xVar, b1.d dVar, k2.z0 z0Var, List list) {
        this.S = xVar;
        this.R = dVar;
        this.T = z0Var;
        this.Q = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        y2.r a10;
        k2.z0 z0Var;
        u4.m mVar;
        boolean z3;
        k2.r rVar;
        boolean z10;
        k2.r rVar2;
        int i10;
        int i11;
        long j7;
        long j9;
        int i12 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        int i13 = 2;
        int i14 = 0;
        Object obj4 = k2.m.f5607a;
        k2.z0 z0Var2 = this.T;
        d9.x xVar = this.S;
        switch (i12) {
            case 0:
                boolean z11 = false;
                j1.y yVar = (j1.y) obj;
                k2.r rVar3 = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$SceneCard", yVar);
                if ((intValue & 6) == 0) {
                    if (rVar3.g(yVar)) {
                        i13 = 4;
                    }
                    intValue |= i13;
                }
                if ((intValue & 19) != 18) {
                    z11 = true;
                }
                if (rVar3.T(intValue & 1, z11)) {
                    a10 = yVar.a(true);
                    y2.r e = a10.e(j1.u1.f5062a);
                    boolean i15 = rVar3.i(xVar);
                    b1.d dVar = this.R;
                    boolean i16 = i15 | rVar3.i(dVar);
                    Object Q = rVar3.Q();
                    if (!i16 && Q != obj4) {
                        z0Var = z0Var2;
                    } else {
                        z0Var = z0Var2;
                        Q = new a7(xVar, z0Var, dVar);
                        rVar3.m0(Q);
                    }
                    y2.r b10 = r3.h0.b(e, a0Var, (PointerInputEventHandler) Q);
                    List list = this.Q;
                    j1.d.a(b10, null, s2.i.c(-1256287996, new ho(list, dVar, xVar, z0Var), rVar3), rVar3, 3072, 6);
                    k2.v2 v2Var = y3.e1.f9705n;
                    List list2 = jb.f1817a;
                    if (jb.f().f1660d) {
                        mVar = u4.m.Q;
                    } else {
                        mVar = u4.m.P;
                    }
                    k2.s.a(v2Var.a(mVar), s2.i.c(1673554906, new a8.t(21, list, z0Var), rVar3), rVar3, 56);
                } else {
                    rVar3.W();
                }
                return a0Var;
            default:
                j1.v vVar = (j1.v) obj;
                k2.r rVar4 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                y2.j jVar = y2.c.T;
                s8.j.f("$this$BoxWithConstraints", vVar);
                if ((intValue2 & 6) == 0) {
                    if (rVar4.g(vVar)) {
                        i13 = 4;
                    }
                    intValue2 |= i13;
                }
                if ((intValue2 & 19) != 18) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar4.T(intValue2 & 1, z3)) {
                    float b11 = vVar.b();
                    float a11 = vVar.a();
                    Object b12 = pn.b();
                    j1.d0 d0Var = j1.u1.f5064c;
                    boolean g5 = rVar4.g(b12);
                    Object obj5 = this.Q;
                    boolean i17 = g5 | rVar4.i(obj5);
                    b1.d dVar2 = this.R;
                    boolean i18 = i17 | rVar4.i(dVar2);
                    Object Q2 = rVar4.Q();
                    if (i18 || Q2 == obj4) {
                        Object q2Var = new q2(b12, obj5, dVar2, 6, false);
                        rVar4.m0(q2Var);
                        Q2 = q2Var;
                    }
                    d1.n.a(d0Var, (r8.c) Q2, rVar4, 6);
                    rVar4.c0(-406923981);
                    Iterator it = vo.f2319a.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        f3.k0 k0Var = f3.y.f3602b;
                        if (hasNext) {
                            c8.j jVar2 = (c8.j) it.next();
                            int intValue3 = ((Number) jVar2.P).intValue();
                            String str = (String) jVar2.Q;
                            Integer num = (Integer) z0Var2.getValue();
                            if (num != null && num.intValue() == intValue3) {
                                i10 = 1;
                            } else {
                                i10 = i14;
                            }
                            y2.r A = nn.A(b11, a11, 44, intValue3);
                            f4.j jVar3 = new f4.j(i14);
                            boolean i19 = rVar4.i(xVar) | rVar4.i(dVar2) | rVar4.e(intValue3);
                            Object Q3 = rVar4.Q();
                            if (i19 || Q3 == obj4) {
                                Q3 = new no(intValue3, xVar, z0Var2, dVar2);
                                rVar4.m0(Q3);
                            }
                            y2.j jVar4 = jVar;
                            k2.r rVar5 = rVar4;
                            b1.d dVar3 = dVar2;
                            y2.r V = w5.V(w5.X(A, false, null, jVar3, null, (r8.a) Q3, rVar5, 11), "tour-place-" + str);
                            boolean e10 = rVar5.e(intValue3);
                            Object Q4 = rVar5.Q();
                            if (!e10 && Q4 != obj4) {
                                i11 = 4;
                            } else {
                                i11 = 4;
                                Q4 = new c(intValue3, 4);
                                rVar5.m0(Q4);
                            }
                            y2.r z12 = j1.d.z(f4.p.b(V, false, (r8.c) Q4), i11);
                            r1.d dVar4 = r1.e.f7867a;
                            y2.r a12 = c3.h.a(z12, dVar4);
                            mh b13 = pn.b();
                            if (i10 != 0) {
                                j7 = b13.f1928g;
                            } else {
                                j7 = b13.f1925c;
                            }
                            k2.z0 z0Var3 = z0Var2;
                            d9.x xVar2 = xVar;
                            y2.r h6 = d1.n.h(d1.n.f(a12, j7, k0Var), 1, pn.b().f1926d, dVar4);
                            v3.n0 d10 = j1.q.d(jVar4, false);
                            int hashCode = Long.hashCode(rVar5.T);
                            k2.o1 m10 = rVar5.m();
                            y2.r c10 = y2.a.c(rVar5, h6);
                            x3.h.O.getClass();
                            r8.a aVar = x3.g.f9317b;
                            rVar5.f0();
                            if (rVar5.S) {
                                rVar5.l(aVar);
                            } else {
                                rVar5.p0();
                            }
                            k2.s.D(d10, rVar5, x3.g.f9320f);
                            k2.s.D(m10, rVar5, x3.g.e);
                            k2.s.u(rVar5, Integer.valueOf(hashCode), x3.g.f9321g);
                            k2.s.z(rVar5, x3.g.f9322h);
                            k2.s.D(c10, rVar5, x3.g.f9319d);
                            mh b14 = pn.b();
                            if (i10 != 0) {
                                j9 = b14.f1929h;
                            } else {
                                j9 = b14.e;
                            }
                            w5.J(str, j9, 19, null, null, rVar5, 384, 24);
                            rVar5.q(true);
                            jVar = jVar4;
                            rVar4 = rVar5;
                            z0Var2 = z0Var3;
                            dVar2 = dVar3;
                            xVar = xVar2;
                            i14 = 0;
                        } else {
                            boolean z13 = i14;
                            y2.j jVar5 = jVar;
                            k2.r rVar6 = rVar4;
                            rVar6.q(z13);
                            Integer num2 = (Integer) z0Var2.getValue();
                            if (num2 == null) {
                                rVar6.c0(270700910);
                                z10 = z13;
                                rVar2 = rVar6;
                            } else {
                                rVar6.c0(270700911);
                                int intValue4 = num2.intValue();
                                List list3 = vo.f2319a;
                                if (list3 == null || !list3.isEmpty()) {
                                    Iterator it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        if (((Number) ((c8.j) it2.next()).P).intValue() == intValue4) {
                                            rVar6.c0(63191080);
                                            rVar = rVar6;
                                            z10 = false;
                                            rVar.q(false);
                                            rVar2 = rVar;
                                        }
                                    }
                                }
                                rVar6.c0(140581972);
                                y2.r f10 = d1.n.f(c3.h.a(nn.A(b11, a11, 30, intValue4), r1.e.f7867a), pn.b().f1928g, k0Var);
                                v3.n0 d11 = j1.q.d(jVar5, false);
                                int hashCode2 = Long.hashCode(rVar6.T);
                                k2.o1 m11 = rVar6.m();
                                y2.r c11 = y2.a.c(rVar6, f10);
                                x3.h.O.getClass();
                                r8.a aVar2 = x3.g.f9317b;
                                rVar6.f0();
                                if (rVar6.S) {
                                    rVar6.l(aVar2);
                                } else {
                                    rVar6.p0();
                                }
                                k2.s.D(d11, rVar6, x3.g.f9320f);
                                k2.s.D(m11, rVar6, x3.g.e);
                                k2.s.u(rVar6, Integer.valueOf(hashCode2), x3.g.f9321g);
                                k2.s.z(rVar6, x3.g.f9322h);
                                k2.s.D(c11, rVar6, x3.g.f9319d);
                                w5.J("mappin", pn.b().f1929h, 20, null, null, rVar6, 390, 24);
                                k2.r rVar7 = rVar6;
                                rVar7.q(true);
                                rVar = rVar7;
                                z10 = false;
                                rVar.q(false);
                                rVar2 = rVar;
                            }
                            rVar2.q(z10);
                            y2.r A2 = nn.A(b11, a11, 40, 43);
                            r1.d dVar5 = r1.e.f7867a;
                            y2.r f11 = d1.n.f(c3.h.a(A2, dVar5), f3.s.b(0.25f, pn.b().f1936o), k0Var);
                            Object Q5 = rVar2.Q();
                            if (Q5 == obj4) {
                                Q5 = new cm(12);
                                rVar2.m0(Q5);
                            }
                            y2.r b15 = f4.p.b(f11, false, (r8.c) Q5);
                            v3.n0 d12 = j1.q.d(jVar5, false);
                            int hashCode3 = Long.hashCode(rVar2.T);
                            k2.o1 m12 = rVar2.m();
                            y2.r c12 = y2.a.c(rVar2, b15);
                            x3.h.O.getClass();
                            r8.a aVar3 = x3.g.f9317b;
                            rVar2.f0();
                            if (rVar2.S) {
                                rVar2.l(aVar3);
                            } else {
                                rVar2.p0();
                            }
                            k2.s.D(d12, rVar2, x3.g.f9320f);
                            k2.s.D(m12, rVar2, x3.g.e);
                            k2.s.u(rVar2, Integer.valueOf(hashCode3), x3.g.f9321g);
                            k2.s.z(rVar2, x3.g.f9322h);
                            k2.s.D(c12, rVar2, x3.g.f9319d);
                            j1.q.a(d1.n.h(d1.n.f(c3.h.a(j1.u1.m(y2.o.f9663a, 16), dVar5), pn.b().f1936o, k0Var), 3, f3.s.f3583c, dVar5), rVar2, 0);
                            rVar2.q(true);
                        }
                    }
                } else {
                    rVar4.W();
                }
                return a0Var;
        }
    }

    public /* synthetic */ ho(List list, b1.d dVar, d9.x xVar, k2.z0 z0Var) {
        this.Q = list;
        this.R = dVar;
        this.S = xVar;
        this.T = z0Var;
    }
}
