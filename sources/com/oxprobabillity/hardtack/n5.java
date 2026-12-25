package com.oxprobabillity.hardtack;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n5 implements r8.f {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ n5(String str, String str2, i4.p0 p0Var, boolean z3) {
        this.R = str;
        this.S = str2;
        this.T = p0Var;
        this.Q = z3;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar;
        int i10;
        boolean z10;
        String F1;
        List K;
        String F12;
        boolean z11;
        String str;
        long j7;
        int i11 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        y2.o oVar = y2.o.f9663a;
        int i12 = 3;
        Object obj4 = this.T;
        Object obj5 = this.S;
        Object obj6 = this.R;
        boolean z12 = this.Q;
        switch (i11) {
            case 0:
                int i13 = 2;
                String str2 = (String) obj6;
                String str3 = (String) obj5;
                i4.p0 p0Var = (i4.p0) obj4;
                r8.e eVar = (r8.e) obj;
                k2.r rVar2 = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("inner", eVar);
                if ((intValue & 6) == 0) {
                    if (rVar2.i(eVar)) {
                        i13 = 4;
                    }
                    intValue |= i13;
                }
                if ((intValue & 19) != 18) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue & 1, z3)) {
                    v3.n0 d10 = j1.q.d(y2.c.P, false);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.r c10 = y2.a.c(rVar2, oVar);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d10, rVar2, x3.g.f9320f);
                    k2.s.D(m10, rVar2, x3.g.e);
                    k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar2, x3.g.f9322h);
                    k2.s.D(c10, rVar2, x3.g.f9319d);
                    if (str2.length() == 0) {
                        rVar2.c0(-283000462);
                        long j9 = pn.b().f1927f;
                        if (z12) {
                            i10 = 1;
                        } else {
                            i10 = 3;
                        }
                        w5.Q(str3, p0Var, j9, null, i10, null, false, 0.0f, rVar2, 0, 232);
                        rVar = rVar2;
                    } else {
                        rVar = rVar2;
                        rVar.c0(-183027834);
                    }
                    rVar.q(false);
                    eVar.e(rVar, Integer.valueOf(intValue & 14));
                    rVar.q(true);
                } else {
                    rVar2.W();
                }
                return a0Var;
            default:
                k2.z0 z0Var = (k2.z0) obj6;
                ok okVar = (ok) obj5;
                r8.a aVar = (r8.a) obj4;
                k2.r rVar3 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$Sheet", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar3.T(intValue2 & 1, z10)) {
                    y2.r D = j1.d.D(j1.d.B(d1.n.r(j1.u1.f5062a, d1.n.q(rVar3), true), jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 28, 7);
                    j1.x a10 = j1.w.a(j1.j.g(14), y2.c.f9650b0, rVar3, 6);
                    int hashCode2 = Long.hashCode(rVar3.T);
                    k2.o1 m11 = rVar3.m();
                    y2.r c11 = y2.a.c(rVar3, D);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar3.f0();
                    if (rVar3.S) {
                        rVar3.l(fVar2);
                    } else {
                        rVar3.p0();
                    }
                    k2.s.D(a10, rVar3, x3.g.f9320f);
                    k2.s.D(m11, rVar3, x3.g.e);
                    k2.s.u(rVar3, Integer.valueOf(hashCode2), x3.g.f9321g);
                    k2.s.z(rVar3, x3.g.f9322h);
                    k2.s.D(c11, rVar3, x3.g.f9319d);
                    if (z12) {
                        F1 = e9.F1("Report this message", new Object[0], null, null, 28);
                    } else {
                        F1 = e9.F1("Report this answer", new Object[0], null, null, 28);
                    }
                    m4.z zVar = q8.f2058a;
                    String str4 = F1;
                    float f10 = 0.0f;
                    w5.Q(str4, q8.j(30, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar3, 0, 252);
                    k2.r rVar4 = rVar3;
                    rVar4.c0(-1620566495);
                    if (z12) {
                        K = z.c.K("Threat or harassment", "Hate", "Sexual content", "Scam or spam", "Something else");
                    } else {
                        K = z.c.K("Dangerous advice", "Wrong facts", "Offensive or hateful", "Sexual content", "Something else");
                    }
                    Iterator it = K.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        Object obj7 = k2.m.f5607a;
                        if (hasNext) {
                            String str5 = (String) it.next();
                            j1.d0 d0Var = j1.u1.f5062a;
                            boolean g5 = rVar4.g(z0Var) | rVar4.g(str5);
                            Object Q = rVar4.Q();
                            if (g5 || Q == obj7) {
                                Q = new w2(str5, z0Var, i12);
                                rVar4.m0(Q);
                            }
                            k2.r rVar5 = rVar4;
                            y2.r h6 = j1.u1.h(w5.V(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar5, 15), "reason"), 46, f10, 2);
                            j1.p1 a11 = j1.n1.a(j1.j.f5016g, y2.c.Z, rVar5, 54);
                            int hashCode3 = Long.hashCode(rVar5.T);
                            k2.o1 m12 = rVar5.m();
                            y2.r c12 = y2.a.c(rVar5, h6);
                            x3.h.O.getClass();
                            x3.f fVar3 = x3.g.f9317b;
                            rVar5.f0();
                            if (rVar5.S) {
                                rVar5.l(fVar3);
                            } else {
                                rVar5.p0();
                            }
                            k2.s.D(a11, rVar5, x3.g.f9320f);
                            k2.s.D(m12, rVar5, x3.g.e);
                            k2.s.u(rVar5, Integer.valueOf(hashCode3), x3.g.f9321g);
                            k2.s.z(rVar5, x3.g.f9322h);
                            k2.s.D(c12, rVar5, x3.g.f9319d);
                            String F13 = e9.F1(str5, new Object[0], null, null, 28);
                            if (1.0f <= 0.0d) {
                                k1.a.a("invalid weight; must be greater than zero");
                            }
                            w5.Q(F13, null, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar5, 0, 246);
                            if (s8.j.b((String) z0Var.getValue(), str5)) {
                                str = "checkmark.circle.fill";
                            } else {
                                str = "circle";
                            }
                            String str6 = str;
                            if (s8.j.b((String) z0Var.getValue(), str5)) {
                                j7 = pn.b().f1930i;
                            } else {
                                j7 = pn.b().f1927f;
                            }
                            w5.J(str6, j7, 24, null, null, rVar5, 384, 24);
                            rVar5.q(true);
                            rVar4 = rVar5;
                            i12 = 3;
                            f10 = 0.0f;
                        } else {
                            k2.r rVar6 = rVar4;
                            rVar6.q(false);
                            if (z12) {
                                F12 = e9.F1("Sends this message and your reason to the developer of Hardtack. Not your name, not your other chats.", new Object[0], null, null, 28);
                            } else {
                                F12 = e9.F1("Sends this question, the answer and your reason to the developer of Hardtack. Nothing else about you.", new Object[0], null, null, 28);
                            }
                            m4.z zVar2 = q8.f2058a;
                            w5.i(F12, null, q8.e(), 0, null, rVar6, 0, 26);
                            String F14 = e9.F1("Send report", new Object[0], null, null, 28);
                            if (((String) z0Var.getValue()) != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            y2.r V = w5.V(oVar, "report-send");
                            boolean g10 = rVar6.g(okVar) | rVar6.g(z0Var);
                            Object Q2 = rVar6.Q();
                            if (g10 || Q2 == obj7) {
                                Q2 = new a8.e1(okVar, aVar, z0Var, 8);
                                rVar6.m0(Q2);
                            }
                            w5.d(F14, null, 0L, 0L, false, z11, false, null, V, (r8.a) Q2, rVar6, 0, 222);
                            rVar6.q(true);
                        }
                    }
                } else {
                    rVar3.W();
                }
                return a0Var;
        }
    }

    public /* synthetic */ n5(boolean z3, k2.z0 z0Var, ok okVar, r8.a aVar) {
        this.Q = z3;
        this.R = z0Var;
        this.S = okVar;
        this.T = aVar;
    }
}
