package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i2 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    public /* synthetic */ i2(String str, int i10) {
        this.P = i10;
        this.Q = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v166 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v84 */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        ?? r22;
        Object obj4;
        String F1;
        boolean z10;
        String F12;
        y2.r V;
        boolean z11;
        Object obj5;
        r8.a aVar;
        int i10;
        int i11;
        String str;
        boolean z12;
        boolean z13;
        int i12;
        String str2;
        boolean z14;
        boolean z15;
        int i13;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        String c10;
        String str3;
        boolean z20;
        ki kiVar;
        boolean z21;
        Map map;
        int i14;
        String str4;
        s1 s1Var;
        boolean z22;
        String F13;
        int i15;
        ?? r11;
        String str5;
        boolean z23;
        Map map2;
        Object obj6;
        String F14;
        String F15;
        String str6;
        String F16;
        boolean z24;
        boolean z25;
        int i16 = this.P;
        y2.o oVar = y2.o.f9663a;
        Object obj7 = k2.m.f5607a;
        String str7 = this.Q;
        c8.a0 a0Var = c8.a0.f1343a;
        boolean z26 = false;
        switch (i16) {
            case 0:
                String str8 = BuildConfig.FLAVOR;
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    h2 h2Var = h2.f1698a;
                    c2 c2Var = (c2) h2.h().get(str7);
                    if (c2Var != null && (str2 = c2Var.f1505b) != null) {
                        str8 = str2;
                    }
                    String str9 = (String) h2.f1706j.getValue();
                    boolean g5 = rVar.g(str7);
                    Object Q = rVar.Q();
                    Object obj8 = Q;
                    if (g5 || Q == obj7) {
                        Object e0Var = new a1.e0(str7, null);
                        rVar.m0(e0Var);
                        obj8 = e0Var;
                    }
                    r8.e eVar = (r8.e) obj8;
                    Object Q2 = rVar.Q();
                    Object obj9 = Q2;
                    if (Q2 == obj7) {
                        Object x10 = k2.s.x(d8.v.P);
                        rVar.m0(x10);
                        obj9 = x10;
                    }
                    k2.z0 z0Var = (k2.z0) obj9;
                    boolean i17 = rVar.i(eVar);
                    Object Q3 = rVar.Q();
                    if (!i17 && Q3 != obj7) {
                        r22 = 0;
                        obj4 = Q3;
                    } else {
                        r22 = 0;
                        Object r2Var = new k2.r2(eVar, z0Var, null, 2);
                        rVar.m0(r2Var);
                        obj4 = r2Var;
                    }
                    k2.s.g(str7, str9, (r8.e) obj4, rVar);
                    if (c2Var != null && c2Var.e) {
                        F1 = e9.F1("You checked that this is {0}", new Object[]{str8}, r22, r22, 28);
                    } else {
                        F1 = e9.F1("Is this really {0}?", new Object[]{str8}, r22, r22, 28);
                    }
                    String str10 = F1;
                    m4.z zVar = q8.f2058a;
                    w5.Q(str10, q8.j(34, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
                    w5.i(e9.F1("Anyone can type any name. Meet {0} and scan the code on their phone, or read these numbers to each other. On both phones they must be the same.", new Object[]{str8}, null, null, 28), null, q8.c(), 0, null, rVar, 0, 26);
                    y2.r V2 = w5.V(j1.d.z(j1.u1.h(w5.S(j1.u1.f5062a, pn.b().f1924b, jf.f1826b), 150, 0.0f, 2), 20), "safety-number");
                    Object Q4 = rVar.Q();
                    Object obj10 = Q4;
                    if (Q4 == obj7) {
                        Object fVar = new b9.f(21);
                        rVar.m0(fVar);
                        obj10 = fVar;
                    }
                    y2.r b10 = f4.p.b(V2, true, (r8.c) obj10);
                    j1.u uVar = j1.j.f5011a;
                    j1.x a10 = j1.w.a(new j1.h(14, false, new j1.c(y2.c.Z, 0)), y2.c.f9651c0, rVar, 54);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c11 = y2.a.c(rVar, b10);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar2);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(a10, rVar, x3.g.f9320f);
                    k2.s.D(m10, rVar, x3.g.e);
                    k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar, x3.g.f9322h);
                    k2.s.D(c11, rVar, x3.g.f9319d);
                    if (((List) z0Var.getValue()).isEmpty()) {
                        rVar.c0(1581049460);
                        w5.F(0.0f, 0L, null, rVar, 0, 7);
                        z10 = false;
                    } else {
                        z10 = false;
                        rVar.c0(1767898772);
                    }
                    rVar.q(z10);
                    rVar.c0(1581049882);
                    ArrayList b02 = d8.o.b0((List) z0Var.getValue(), 3);
                    int size = b02.size();
                    int i18 = 0;
                    while (i18 < size) {
                        Object obj11 = b02.get(i18);
                        i18++;
                        List<String> list = (List) obj11;
                        j1.d0 d0Var = j1.u1.f5062a;
                        j1.p1 a11 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar, 0);
                        int hashCode2 = Long.hashCode(rVar.T);
                        k2.o1 m11 = rVar.m();
                        y2.r c12 = y2.a.c(rVar, d0Var);
                        x3.h.O.getClass();
                        x3.f fVar3 = x3.g.f9317b;
                        rVar.f0();
                        if (rVar.S) {
                            rVar.l(fVar3);
                        } else {
                            rVar.p0();
                        }
                        k2.s.D(a11, rVar, x3.g.f9320f);
                        k2.s.D(m11, rVar, x3.g.e);
                        k2.s.u(rVar, Integer.valueOf(hashCode2), x3.g.f9321g);
                        k2.s.z(rVar, x3.g.f9322h);
                        k2.s.D(c12, rVar, x3.g.f9319d);
                        rVar.c0(-1589871084);
                        for (String str11 : list) {
                            m4.z zVar2 = q8.f2058a;
                            i4.p0 b11 = q8.b(21, true);
                            if (1.0f <= 0.0d) {
                                k1.a.a("invalid weight; must be greater than zero");
                            }
                            w5.Q(str11, b11, 0L, new j1.b1(1.0f, true), 1, new t4.k(3), false, 0.0f, rVar, 24576, 196);
                        }
                        rVar.q(false);
                        rVar.q(true);
                    }
                    rVar.q(false);
                    rVar.q(true);
                    String F17 = e9.F1("Scan {0}'s code", new Object[]{str8}, null, null, 28);
                    boolean g10 = rVar.g(str7);
                    Object Q5 = rVar.Q();
                    Object obj12 = Q5;
                    if (g10 || Q5 == obj7) {
                        Object vVar = new v(3, str7, false);
                        rVar.m0(vVar);
                        obj12 = vVar;
                    }
                    w5.d(F17, "qrcode.viewfinder", 0L, 0L, false, false, false, null, null, (r8.a) obj12, rVar, 48, 508);
                    if (c2Var != null && c2Var.e) {
                        rVar.c0(1344605469);
                        i12 = 0;
                        boolean z27 = false;
                        F12 = e9.F1("Not sure any more", new Object[0], null, null, 28);
                        boolean g11 = rVar.g(str7);
                        Object Q6 = rVar.Q();
                        Object obj13 = Q6;
                        if (g11 || Q6 == obj7) {
                            Object vVar2 = new v(4, str7, z27 ? 1 : 0);
                            rVar.m0(vVar2);
                            obj13 = vVar2;
                        }
                        aVar = (r8.a) obj13;
                        i10 = 0;
                        i11 = 30;
                        str = null;
                        z12 = false;
                        z13 = false;
                        V = null;
                    } else {
                        rVar.c0(1344607542);
                        F12 = e9.F1("The numbers match", new Object[0], null, null, 28);
                        V = w5.V(oVar, "safety-match");
                        boolean g12 = rVar.g(str7);
                        Object Q7 = rVar.Q();
                        if (!g12 && Q7 != obj7) {
                            z11 = false;
                            obj5 = Q7;
                        } else {
                            z11 = false;
                            Object vVar3 = new v(5, str7, false ? 1 : 0);
                            rVar.m0(vVar3);
                            obj5 = vVar3;
                        }
                        aVar = (r8.a) obj5;
                        i10 = 0;
                        i11 = 14;
                        str = null;
                        z12 = false;
                        z13 = false;
                        i12 = z11;
                    }
                    w5.y(F12, str, z12, z13, V, aVar, rVar, i10, i11);
                    rVar.q(i12);
                    String F18 = e9.F1("Their code is under the QR button on the first page of Nearby chat.", new Object[i12], null, null, 28);
                    m4.z zVar3 = q8.f2058a;
                    w5.i(F18, null, q8.e(), 0, null, rVar, 0, 26);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                r8.a aVar2 = (r8.a) obj;
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("close", aVar2);
                if ((intValue2 & 6) == 0) {
                    if (rVar2.i(aVar2)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    intValue2 |= i13;
                }
                if ((intValue2 & 19) != 18) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (rVar2.T(intValue2 & 1, z14)) {
                    if ((intValue2 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    Object Q8 = rVar2.Q();
                    if (z15 || Q8 == obj7) {
                        Q8 = new n2(0, aVar2);
                        rVar2.m0(Q8);
                    }
                    x5.s(str7, aVar2, (r8.c) Q8, rVar2, (intValue2 << 3) & 112);
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar3 = (k2.r) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                s8.j.f("$this$TextButton", (j1.q1) obj);
                if ((intValue3 & 17) != 16) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (rVar3.T(intValue3 & 1, z16)) {
                    m4.z zVar4 = q8.f2058a;
                    w5.Q(this.Q, q8.j(20, q8.f2058a), pn.b().f1927f, null, 0, null, false, 0.0f, rVar3, 0, 248);
                } else {
                    rVar3.W();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                k2.r rVar4 = (k2.r) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                s8.j.f("$this$item", (l1.d) obj);
                if ((intValue4 & 17) != 16) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (rVar4.T(intValue4 & 1, z17)) {
                    m4.z zVar5 = q8.f2058a;
                    i4.p0 j7 = q8.j(40, q8.f2060c);
                    y2.r D = j1.d.D(j1.u1.f5062a, 0.0f, 0.0f, 0.0f, 10, 7);
                    Object Q9 = rVar4.Q();
                    if (Q9 == obj7) {
                        z18 = false;
                        Q9 = new s4(false ? 1 : 0);
                        rVar4.m0(Q9);
                    } else {
                        z18 = false;
                    }
                    w5.Q(this.Q, j7, 0L, f4.p.b(D, z18, (r8.c) Q9), 0, null, false, 0.0f, rVar4, 0, 244);
                } else {
                    rVar4.W();
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                k2.r rVar5 = (k2.r) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue5 & 17) != 16) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (rVar5.T(intValue5 & 1, z19)) {
                    Object[] objArr = {str7};
                    boolean g13 = rVar5.g(str7);
                    Object Q10 = rVar5.Q();
                    Object obj14 = Q10;
                    if (g13 || Q10 == obj7) {
                        Object vVar4 = new v(13, str7, z26);
                        rVar5.m0(vVar4);
                        obj14 = vVar4;
                    }
                    k2.z0 z0Var2 = (k2.z0) v2.m.c(objArr, (r8.a) obj14, rVar5, 0);
                    Object Q11 = rVar5.Q();
                    Object obj15 = Q11;
                    if (Q11 == obj7) {
                        Object x11 = k2.s.x(Boolean.FALSE);
                        rVar5.m0(x11);
                        obj15 = x11;
                    }
                    k2.z0 z0Var3 = (k2.z0) obj15;
                    p1 p1Var = p1.f2026a;
                    List<s1> a12 = p1.a((String) z0Var2.getValue());
                    s1 s1Var2 = (s1) d8.o.q0(a12);
                    if (s1Var2 == null) {
                        rVar5.c0(-1205243502);
                        w5.j("book.closed", e9.F1("No longer available", new Object[0], null, null, 28), e9.F1("This book was removed by its publisher.", new Object[0], null, null, 28), null, null, rVar5, 6, 56);
                        rVar5.q(false);
                    } else {
                        int i19 = s1Var2.f2166i;
                        String str12 = s1Var2.e;
                        String str13 = s1Var2.f2162d;
                        rVar5.c0(1292354450);
                        ki a13 = wk.a(s1Var2);
                        boolean g14 = rVar5.g((String) z0Var2.getValue()) | rVar5.g(p1.d().f1806c);
                        Object Q12 = rVar5.Q();
                        Object obj16 = Q12;
                        if (g14 || Q12 == obj7) {
                            Object b12 = y0.f2389a.b((String) z0Var2.getValue());
                            rVar5.m0(b12);
                            obj16 = b12;
                        }
                        Map map3 = (Map) obj16;
                        y0 y0Var = y0.f2389a;
                        String c13 = y0.c();
                        j1.p1 a14 = j1.n1.a(j1.j.g(16), y2.c.Y, rVar5, 6);
                        int hashCode3 = Long.hashCode(rVar5.T);
                        k2.o1 m12 = rVar5.m();
                        y2.r c14 = y2.a.c(rVar5, oVar);
                        x3.h.O.getClass();
                        x3.f fVar4 = x3.g.f9317b;
                        rVar5.f0();
                        if (rVar5.S) {
                            rVar5.l(fVar4);
                        } else {
                            rVar5.p0();
                        }
                        x3.e eVar2 = x3.g.f9320f;
                        k2.s.D(a14, rVar5, eVar2);
                        x3.e eVar3 = x3.g.e;
                        k2.s.D(m12, rVar5, eVar3);
                        Integer valueOf = Integer.valueOf(hashCode3);
                        x3.e eVar4 = x3.g.f9321g;
                        k2.s.u(rVar5, valueOf, eVar4);
                        x3.d dVar = x3.g.f9322h;
                        k2.s.z(rVar5, dVar);
                        x3.e eVar5 = x3.g.f9319d;
                        k2.s.D(c14, rVar5, eVar5);
                        if (a13 != null) {
                            c10 = a13.f1881c;
                        } else {
                            c10 = wk.c(s1Var2);
                        }
                        w5.K(c10, pn.b().f1934m, 72, rVar5, 384, 0);
                        j1.h g15 = j1.j.g(4);
                        y2.h hVar = y2.c.f9650b0;
                        j1.x a15 = j1.w.a(g15, hVar, rVar5, 6);
                        int hashCode4 = Long.hashCode(rVar5.T);
                        k2.o1 m13 = rVar5.m();
                        y2.r c15 = y2.a.c(rVar5, oVar);
                        rVar5.f0();
                        if (rVar5.S) {
                            rVar5.l(fVar4);
                        } else {
                            rVar5.p0();
                        }
                        k2.s.D(a15, rVar5, eVar2);
                        k2.s.D(m13, rVar5, eVar3);
                        a1.a.q(hashCode4, rVar5, eVar4, rVar5, dVar);
                        k2.s.D(c15, rVar5, eVar5);
                        if (a13 != null && (F16 = e9.F1(a13.f1880b, new Object[0], null, null, 28)) != null) {
                            str3 = F16;
                        } else {
                            str3 = str13;
                        }
                        m4.z zVar6 = q8.f2058a;
                        w5.Q(str3, q8.j(34, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar5, 0, 252);
                        if (map3.size() < 2) {
                            rVar5.c0(249469553);
                            String e = y0.e(s1Var2.d());
                            if (e == null) {
                                str6 = BuildConfig.FLAVOR;
                            } else {
                                str6 = e;
                            }
                            w5.i(str6, null, q8.c(), 0, null, rVar5, 0, 26);
                            z20 = false;
                        } else {
                            z20 = false;
                            rVar5.c0(-856317904);
                        }
                        rVar5.q(z20);
                        rVar5.q(true);
                        rVar5.q(true);
                        if (map3.size() > 1) {
                            rVar5.c0(-1205222681);
                            j1.d0 d0Var2 = j1.u1.f5062a;
                            j1.p1 a16 = j1.n1.a(j1.j.f5016g, y2.c.Z, rVar5, 54);
                            int hashCode5 = Long.hashCode(rVar5.T);
                            k2.o1 m14 = rVar5.m();
                            y2.r c16 = y2.a.c(rVar5, d0Var2);
                            rVar5.f0();
                            kiVar = a13;
                            if (rVar5.S) {
                                rVar5.l(fVar4);
                            } else {
                                rVar5.p0();
                            }
                            k2.s.D(a16, rVar5, eVar2);
                            k2.s.D(m14, rVar5, eVar3);
                            a1.a.q(hashCode5, rVar5, eVar4, rVar5, dVar);
                            k2.s.D(c16, rVar5, eVar5);
                            String F19 = e9.F1("Language of this book", new Object[0], null, null, 28);
                            if (1.0f <= 0.0d) {
                                k1.a.a("invalid weight; must be greater than zero");
                            }
                            w5.Q(F19, null, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar5, 0, 246);
                            String e10 = y0.e(s1Var2.d());
                            if (e10 == null) {
                                e10 = e9.F1("Language", new Object[0], null, null, 28);
                            }
                            String str14 = e10;
                            y2.r V3 = w5.V(oVar, "book-language");
                            Object Q13 = rVar5.Q();
                            Object obj17 = Q13;
                            if (Q13 == obj7) {
                                Object t6Var = new t6(z0Var3, 14);
                                rVar5.m0(t6Var);
                                obj17 = t6Var;
                            }
                            w5.g(str14, "globe", false, V3, (r8.a) obj17, rVar5, 24624, 4);
                            rVar5.q(true);
                            z21 = false;
                        } else {
                            kiVar = a13;
                            z21 = false;
                            rVar5.c0(1293070674);
                        }
                        rVar5.q(z21);
                        if (!s1Var2.d().contains(c13) && !s1Var2.d().contains("mul")) {
                            rVar5.c0(-1205211874);
                            map = map3;
                            if (map.containsKey(c13)) {
                                F15 = e9.F1("Also exists in your language: {0}", new Object[]{p1.f(c13)}, null, null, 28);
                            } else {
                                F15 = e9.F1("Does not exist in your language: {0}", new Object[]{p1.f(c13)}, null, null, 28);
                            }
                            w5.i(F15, null, null, 0, null, rVar5, 0, 30);
                            i14 = 0;
                        } else {
                            map = map3;
                            i14 = 0;
                            rVar5.c0(1293304786);
                        }
                        rVar5.q(i14);
                        if (kiVar != null && (F14 = e9.F1(kiVar.f1882d, new Object[i14], null, null, 28)) != null) {
                            str4 = F14;
                        } else {
                            str4 = str12;
                        }
                        w5.Q(str4, q8.h(), 0L, null, 0, null, false, 0.0f, rVar5, 0, 252);
                        if (kiVar != null && !s1Var2.e() && str12.length() > 0) {
                            rVar5.c0(-1205203352);
                            s1Var = s1Var2;
                            w5.i(s1Var.e, null, q8.c(), 0, null, rVar5, 0, 26);
                            z22 = false;
                        } else {
                            s1Var = s1Var2;
                            z22 = false;
                            rVar5.c0(1293424818);
                        }
                        rVar5.q(z22);
                        uk.f2252a.getClass();
                        String a17 = uk.a();
                        k2.j1 j1Var = ui.f2238a;
                        final boolean o10 = ui.o(a17);
                        nb nbVar = nb.f1948a;
                        List f10 = nb.f();
                        b8 b8Var = b8.f1465a;
                        s1 s1Var3 = s1Var;
                        boolean g16 = rVar5.g(f10) | rVar5.e(b8.k().size()) | rVar5.g(a17) | rVar5.h(o10);
                        Object Q14 = rVar5.Q();
                        Object obj18 = Q14;
                        if (g16 || Q14 == obj7) {
                            Object valueOf2 = Long.valueOf(ui.g(a17));
                            rVar5.m0(valueOf2);
                            obj18 = valueOf2;
                        }
                        Map map4 = map;
                        final long longValue = ((Number) obj18).longValue();
                        j1.x a18 = j1.w.a(j1.j.g(12), hVar, rVar5, 6);
                        int hashCode6 = Long.hashCode(rVar5.T);
                        k2.o1 m15 = rVar5.m();
                        y2.r c17 = y2.a.c(rVar5, oVar);
                        rVar5.f0();
                        if (rVar5.S) {
                            rVar5.l(fVar4);
                        } else {
                            rVar5.p0();
                        }
                        k2.s.D(a18, rVar5, eVar2);
                        k2.s.D(m15, rVar5, eVar3);
                        a1.a.q(hashCode6, rVar5, eVar4, rVar5, dVar);
                        k2.s.D(c17, rVar5, eVar5);
                        rVar5.c0(-735904201);
                        for (final s1 s1Var4 : a12) {
                            w5.e(null, 0L, 0.0f, s2.i.c(574851588, new r8.f() { // from class: com.oxprobabillity.hardtack.ub
                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Code restructure failed: missing block: B:46:0x018a, code lost:
                                
                                    if (r2.equals("maxi") == false) goto L51;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x019e, code lost:
                                
                                    r2 = com.oxprobabillity.hardtack.e9.F1("Full articles with pictures.", new java.lang.Object[0], null, null, 28);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:49:0x0193, code lost:
                                
                                    if (r2.equals("full") == false) goto L51;
                                 */
                                /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
                                /* JADX WARN: Removed duplicated region for block: B:20:0x00be  */
                                /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x013d  */
                                /* JADX WARN: Removed duplicated region for block: B:32:0x014e  */
                                /* JADX WARN: Removed duplicated region for block: B:51:0x00ee  */
                                /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
                                @Override // r8.f
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.lang.Object c(java.lang.Object r19, java.lang.Object r20, java.lang.Object r21) {
                                    /*
                                        Method dump skipped, instructions count: 560
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.ub.c(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                                }
                            }, rVar5), rVar5, 3072, 7);
                        }
                        rVar5.q(false);
                        rVar5.q(true);
                        h1.P.getClass();
                        h1 d10 = lp.d(s1Var3);
                        if (d10 == null) {
                            rVar5.c0(1294667793);
                        } else {
                            rVar5.c0(1294667794);
                            w5.f(d10, null, true, rVar5, 384, 2);
                        }
                        rVar5.q(false);
                        if (s1Var3.e()) {
                            F13 = e9.F1("Put together by Hardtack from Wikipedia. The authors are named in the book.", new Object[0], null, null, 28);
                        } else {
                            F13 = e9.F1("Prepared by Kiwix from {0}.", new Object[]{str13}, null, null, 28);
                        }
                        if (i19 > 0) {
                            List list2 = jb.f1817a;
                            String c18 = jb.c();
                            String format = NumberFormat.getIntegerInstance(jb.f().f1658b).format(Integer.valueOf(i19));
                            s8.j.e("format(...)", format);
                            i15 = 28;
                            r11 = 0;
                            str5 = e2.a.i(c18, e9.F1("{0} articles.", new Object[]{format}, null, null, 28));
                        } else {
                            i15 = 28;
                            r11 = 0;
                            str5 = BuildConfig.FLAVOR;
                        }
                        List list3 = jb.f1817a;
                        String str15 = F13 + str5 + jb.c() + e9.F1("Every download is checked, so a damaged or changed file is never used.", new Object[0], r11, r11, i15) + "\n" + e9.F1("Free space: {0}", new Object[]{h7.h(longValue)}, r11, r11, i15);
                        m4.z zVar7 = q8.f2058a;
                        w5.i(str15, null, q8.e(), 0, null, rVar5, 0, 26);
                        if (((Boolean) z0Var3.getValue()).booleanValue()) {
                            rVar5.c0(-1205148792);
                            String F110 = e9.F1("Language", new Object[0], null, null, 28);
                            y0 y0Var2 = y0.f2389a;
                            List g17 = y0.g(map4.keySet());
                            ArrayList d11 = s1Var3.d();
                            int size2 = d11.size();
                            int i20 = 0;
                            while (true) {
                                if (i20 < size2) {
                                    Object obj19 = d11.get(i20);
                                    i20++;
                                    map2 = map4;
                                    if (map2.containsKey((String) obj19)) {
                                        obj6 = obj19;
                                    } else {
                                        map4 = map2;
                                    }
                                } else {
                                    map2 = map4;
                                    obj6 = null;
                                }
                            }
                            String str16 = (String) obj6;
                            Object Q15 = rVar5.Q();
                            Object obj20 = Q15;
                            if (Q15 == obj7) {
                                Object t6Var2 = new t6(z0Var3, 15);
                                rVar5.m0(t6Var2);
                                obj20 = t6Var2;
                            }
                            r8.a aVar3 = (r8.a) obj20;
                            boolean g18 = rVar5.g(z0Var2) | rVar5.i(map2);
                            Object Q16 = rVar5.Q();
                            Object obj21 = Q16;
                            if (g18 || Q16 == obj7) {
                                Object k0Var = new b1.k0(16, map2, z0Var2);
                                rVar5.m0(k0Var);
                                obj21 = k0Var;
                            }
                            w5.h(F110, g17, str16, aVar3, (r8.c) obj21, rVar5, 3072);
                            z23 = false;
                        } else {
                            z23 = false;
                            rVar5.c0(1295239186);
                        }
                        rVar5.q(z23);
                        rVar5.q(z23);
                    }
                } else {
                    rVar5.W();
                }
                return a0Var;
            case 5:
                k2.r rVar6 = (k2.r) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue6 & 17) != 16) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                if (rVar6.T(intValue6 & 1, z24)) {
                    nb nbVar2 = nb.f1948a;
                    List e11 = nb.e();
                    if (e11 == null || !e11.isEmpty()) {
                        Iterator it = e11.iterator();
                        while (it.hasNext()) {
                            if (s8.j.b(((ab) it.next()).f1444a.f1994a, str7)) {
                                rVar6.c0(-142878235);
                                e9.p(0, rVar6);
                                rVar6.q(false);
                            }
                        }
                    }
                    rVar6.c0(-142877642);
                    w5.j("doc.questionmark", e9.F1("Can't open this book", new Object[0], null, null, 28), e9.F1("The file may be damaged. Delete it and download it again.", new Object[0], null, null, 28), null, null, rVar6, 6, 56);
                    rVar6.q(false);
                } else {
                    rVar6.W();
                }
                return a0Var;
            case 6:
                k2.r rVar7 = (k2.r) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                s8.j.f("$this$item", (l1.d) obj);
                if ((intValue7 & 17) != 16) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                if (rVar7.T(intValue7 & 1, z25)) {
                    float f11 = 16;
                    y2.r e12 = j1.d.D(y2.o.f9663a, 0.0f, f11, 0.0f, 0.0f, 13).e(j1.u1.f5062a);
                    long j9 = pn.b().f1924b;
                    k2.v2 v2Var = w5.f2323a;
                    y2.r z28 = j1.d.z(w5.S(e12, j9, jf.f1826b), f11);
                    v3.n0 d12 = j1.q.d(y2.c.P, false);
                    int hashCode7 = Long.hashCode(rVar7.T);
                    k2.o1 m16 = rVar7.m();
                    y2.r c19 = y2.a.c(rVar7, z28);
                    x3.h.O.getClass();
                    x3.f fVar5 = x3.g.f9317b;
                    rVar7.f0();
                    if (rVar7.S) {
                        rVar7.l(fVar5);
                    } else {
                        rVar7.p0();
                    }
                    k2.s.D(d12, rVar7, x3.g.f9320f);
                    k2.s.D(m16, rVar7, x3.g.e);
                    k2.s.u(rVar7, Integer.valueOf(hashCode7), x3.g.f9321g);
                    k2.s.z(rVar7, x3.g.f9322h);
                    k2.s.D(c19, rVar7, x3.g.f9319d);
                    String x02 = a9.n.x0(6000, str7);
                    m4.z zVar8 = q8.f2058a;
                    c0.a(x02, q8.g(), rVar7, 0, 0);
                    rVar7.q(true);
                } else {
                    rVar7.W();
                }
                return a0Var;
            default:
                k2.r rVar8 = (k2.r) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                s8.j.f("$this$item", (l1.d) obj);
                if ((intValue8 & 17) != 16) {
                    z26 = true;
                }
                if (rVar8.T(intValue8 & 1, z26)) {
                    w5.i(this.Q, j1.d.D(y2.o.f9663a, 0.0f, 12, 0.0f, 4, 5), null, 0, null, rVar8, 48, 28);
                } else {
                    rVar8.W();
                }
                return a0Var;
        }
    }
}
