package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n3 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;

    public /* synthetic */ n3(int i10, k2.z0 z0Var, boolean z3) {
        this.P = i10;
        this.Q = z0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean z10;
        boolean z11;
        String F1;
        int i10;
        boolean z12;
        boolean z13;
        String F12;
        long j7;
        boolean z14;
        int i11;
        boolean z15;
        k2.r rVar;
        String valueOf;
        String str;
        double d10;
        long j9;
        int i12;
        String valueOf2;
        long j10;
        String F13;
        boolean z16;
        boolean z17;
        int i13 = this.P;
        int i14 = 5;
        y2.o oVar = y2.o.f9663a;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj4 = k2.m.f5607a;
        k2.z0 z0Var = this.Q;
        boolean z18 = false;
        switch (i13) {
            case 0:
                h2 h2Var = h2.f1698a;
                k2.r rVar2 = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$ToolPage", (j1.y) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue & 1, z3)) {
                    uk.f2252a.getClass();
                    if (uk.c()) {
                        rVar2.c0(1696778218);
                        z10 = false;
                        x5.p(0, rVar2);
                    } else {
                        rVar2.c0(1696778683);
                        String str2 = (String) z0Var.getValue();
                        Object Q = rVar2.Q();
                        if (Q == obj4) {
                            Q = new x(z0Var, 6);
                            rVar2.m0(Q);
                        }
                        x5.n(str2, (r8.c) Q, rVar2, 48);
                        z10 = false;
                    }
                    rVar2.q(z10);
                } else {
                    rVar2.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar3 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$group", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar3.T(intValue2 & 1, z11)) {
                    boolean z19 = false;
                    String F14 = e9.F1("Language of books", new Object[0], null, null, 28);
                    p1 p1Var = p1.f2026a;
                    uk.f2252a.getClass();
                    String f10 = p1.f(uk.g());
                    Object Q2 = rVar3.Q();
                    if (Q2 == obj4) {
                        Q2 = new u(29, z0Var, z19);
                        rVar3.m0(Q2);
                    }
                    w5.x(F14, f10, (r8.a) Q2, rVar3, 384);
                    w5.r(0.0f, rVar3, 0, 1);
                    String F15 = e9.F1("Emergency numbers", new Object[0], null, null, 28);
                    c8.o oVar2 = g8.f1656a;
                    String b10 = g8.b(uk.d());
                    Object Q3 = rVar3.Q();
                    if (Q3 == obj4) {
                        Q3 = new t6(z0Var, 0);
                        rVar3.m0(Q3);
                    }
                    w5.x(F15, b10, (r8.a) Q3, rVar3, 384);
                    w5.r(0.0f, rVar3, 0, 1);
                    String F16 = e9.F1("Units", new Object[0], null, null, 28);
                    if (s8.j.b(uk.k(), "metric")) {
                        F1 = e9.F1("Metric", new Object[0], null, null, 28);
                    } else {
                        F1 = e9.F1("US", new Object[0], "units", null, 24);
                    }
                    Object Q4 = rVar3.Q();
                    if (Q4 == obj4) {
                        i10 = 1;
                        Q4 = new t6(z0Var, 1);
                        rVar3.m0(Q4);
                    } else {
                        i10 = 1;
                    }
                    w5.x(F16, F1, (r8.a) Q4, rVar3, 384);
                    w5.r(0.0f, rVar3, 0, i10);
                    String F17 = e9.F1("Spoken directions", new Object[0], null, null, 28);
                    boolean l10 = uk.l();
                    Object Q5 = rVar3.Q();
                    if (Q5 == obj4) {
                        Q5 = new s4(10);
                        rVar3.m0(Q5);
                    }
                    w5.N(F17, l10, null, (r8.c) Q5, rVar3, 3072);
                } else {
                    rVar3.W();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar4 = (k2.r) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                s8.j.f("$this$Bar", (j1.q1) obj);
                if ((intValue3 & 17) != 16) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar4.T(intValue3 & 1, z12)) {
                    if (qn.a() == q.T) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        F12 = e9.F1("Turn off red light", new Object[0], null, null, 28);
                    } else {
                        F12 = e9.F1("Red light, keeps your eyes used to the dark", new Object[0], null, null, 28);
                    }
                    String str3 = F12;
                    mh b11 = pn.b();
                    if (z13) {
                        j7 = b11.f1930i;
                    } else {
                        j7 = b11.e;
                    }
                    long j11 = j7;
                    long b12 = f3.s.b(0.7f, pn.b().f1924b);
                    y2.r V = w5.V(oVar, "sky-red");
                    boolean h6 = rVar4.h(z13);
                    Object Q6 = rVar4.Q();
                    if (h6 || Q6 == obj4) {
                        Q6 = new v6(2, z0Var, z13);
                        rVar4.m0(Q6);
                    }
                    w5.n("eye.fill", str3, j11, 0.0f, b12, false, 0.0f, V, (r8.a) Q6, rVar4, 6, 104);
                } else {
                    rVar4.W();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                Object obj5 = wc.f2330a;
                k2.r rVar5 = (k2.r) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                s8.j.f("$this$ToolPage", (j1.y) obj);
                if ((intValue4 & 17) != 16) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (rVar5.T(intValue4 & 1, z14)) {
                    String F18 = e9.F1("Which stars are up depends on where you are.", new Object[0], null, null, 28);
                    m4.z zVar = q8.f2058a;
                    w5.i(F18, null, q8.c(), 0, null, rVar5, 0, 26);
                    if (wc.d()) {
                        rVar5.c0(686849875);
                        i11 = 0;
                        w5.i(e9.F1("Waiting for a position. GPS needs a view of the sky.", new Object[0], null, null, 28), null, q8.c(), 0, null, rVar5, 0, 26);
                    } else {
                        rVar5.c0(686852555);
                        String F19 = e9.F1("Allow location", new Object[0], null, null, 28);
                        boolean i15 = rVar5.i(obj5);
                        Object Q7 = rVar5.Q();
                        if (i15 || Q7 == obj4) {
                            Q7 = new rj(14);
                            rVar5.m0(Q7);
                        }
                        w5.d(F19, null, 0L, 0L, false, false, false, null, null, (r8.a) Q7, rVar5, 0, 510);
                        i11 = 0;
                    }
                    rVar5.q(i11);
                    if (wc.e()) {
                        rVar5.c0(686854687);
                        w5.i(e9.F1("Location is off for Hardtack. Turn it on in the Settings app, or use a pin you saved on the map.", new Object[i11], null, null, 28), null, q8.e(), 0, null, rVar5, 0, 26);
                    } else {
                        rVar5.c0(-182222978);
                    }
                    rVar5.q(i11);
                    fe feVar = fe.f1630a;
                    for (ni niVar : fe.m()) {
                        String str4 = niVar.f1956b;
                        boolean i16 = rVar5.i(niVar);
                        Object Q8 = rVar5.Q();
                        if (i16 || Q8 == obj4) {
                            Q8 = new zl(1, niVar, z0Var);
                            rVar5.m0(Q8);
                        }
                        w5.y(str4, "mappin", false, false, null, (r8.a) Q8, rVar5, 48, 28);
                    }
                } else {
                    rVar5.W();
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                k2.r rVar6 = (k2.r) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                y2.h hVar = y2.c.f9650b0;
                s8.j.f("$this$ToolPage", (j1.y) obj);
                if ((intValue5 & 17) != 16) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (rVar6.T(intValue5 & 1, z15)) {
                    k2.j1 j1Var = nh.f1954a;
                    double d11 = nh.d(gn.R) / (nh.b() * 4.0d);
                    double d12 = nh.d(gn.S) / (nh.b() * 2100.0d);
                    j1.p1 a10 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar6, 0);
                    int hashCode = Long.hashCode(rVar6.T);
                    k2.o1 m10 = rVar6.m();
                    y2.r c10 = y2.a.c(rVar6, oVar);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar6.f0();
                    if (rVar6.S) {
                        rVar6.l(fVar);
                    } else {
                        rVar6.p0();
                    }
                    x3.e eVar = x3.g.f9320f;
                    k2.s.D(a10, rVar6, eVar);
                    x3.e eVar2 = x3.g.e;
                    k2.s.D(m10, rVar6, eVar2);
                    Integer valueOf3 = Integer.valueOf(hashCode);
                    x3.e eVar3 = x3.g.f9321g;
                    k2.s.u(rVar6, valueOf3, eVar3);
                    x3.d dVar = x3.g.f9322h;
                    k2.s.z(rVar6, dVar);
                    x3.e eVar4 = x3.g.f9319d;
                    k2.s.D(c10, rVar6, eVar4);
                    if (d11 < 10.0d) {
                        NumberFormat numberInstance = NumberFormat.getNumberInstance(jb.f().f1658b);
                        rVar = rVar6;
                        numberInstance.setGroupingUsed(false);
                        numberInstance.setMaximumFractionDigits(1);
                        valueOf = numberInstance.format(d11);
                        s8.j.e("format(...)", valueOf);
                    } else {
                        rVar = rVar6;
                        valueOf = String.valueOf((int) d11);
                    }
                    String str5 = valueOf;
                    String F110 = e9.F1("days of water", new Object[0], null, Double.valueOf(dn.c(d11)), 20);
                    if (jb.f().f1657a.equals("en") && dn.c(d11) == 1.0d) {
                        str = "day of water";
                    } else {
                        str = F110;
                    }
                    if (d11 < 3.0d) {
                        d10 = 1.0d;
                        j9 = pn.b().f1931j;
                    } else {
                        d10 = 1.0d;
                        j9 = pn.b().f1936o;
                    }
                    w5.c(str5, null, str, j9, j1.q1.a(), rVar, 0, 2);
                    if (d12 < 10.0d) {
                        NumberFormat numberInstance2 = NumberFormat.getNumberInstance(jb.f().f1658b);
                        i12 = 0;
                        numberInstance2.setGroupingUsed(false);
                        numberInstance2.setMaximumFractionDigits(1);
                        valueOf2 = numberInstance2.format(d12);
                        s8.j.e("format(...)", valueOf2);
                    } else {
                        i12 = 0;
                        valueOf2 = String.valueOf((int) d12);
                    }
                    String str6 = valueOf2;
                    String F111 = e9.F1("days of food", new Object[i12], null, Double.valueOf(dn.c(d12)), 20);
                    if (jb.f().f1657a.equals("en") && dn.c(d12) == d10) {
                        F111 = "day of food";
                    }
                    String str7 = F111;
                    if (d12 < 3.0d) {
                        j10 = pn.b().f1931j;
                    } else {
                        j10 = pn.b().f1930i;
                    }
                    w5.c(str6, null, str7, j10, j1.q1.a(), rVar, 0, 2);
                    k2.r rVar7 = rVar;
                    rVar7.q(true);
                    j1.x a11 = j1.w.a(j1.j.g(10), hVar, rVar7, 6);
                    int hashCode2 = Long.hashCode(rVar7.T);
                    k2.o1 m11 = rVar7.m();
                    y2.r c11 = y2.a.c(rVar7, oVar);
                    rVar7.f0();
                    if (rVar7.S) {
                        rVar7.l(fVar);
                    } else {
                        rVar7.p0();
                    }
                    k2.s.D(a11, rVar7, eVar);
                    k2.s.D(m11, rVar7, eVar2);
                    a1.a.q(hashCode2, rVar7, eVar3, rVar7, dVar);
                    k2.s.D(c11, rVar7, eVar4);
                    double d13 = 14;
                    double d14 = d10;
                    e9.I(Math.min(d14, d11 / d13), pn.b().f1936o, null, 14, rVar7, 3072, 4);
                    e9.I(Math.min(d14, d12 / d13), pn.b().f1928g, null, 14, rVar7, 3072, 4);
                    rVar7.q(true);
                    String F112 = e9.F1("Each hole is a day, fourteen in all. Counted as 4 liters (1 gallon) and 2,100 kcal per person.", new Object[0], null, null, 28);
                    m4.z zVar2 = q8.f2058a;
                    w5.i(F112, null, q8.e(), 0, null, rVar7, 0, 26);
                    if (nh.b() == 1) {
                        F13 = e9.F1("1 person", new Object[0], null, null, 28);
                    } else {
                        F13 = e9.F1("{0} people", new Object[]{Integer.valueOf(nh.b())}, null, null, 28);
                    }
                    String str8 = F13;
                    Object Q9 = rVar7.Q();
                    if (Q9 == obj4) {
                        Q9 = new cn(1);
                        rVar7.m0(Q9);
                    }
                    r8.a aVar = (r8.a) Q9;
                    Object Q10 = rVar7.Q();
                    if (Q10 == obj4) {
                        Q10 = new cn(2);
                        rVar7.m0(Q10);
                    }
                    w5.I(str8, null, aVar, (r8.a) Q10, rVar7, 3456);
                    rVar7.c0(1729806276);
                    k8.b bVar = gn.U;
                    bVar.getClass();
                    c8.r rVar8 = new c8.r(4, bVar);
                    while (rVar8.hasNext()) {
                        gn gnVar = (gn) rVar8.next();
                        List a12 = nh.a();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj6 : a12) {
                            if (((hn) obj6).f1767c == gnVar) {
                                arrayList.add(obj6);
                            }
                        }
                        List<hn> A0 = d8.o.A0(arrayList, new w0(15));
                        if (!A0.isEmpty()) {
                            rVar7.c0(1729811350);
                            j1.x a13 = j1.w.a(j1.j.f5013c, hVar, rVar7, 0);
                            int hashCode3 = Long.hashCode(rVar7.T);
                            k2.o1 m12 = rVar7.m();
                            y2.r c12 = y2.a.c(rVar7, oVar);
                            x3.h.O.getClass();
                            x3.f fVar2 = x3.g.f9317b;
                            rVar7.f0();
                            if (rVar7.S) {
                                rVar7.l(fVar2);
                            } else {
                                rVar7.p0();
                            }
                            k2.s.D(a13, rVar7, x3.g.f9320f);
                            k2.s.D(m12, rVar7, x3.g.e);
                            k2.s.u(rVar7, Integer.valueOf(hashCode3), x3.g.f9321g);
                            k2.s.z(rVar7, x3.g.f9322h);
                            k2.s.D(c12, rVar7, x3.g.f9319d);
                            w5.B(e9.F1(gnVar.P, new Object[0], null, null, 28), null, null, null, rVar7, 0, 14);
                            rVar7.c0(58846343);
                            for (hn hnVar : A0) {
                                rVar7.a0(58846746, hnVar.f1765a);
                                boolean i17 = rVar7.i(hnVar);
                                Object Q11 = rVar7.Q();
                                if (i17 || Q11 == obj4) {
                                    Q11 = new zl(2, hnVar, z0Var);
                                    rVar7.m0(Q11);
                                }
                                dn.e(hnVar, (r8.a) Q11, rVar7, 0);
                                rVar7.q(false);
                            }
                            a1.a.y(rVar7, false, true, false);
                        } else {
                            rVar7.c0(2084629829);
                            rVar7.q(false);
                        }
                    }
                    rVar7.q(false);
                    String F113 = e9.F1("Add supplies", new Object[0], null, null, 28);
                    y2.r V2 = w5.V(oVar, "add-supplies");
                    Object Q12 = rVar7.Q();
                    if (Q12 == obj4) {
                        Q12 = new lg(z0Var, 25);
                        rVar7.m0(Q12);
                    }
                    w5.d(F113, "plus", 0L, 0L, false, false, false, null, V2, (r8.a) Q12, rVar7, 805306416, 252);
                    return a0Var;
                }
                rVar6.W();
                return a0Var;
            case 5:
                k2.r rVar9 = (k2.r) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                s8.j.f("$this$FlowRow", (j1.o0) obj);
                if ((intValue6 & 17) != 16) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (rVar9.T(1 & intValue6, z16)) {
                    for (String str9 : z.c.K("severe-bleeding", "make-water-safe", "power-outage")) {
                        r9 a14 = z9.a(str9);
                        if (a14 == null) {
                            rVar9.c0(1774421669);
                        } else {
                            rVar9.c0(1774421670);
                            String str10 = a14.f2097b;
                            String str11 = a14.f2099d;
                            boolean b13 = s8.j.b((String) z0Var.getValue(), str9);
                            boolean g5 = rVar9.g(str9);
                            Object Q13 = rVar9.Q();
                            if (g5 || Q13 == obj4) {
                                Q13 = new b1.k0(24, str9, z0Var);
                                rVar9.m0(Q13);
                            }
                            y2.r V3 = w5.V(f4.p.b(oVar, false, (r8.c) Q13), "tour-guide-".concat(str9));
                            boolean g10 = rVar9.g(str9);
                            Object Q14 = rVar9.Q();
                            if (g10 || Q14 == obj4) {
                                Q14 = new w2(str9, z0Var, 5);
                                rVar9.m0(Q14);
                            }
                            w5.g(str10, str11, b13, V3, (r8.a) Q14, rVar9, 0, 0);
                        }
                        rVar9.q(false);
                    }
                } else {
                    rVar9.W();
                }
                return a0Var;
            default:
                k2.r rVar10 = (k2.r) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                s8.j.f("$this$SceneCard", (j1.y) obj);
                if ((intValue7 & 17) != 16) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (rVar10.T(intValue7 & 1, z17)) {
                    y2.r z20 = j1.d.z(oVar, 16);
                    j1.x a15 = j1.w.a(j1.j.g(14), y2.c.f9650b0, rVar10, 6);
                    int hashCode4 = Long.hashCode(rVar10.T);
                    k2.o1 m13 = rVar10.m();
                    y2.r c13 = y2.a.c(rVar10, z20);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar10.f0();
                    if (rVar10.S) {
                        rVar10.l(fVar3);
                    } else {
                        rVar10.p0();
                    }
                    k2.s.D(a15, rVar10, x3.g.f9320f);
                    k2.s.D(m13, rVar10, x3.g.e);
                    k2.s.u(rVar10, Integer.valueOf(hashCode4), x3.g.f9321g);
                    k2.s.z(rVar10, x3.g.f9322h);
                    k2.s.D(c13, rVar10, x3.g.f9319d);
                    float f11 = 8;
                    j1.d.c(null, j1.j.g(f11), j1.j.g(f11), null, 0, 0, s2.i.c(-1135855561, new n3(i14, z0Var, z18), rVar10), rVar10, 1573296);
                    String str12 = (String) z0Var.getValue();
                    Object Q15 = rVar10.Q();
                    if (Q15 == obj4) {
                        Q15 = new cm(6);
                        rVar10.m0(Q15);
                    }
                    a1.p.b(str12, null, (r8.c) Q15, null, "guide", null, x5.Y, rVar10, 1597824, 42);
                    rVar10.q(true);
                } else {
                    rVar10.W();
                }
                return a0Var;
        }
    }

    public /* synthetic */ n3(k2.z0 z0Var, int i10) {
        this.P = i10;
        switch (i10) {
            case Logger.DEBUG /* 3 */:
                wc wcVar = wc.f2330a;
                break;
            default:
                h2 h2Var = h2.f1698a;
                break;
        }
        this.Q = z0Var;
    }
}
