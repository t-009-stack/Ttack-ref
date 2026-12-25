package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class vi implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ vi(int i10, Object obj, Object obj2, boolean z3) {
        this.P = i10;
        this.R = obj;
        this.Q = z3;
        this.S = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        String F1;
        String F12;
        int i10;
        boolean z10;
        String F13;
        boolean z11;
        String str;
        String str2;
        ?? r13;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i11 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        String str3 = "invalid weight; must be greater than zero";
        Object obj4 = k2.m.f5607a;
        Object obj5 = this.S;
        boolean z16 = this.Q;
        Object obj6 = this.R;
        int i12 = 0;
        switch (i11) {
            case 0:
                r8.a aVar = (r8.a) obj6;
                k2.z0 z0Var = (k2.z0) obj5;
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$Card", (j1.y) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar, 54);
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
                    w5.J("sdcard.fill", pn.b().f1931j, 26, null, null, rVar, 390, 24);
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
                    if (z16) {
                        F1 = e9.F1("The SD card is not in the phone", new Object[0], null, null, 28);
                    } else {
                        F1 = e9.F1("The maps on the SD card can't be read", new Object[0], null, null, 28);
                    }
                    w5.Q(F1, q8.j(22, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
                    if (z16) {
                        F12 = e9.F1("What you saved on it comes back as soon as you put the card in.", new Object[0], null, null, 28);
                    } else {
                        F12 = e9.F1("The file is damaged. Delete it, then download your maps again.", new Object[0], null, null, 28);
                    }
                    w5.i(F12, null, null, 0, null, rVar, 0, 30);
                    rVar.q(true);
                    if (aVar != null) {
                        rVar.c0(2086986201);
                        w5.J("chevron.right", pn.b().f1927f, 20, null, null, rVar, 390, 24);
                        i10 = 0;
                    } else {
                        i10 = 0;
                        rVar.c0(272096428);
                    }
                    rVar.q(i10);
                    rVar.q(true);
                    if (aVar == null) {
                        rVar.c0(1632452917);
                        if (z16) {
                            F13 = e9.F1("The card is lost or broken", new Object[i10], null, null, 28);
                        } else {
                            F13 = e9.F1("Delete the damaged maps", new Object[i10], null, null, 28);
                        }
                        String str4 = F13;
                        y2.r V = w5.V(oVar, "card-lost");
                        Object Q = rVar.Q();
                        Object obj7 = Q;
                        if (Q == obj4) {
                            lg lgVar = new lg(z0Var, 9);
                            rVar.m0(lgVar);
                            obj7 = lgVar;
                        }
                        w5.y(str4, null, true, false, V, (r8.a) obj7, rVar, 196992, 10);
                        z10 = false;
                    } else {
                        rVar.c0(-933418168);
                        z10 = i10;
                    }
                    rVar.q(z10);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ji jiVar = (ji) obj6;
                fi fiVar = (fi) obj5;
                String str5 = fiVar.f1648a;
                boolean z17 = true;
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                y2.h hVar = y2.c.f9650b0;
                s8.j.f("$this$ToolPage", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar2.T(intValue2 & 1, z11)) {
                    k2.v2 v2Var = w5.f2323a;
                    t4 t4Var = new t4(i12);
                    y2.o oVar2 = y2.o.f9663a;
                    y2.r B = j1.d.B(d1.n.r(v3.x.k(oVar2, t4Var), d1.n.q(rVar2), false), jf.f1825a, 0.0f, 2);
                    j1.p1 a12 = j1.n1.a(j1.j.g(8), y2.c.Y, rVar2, 6);
                    int hashCode3 = Long.hashCode(rVar2.T);
                    k2.o1 m12 = rVar2.m();
                    y2.r c12 = y2.a.c(rVar2, B);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a12, rVar2, x3.g.f9320f);
                    k2.s.D(m12, rVar2, x3.g.e);
                    k2.s.u(rVar2, Integer.valueOf(hashCode3), x3.g.f9321g);
                    k2.s.z(rVar2, x3.g.f9322h);
                    k2.s.D(c12, rVar2, x3.g.f9319d);
                    rVar2.c0(-639696192);
                    ArrayList a13 = jiVar.a();
                    int size = a13.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Object obj8 = a13.get(i13);
                        i13++;
                        fi fiVar2 = (fi) obj8;
                        c8.a0 a0Var2 = a0Var;
                        ArrayList arrayList = a13;
                        String str6 = str3;
                        String F14 = e9.F1(fiVar2.f1649b, new Object[0], "language", null, 24);
                        boolean b10 = s8.j.b(fiVar2.f1648a, str5);
                        boolean g5 = rVar2.g(fiVar2);
                        Object Q2 = rVar2.Q();
                        if (!g5 && Q2 != obj4) {
                            z12 = z17;
                        } else {
                            z12 = z17;
                            Q2 = new z8.l(z12 ? 1 : 0, fiVar2);
                            rVar2.m0(Q2);
                        }
                        w5.g(F14, null, b10, null, (r8.a) Q2, rVar2, 0, 10);
                        a13 = arrayList;
                        z17 = z12;
                        a0Var = a0Var2;
                        str3 = str6;
                    }
                    c8.a0 a0Var3 = a0Var;
                    String str7 = str3;
                    int i14 = 0;
                    rVar2.q(false);
                    rVar2.q(z17);
                    Iterator it = jiVar.f1838b.iterator();
                    while (it.hasNext()) {
                        ci ciVar = (ci) it.next();
                        j1.x a14 = j1.w.a(j1.j.f5013c, hVar, rVar2, i14);
                        int hashCode4 = Long.hashCode(rVar2.T);
                        k2.o1 m13 = rVar2.m();
                        y2.r c13 = y2.a.c(rVar2, oVar2);
                        x3.h.O.getClass();
                        x3.f fVar3 = x3.g.f9317b;
                        rVar2.f0();
                        if (rVar2.S) {
                            rVar2.l(fVar3);
                        } else {
                            rVar2.p0();
                        }
                        k2.s.D(a14, rVar2, x3.g.f9320f);
                        k2.s.D(m13, rVar2, x3.g.e);
                        k2.s.u(rVar2, Integer.valueOf(hashCode4), x3.g.f9321g);
                        k2.s.z(rVar2, x3.g.f9322h);
                        k2.s.D(c13, rVar2, x3.g.f9319d);
                        String str8 = ciVar.f1535a;
                        List list = ciVar.f1537c;
                        y2.o oVar3 = oVar2;
                        y2.o oVar4 = oVar3;
                        w5.B(e9.F1(str8, new Object[0], "phrases", null, 24), null, j1.d.D(oVar3, 0.0f, 0.0f, 0.0f, 4, 7), null, rVar2, 384, 10);
                        rVar2.c0(-749216936);
                        Iterator it2 = list.iterator();
                        int i15 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i16 = i15 + 1;
                            if (i15 >= 0) {
                                ii iiVar = (ii) next;
                                iiVar.getClass();
                                s8.j.f("code", str5);
                                if (str5.equals("en")) {
                                    str = iiVar.f1789a;
                                } else {
                                    str = (String) iiVar.f1790b.get(str5);
                                    if (str == null) {
                                        str = BuildConfig.FLAVOR;
                                    }
                                }
                                String str9 = str;
                                Iterator it3 = it;
                                j1.p1 a15 = j1.n1.a(j1.j.f5011a, y2.c.Z, rVar2, 48);
                                int hashCode5 = Long.hashCode(rVar2.T);
                                k2.o1 m14 = rVar2.m();
                                List list2 = list;
                                y2.r c14 = y2.a.c(rVar2, oVar4);
                                x3.h.O.getClass();
                                Iterator it4 = it2;
                                x3.f fVar4 = x3.g.f9317b;
                                rVar2.f0();
                                boolean z18 = z16;
                                if (rVar2.S) {
                                    rVar2.l(fVar4);
                                } else {
                                    rVar2.p0();
                                }
                                x3.e eVar5 = x3.g.f9320f;
                                k2.s.D(a15, rVar2, eVar5);
                                x3.e eVar6 = x3.g.e;
                                k2.s.D(m14, rVar2, eVar6);
                                Integer valueOf2 = Integer.valueOf(hashCode5);
                                x3.e eVar7 = x3.g.f9321g;
                                k2.s.u(rVar2, valueOf2, eVar7);
                                x3.d dVar2 = x3.g.f9322h;
                                k2.s.z(rVar2, dVar2);
                                y2.o oVar5 = oVar4;
                                x3.e eVar8 = x3.g.f9319d;
                                k2.s.D(c14, rVar2, eVar8);
                                int i17 = i15;
                                if (1.0f <= 0.0d) {
                                    k1.a.a(str7);
                                }
                                j1.b1 b1Var2 = new j1.b1(1.0f, true);
                                String F15 = e9.F1("Shows it full screen", new Object[0], null, null, 28);
                                boolean g10 = rVar2.g(str9) | rVar2.i(iiVar) | rVar2.g(fiVar);
                                Object Q3 = rVar2.Q();
                                Object obj9 = Q3;
                                if (g10 || Q3 == obj4) {
                                    a8.e1 e1Var = new a8.e1(str9, iiVar, fiVar, 10);
                                    rVar2.m0(e1Var);
                                    obj9 = e1Var;
                                }
                                y2.r B2 = j1.d.B(w5.X(b1Var2, false, F15, null, null, (r8.a) obj9, rVar2, 13), 0.0f, 9, 1);
                                j1.x a16 = j1.w.a(j1.j.g(3), hVar, rVar2, 6);
                                y2.h hVar2 = hVar;
                                int hashCode6 = Long.hashCode(rVar2.T);
                                k2.o1 m15 = rVar2.m();
                                y2.r c15 = y2.a.c(rVar2, B2);
                                rVar2.f0();
                                if (rVar2.S) {
                                    rVar2.l(fVar4);
                                } else {
                                    rVar2.p0();
                                }
                                k2.s.D(a16, rVar2, eVar5);
                                k2.s.D(m15, rVar2, eVar6);
                                a1.a.q(hashCode6, rVar2, eVar7, rVar2, dVar2);
                                k2.s.D(c15, rVar2, eVar8);
                                m4.z zVar = q8.f2058a;
                                w5.Q(str9, i4.p0.a(q8.h(), 0L, 0L, null, null, 0L, null, 0, 3, 0L, null, 16711679), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
                                Map map = iiVar.f1791c;
                                if (map != null) {
                                    str2 = (String) map.get(str5);
                                } else {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    rVar2.c0(1556925859);
                                } else {
                                    rVar2.c0(1556925860);
                                    w5.Q(str2, q8.g(), pn.b().f1930i, null, 0, null, false, 0.0f, rVar2, 0, 248);
                                }
                                rVar2.q(false);
                                w5.i(iiVar.a(), null, null, 0, null, rVar2, 0, 30);
                                rVar2.q(true);
                                if (z18) {
                                    rVar2.c0(854687179);
                                    String F16 = e9.F1("Say it", new Object[0], null, null, 28);
                                    long j7 = pn.b().f1930i;
                                    boolean g11 = rVar2.g(str9) | rVar2.g(fiVar);
                                    Object Q4 = rVar2.Q();
                                    Object obj10 = Q4;
                                    if (g11 || Q4 == obj4) {
                                        zl zlVar = new zl(3, str9, fiVar);
                                        rVar2.m0(zlVar);
                                        obj10 = zlVar;
                                    }
                                    w5.n("speaker.wave.2.fill", F16, j7, 0.0f, 0L, false, 0.0f, null, (r8.a) obj10, rVar2, 6, 248);
                                    r13 = 0;
                                } else {
                                    r13 = 0;
                                    rVar2.c0(725598719);
                                }
                                rVar2.q(r13);
                                rVar2.q(true);
                                if (i17 < z.c.v(list2)) {
                                    rVar2.c0(1145607845);
                                    w5.r(0.0f, rVar2, r13, 1);
                                } else {
                                    rVar2.c0(1154110595);
                                }
                                rVar2.q(r13);
                                it = it3;
                                list = list2;
                                it2 = it4;
                                z16 = z18;
                                oVar4 = oVar5;
                                hVar = hVar2;
                                i15 = i16;
                            } else {
                                z.c.P();
                                throw null;
                            }
                        }
                        rVar2.q(false);
                        rVar2.q(true);
                        oVar2 = oVar4;
                        i14 = 0;
                    }
                    return a0Var3;
                }
                rVar2.W();
                return a0Var;
            default:
                s1.f1 f1Var = (s1.f1) obj6;
                k2.j1 j1Var = f1Var.f8309f;
                h1.k kVar = (h1.k) obj5;
                k2.r rVar3 = (k2.r) obj2;
                ((Integer) obj3).getClass();
                rVar3.c0(-2137546592);
                if (rVar3.k(y3.e1.f9705n) == u4.m.Q) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (((f1.n1) j1Var.getValue()) != f1.n1.P && z13) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                boolean g12 = rVar3.g(f1Var);
                Object Q5 = rVar3.Q();
                Object obj11 = Q5;
                if (g12 || Q5 == obj4) {
                    h2.k1 k1Var = new h2.k1(21, f1Var);
                    rVar3.m0(k1Var);
                    obj11 = k1Var;
                }
                k2.z0 B3 = k2.s.B((r8.c) obj11, rVar3);
                Object Q6 = rVar3.Q();
                if (Q6 == obj4) {
                    f1.m mVar = new f1.m(new nj(B3, 8));
                    rVar3.m0(mVar);
                    Q6 = mVar;
                }
                f1.k2 k2Var = (f1.k2) Q6;
                boolean g13 = rVar3.g(k2Var) | rVar3.g(f1Var);
                Object Q7 = rVar3.Q();
                Object obj12 = Q7;
                if (g13 || Q7 == obj4) {
                    s1.e1 e1Var2 = new s1.e1(k2Var, f1Var);
                    rVar3.m0(e1Var2);
                    obj12 = e1Var2;
                }
                s1.e1 e1Var3 = (s1.e1) obj12;
                f1.n1 n1Var = (f1.n1) j1Var.getValue();
                if (z16 && f1Var.f8306b.h() != 0.0f) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                y2.r b11 = f1.c2.b(e1Var3, n1Var, z15, z14, kVar);
                rVar3.q(false);
                return b11;
        }
    }

    public /* synthetic */ vi(ji jiVar, fi fiVar, boolean z3) {
        this.P = 1;
        this.R = jiVar;
        this.S = fiVar;
        this.Q = z3;
    }
}
