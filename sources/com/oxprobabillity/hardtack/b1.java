package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class b1 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ b1(s1 s1Var, ag agVar, ab abVar, k2.z0 z0Var) {
        this.P = 1;
        this.S = s1Var;
        this.Q = agVar;
        this.T = abVar;
        this.R = z0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04e5  */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.String, java.lang.Number] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object d(java.lang.Object r34, java.lang.Object r35, java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 1273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.b1.d(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [k2.r] */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v73, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r4v2, types: [k2.r] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.lang.Object] */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        ki kiVar;
        ki kiVar2;
        boolean z10;
        String F1;
        String str;
        boolean z11;
        ?? r32;
        boolean z12;
        boolean z13;
        String F12;
        String str2;
        boolean z14;
        int i10;
        boolean z15;
        int i11;
        boolean z16;
        int i12 = this.P;
        y2.r rVar = y2.o.f9663a;
        Object obj4 = k2.m.f5607a;
        c8.a0 a0Var = c8.a0.f1343a;
        h8.c cVar = null;
        Object obj5 = this.Q;
        Object obj6 = this.T;
        boolean z17 = true;
        Object obj7 = this.R;
        Object obj8 = this.S;
        switch (i12) {
            case 0:
                String str3 = (String) obj8;
                k2.z0 z0Var = (k2.z0) obj7;
                ag agVar = (ag) obj5;
                k2.z0 z0Var2 = (k2.z0) obj6;
                ?? r4 = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                y2.h hVar = y2.c.f9650b0;
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (r4.T(intValue & 1, z3)) {
                    String F13 = e9.F1("Guides and tools change with the app. A book stays in the language it was written in, so the same book in another language is a separate download.", new Object[0], null, null, 28);
                    m4.z zVar = q8.f2058a;
                    w5.i(F13, null, q8.c(), 0, null, r4, 0, 26);
                    j1.d0 d0Var = j1.u1.f5062a;
                    j1.p1 a10 = j1.n1.a(j1.j.f5016g, y2.c.Z, r4, 54);
                    int hashCode = Long.hashCode(r4.T);
                    k2.o1 m10 = r4.m();
                    y2.r c10 = y2.a.c(r4, d0Var);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    r4.f0();
                    if (r4.S) {
                        r4.l(fVar);
                    } else {
                        r4.p0();
                    }
                    k2.s.D(a10, r4, x3.g.f9320f);
                    k2.s.D(m10, r4, x3.g.e);
                    k2.s.u(r4, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(r4, x3.g.f9322h);
                    k2.s.D(c10, r4, x3.g.f9319d);
                    String F14 = e9.F1("Language", new Object[0], null, null, 28);
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    w5.Q(F14, null, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, r4, 0, 246);
                    p1 p1Var = p1.f2026a;
                    String f10 = p1.f(str3);
                    y2.r V = w5.V(rVar, "twins-language");
                    Object Q = r4.Q();
                    if (Q == obj4) {
                        Q = new u(4, z0Var, false);
                        r4.m0(Q);
                    }
                    w5.g(f10, "globe", false, V, (r8.a) Q, r4, 24624, 4);
                    r4.q(true);
                    nb nbVar = nb.f1948a;
                    boolean g5 = r4.g(nb.f()) | r4.g(str3) | r4.g(nb.e()) | r4.g(p1.d().f1806c);
                    Object Q2 = r4.Q();
                    if (g5 || Q2 == obj4) {
                        y0 y0Var = y0.f2389a;
                        Q2 = y0.i(str3);
                        r4.m0(Q2);
                    }
                    List<c8.j> list = (List) Q2;
                    ArrayList v0 = d8.o.v0(nb.f(), nb.e());
                    ArrayList arrayList = new ArrayList();
                    int size = v0.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Object obj9 = v0.get(i13);
                        i13++;
                        if (((ab) obj9).f1444a.f1995b == lf.R) {
                            arrayList.add(obj9);
                        }
                    }
                    if (list.isEmpty()) {
                        r4.c0(142068224);
                        String F15 = e9.F1("Nothing to add", new Object[0], null, null, 28);
                        if (arrayList.isEmpty()) {
                            str = e9.F1("You have no books on this phone yet. Choose some below.", new Object[0], null, null, 28);
                            z10 = false;
                        } else {
                            if (!arrayList.isEmpty()) {
                                int size2 = arrayList.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj10 = arrayList.get(i14);
                                    i14++;
                                    y0 y0Var2 = y0.f2389a;
                                    if (!y0.f(((ab) obj10).f1444a).contains(str3)) {
                                        z10 = false;
                                        F1 = e9.F1("The books you saved have no version in this language. Others do: choose below.", new Object[0], null, null, 28);
                                        str = F1;
                                    }
                                }
                            }
                            z10 = false;
                            F1 = e9.F1("All your books are already in this language.", new Object[0], null, null, 28);
                            str = F1;
                        }
                        w5.j("globe", F15, str, null, null, r4, 6, 56);
                        r4.q(z10);
                    } else {
                        r4.c0(142079906);
                        j1.x a11 = j1.w.a(j1.j.g(12), hVar, r4, 6);
                        int hashCode2 = Long.hashCode(r4.T);
                        k2.o1 m11 = r4.m();
                        y2.r c11 = y2.a.c(r4, rVar);
                        x3.h.O.getClass();
                        x3.f fVar2 = x3.g.f9317b;
                        r4.f0();
                        if (r4.S) {
                            r4.l(fVar2);
                        } else {
                            r4.p0();
                        }
                        k2.s.D(a11, r4, x3.g.f9320f);
                        k2.s.D(m11, r4, x3.g.e);
                        k2.s.u(r4, Integer.valueOf(hashCode2), x3.g.f9321g);
                        k2.s.z(r4, x3.g.f9322h);
                        k2.s.D(c11, r4, x3.g.f9319d);
                        r4.c0(1409894602);
                        for (c8.j jVar : list) {
                            ab abVar = (ab) jVar.P;
                            s1 s1Var = (s1) jVar.Q;
                            r4.a0(1409895284, abVar.f1444a.f1994a);
                            w5.e(null, 0L, 0.0f, s2.i.c(-1792657481, new b1(s1Var, agVar, abVar, z0Var2), r4), r4, 3072, 7);
                            r4.q(false);
                        }
                        a1.a.y(r4, false, true, false);
                    }
                    nb nbVar2 = nb.f1948a;
                    List f11 = nb.f();
                    p1 p1Var2 = p1.f2026a;
                    boolean g10 = r4.g(f11) | r4.g(str3) | r4.g(p1.d().f1806c);
                    Object Q3 = r4.Q();
                    Object obj11 = Q3;
                    if (g10 || Q3 == obj4) {
                        List f12 = nb.f();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj12 : f12) {
                            ab abVar2 = (ab) obj12;
                            of ofVar = abVar2.f1444a;
                            if (ofVar.f1995b == lf.R) {
                                y0 y0Var3 = y0.f2389a;
                                if (!y0.f(ofVar).contains(str3) && y0Var3.h(abVar2, str3) == null) {
                                    arrayList2.add(obj12);
                                }
                            }
                        }
                        r4.m0(arrayList2);
                        obj11 = arrayList2;
                    }
                    List<ab> list2 = (List) obj11;
                    if (!list2.isEmpty()) {
                        r4.c0(142120525);
                        j1.x a12 = j1.w.a(j1.j.g(6), hVar, r4, 6);
                        int hashCode3 = Long.hashCode(r4.T);
                        k2.o1 m12 = r4.m();
                        y2.r c12 = y2.a.c(r4, rVar);
                        x3.h.O.getClass();
                        x3.f fVar3 = x3.g.f9317b;
                        r4.f0();
                        if (r4.S) {
                            r4.l(fVar3);
                        } else {
                            r4.p0();
                        }
                        k2.s.D(a12, r4, x3.g.f9320f);
                        k2.s.D(m12, r4, x3.g.e);
                        k2.s.u(r4, Integer.valueOf(hashCode3), x3.g.f9321g);
                        k2.s.z(r4, x3.g.f9322h);
                        k2.s.D(c12, r4, x3.g.f9319d);
                        w5.B(e9.F1("Not in this language", new Object[0], null, null, 28), null, null, null, r4, 0, 14);
                        w5.i(e9.F1("There is no version of these books in this language yet:", new Object[0], null, null, 28), null, null, 0, null, r4, 0, 30);
                        r4.c0(-2082893126);
                        for (ab abVar3 : list2) {
                            String b10 = abVar3.f1444a.b();
                            y0 y0Var4 = y0.f2389a;
                            String n02 = d8.o.n0(d8.l.f0(new String[]{b10, y0.d(abVar3.f1444a)}), ", ", null, null, null, 62);
                            m4.z zVar2 = q8.f2058a;
                            w5.Q(n02, q8.g(), 0L, null, 0, null, false, 0.0f, r4, 0, 252);
                        }
                        a1.a.y(r4, false, true, false);
                    } else {
                        r4.c0(111066891);
                        r4.q(false);
                    }
                    nb nbVar3 = nb.f1948a;
                    List f13 = nb.f();
                    p1 p1Var3 = p1.f2026a;
                    boolean g11 = r4.g(f13) | r4.g(str3) | r4.g(p1.d().f1806c);
                    Object Q4 = r4.Q();
                    Object obj13 = Q4;
                    if (g11 || Q4 == obj4) {
                        List list3 = wk.f2347a;
                        List<String> K = z.c.K("hardtack_{l}_survival", "wikipedia_{l}_medicine", "medlineplus.gov_{l}_all", "ready.gov_{l}_all", "wikipedia_{l}_top", "ifixit_{l}_all", "wikibooks_{l}_all", "wikivoyage_{l}_all", "wiktionary_{l}_all", "kochwiki.org_de_all", "cuisinelibre.org_fr_all");
                        ArrayList arrayList3 = new ArrayList();
                        for (String str4 : K) {
                            Iterator it = wk.f2347a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Iterator it2 = ((vk) it.next()).f2313d.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            kiVar2 = it2.next();
                                            if (((ki) kiVar2).f1879a.equals(str4)) {
                                            }
                                        } else {
                                            kiVar2 = 0;
                                        }
                                    }
                                    kiVar = kiVar2;
                                    if (kiVar != null) {
                                    }
                                } else {
                                    kiVar = null;
                                }
                            }
                            if (kiVar != null) {
                                arrayList3.add(kiVar);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int size3 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size3) {
                            Object obj14 = arrayList3.get(i15);
                            i15++;
                            if (((ki) obj14).b(str3)) {
                                arrayList4.add(obj14);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size4 = arrayList4.size();
                        int i16 = 0;
                        while (i16 < size4) {
                            Object obj15 = arrayList4.get(i16);
                            i16++;
                            List<s1> a13 = ((ki) obj15).a(str3);
                            if (!a13.isEmpty()) {
                                for (s1 s1Var2 : a13) {
                                    nb nbVar4 = nb.f1948a;
                                    if (nb.g(s1Var2.c())) {
                                        break;
                                    }
                                }
                            }
                            arrayList5.add(obj15);
                        }
                        r4.m0(arrayList5);
                        obj13 = arrayList5;
                    }
                    List list4 = (List) obj13;
                    if (!list4.isEmpty()) {
                        r4.c0(142136526);
                        j1.x a14 = j1.w.a(j1.j.f5013c, hVar, r4, 0);
                        int hashCode4 = Long.hashCode(r4.T);
                        k2.o1 m13 = r4.m();
                        y2.r c13 = y2.a.c(r4, rVar);
                        x3.h.O.getClass();
                        x3.f fVar4 = x3.g.f9317b;
                        r4.f0();
                        if (r4.S) {
                            r4.l(fVar4);
                        } else {
                            r4.p0();
                        }
                        k2.s.D(a14, r4, x3.g.f9320f);
                        k2.s.D(m13, r4, x3.g.e);
                        k2.s.u(r4, Integer.valueOf(hashCode4), x3.g.f9321g);
                        k2.s.z(r4, x3.g.f9322h);
                        k2.s.D(c13, r4, x3.g.f9319d);
                        w5.B(e9.F1("Good books in this language", new Object[0], null, null, 28), null, null, null, r4, 0, 14);
                        r4.c0(-1938486012);
                        int i17 = 0;
                        for (Object obj16 : list4) {
                            int i18 = i17 + 1;
                            if (i17 >= 0) {
                                e9.t0((ki) obj16, str3, r4, 0, 0);
                                if (i17 < z.c.v(list4)) {
                                    r4.c0(-1049937852);
                                    e9.H0(0, r4);
                                } else {
                                    r4.c0(1811676490);
                                }
                                r4.q(false);
                                i17 = i18;
                            } else {
                                z.c.P();
                                throw null;
                            }
                        }
                        a1.a.y(r4, false, true, false);
                    } else {
                        r4.c0(111410123);
                        r4.q(false);
                    }
                } else {
                    r4.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                s1 s1Var3 = (s1) obj8;
                ag agVar2 = (ag) obj5;
                ab abVar4 = (ab) obj6;
                k2.z0 z0Var3 = (k2.z0) obj7;
                ?? r12 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$Card", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (r12.T(intValue2 & 1, z11)) {
                    of b11 = wk.b(s1Var3);
                    String str5 = b11.f1994a;
                    b8 b8Var = b8.f1465a;
                    o7 o10 = b8.o(str5);
                    j1.d0 d0Var2 = j1.u1.f5062a;
                    boolean g12 = r12.g(agVar2) | r12.g(s1Var3);
                    Object Q5 = r12.Q();
                    if (g12 || Q5 == obj4) {
                        Q5 = new z0(agVar2, s1Var3, 0);
                        r12.m0(Q5);
                    }
                    y2.r X = w5.X(d0Var2, false, null, null, null, (r8.a) Q5, r12, 15);
                    j1.h g13 = j1.j.g(14);
                    y2.i iVar = y2.c.Z;
                    j1.p1 a15 = j1.n1.a(g13, iVar, r12, 54);
                    int hashCode5 = Long.hashCode(r12.T);
                    k2.o1 m14 = r12.m();
                    y2.r c14 = y2.a.c(r12, X);
                    x3.h.O.getClass();
                    x3.f fVar5 = x3.g.f9317b;
                    r12.f0();
                    if (r12.S) {
                        r12.l(fVar5);
                    } else {
                        r12.p0();
                    }
                    x3.e eVar = x3.g.f9320f;
                    k2.s.D(a15, r12, eVar);
                    x3.e eVar2 = x3.g.e;
                    k2.s.D(m14, r12, eVar2);
                    Integer valueOf = Integer.valueOf(hashCode5);
                    x3.e eVar3 = x3.g.f9321g;
                    k2.s.u(r12, valueOf, eVar3);
                    x3.d dVar = x3.g.f9322h;
                    k2.s.z(r12, dVar);
                    x3.e eVar4 = x3.g.f9319d;
                    k2.s.D(c14, r12, eVar4);
                    w5.K(b11.e, lf.R.a(), 0.0f, r12, 0, 4);
                    y2.r a16 = j1.q1.a();
                    j1.x a17 = j1.w.a(j1.j.g(2), y2.c.f9650b0, r12, 6);
                    int hashCode6 = Long.hashCode(r12.T);
                    k2.o1 m15 = r12.m();
                    y2.r c15 = y2.a.c(r12, a16);
                    r12.f0();
                    if (r12.S) {
                        r12.l(fVar5);
                    } else {
                        r12.p0();
                    }
                    k2.s.D(a17, r12, eVar);
                    k2.s.D(m15, r12, eVar2);
                    a1.a.q(hashCode6, r12, eVar3, r12, dVar);
                    k2.s.D(c15, r12, eVar4);
                    of ofVar2 = abVar4.f1444a;
                    String b12 = ofVar2.b();
                    m4.z zVar3 = q8.f2058a;
                    w5.Q(b12, q8.j(20, q8.f2059b), 0L, null, 0, null, false, 0.0f, r12, 0, 252);
                    if (o10 != null) {
                        r12.c0(1780195334);
                        r32 = 0;
                        e9.w(o10, r12, 0);
                    } else {
                        r12.c0(1780196129);
                        y0 y0Var5 = y0.f2389a;
                        w5.i(d8.o.n0(d8.l.f0(new String[]{y0.d(b11), b11.a()}), ", ", null, null, null, 62), null, null, 0, null, r12, 0, 30);
                        r32 = 0;
                    }
                    r12.q(r32);
                    r12.q(true);
                    e9.f0(b11, r32, r12, r32, 2);
                    r12.q(true);
                    w5.r(0.0f, r12, r32, 1);
                    j1.p1 a18 = j1.n1.a(j1.j.g(10), iVar, r12, 54);
                    int hashCode7 = Long.hashCode(r12.T);
                    k2.o1 m16 = r12.m();
                    y2.r c16 = y2.a.c(r12, d0Var2);
                    r12.f0();
                    if (r12.S) {
                        r12.l(fVar5);
                    } else {
                        r12.p0();
                    }
                    k2.s.D(a18, r12, eVar);
                    k2.s.D(m16, r12, eVar2);
                    a1.a.q(hashCode7, r12, eVar3, r12, dVar);
                    k2.s.D(c16, r12, eVar4);
                    y0 y0Var6 = y0.f2389a;
                    w5.i(e9.F1("Saved now: {0}", new Object[]{d8.o.n0(d8.l.f0(new String[]{y0.d(ofVar2), ofVar2.a(), h7.h(abVar4.f1445b)}), ", ", null, null, null, 62)}, null, null, 28), j1.q1.a(), q8.e(), 0, null, r12, 0, 24);
                    nb nbVar5 = nb.f1948a;
                    if (nb.g(str5)) {
                        r12.c0(277976176);
                        String F16 = e9.F1("Delete", new Object[0], null, null, 28);
                        boolean g14 = r12.g(abVar4);
                        Object Q6 = r12.Q();
                        if (g14 || Q6 == obj4) {
                            Q6 = new a8.u(11, abVar4, z0Var3);
                            r12.m0(Q6);
                        }
                        w5.y(F16, null, true, false, null, (r8.a) Q6, r12, 384, 26);
                        z12 = false;
                    } else {
                        z12 = false;
                        r12.c0(27376838);
                    }
                    r12.q(z12);
                    r12.q(true);
                    return a0Var;
                }
                r12.W();
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                zk zkVar = (zk) obj8;
                Long l10 = (Long) obj7;
                y7.u uVar = (y7.u) obj6;
                Long l11 = (Long) obj5;
                k2.r rVar2 = (k2.r) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                s8.j.f("$this$Card", (j1.y) obj);
                if ((intValue3 & 17) != 16) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (rVar2.T(intValue3 & 1, z13)) {
                    c8.j jVar2 = new c8.j(e9.F1("First light", new Object[0], null, null, 28), zkVar.f2446d);
                    c8.j jVar3 = new c8.j(e9.F1("Sunrise", new Object[0], null, null, 28), l10);
                    if (uVar.f10210a >= 0.0d) {
                        F12 = e9.F1("Midday, sun due south", new Object[0], null, null, 28);
                    } else {
                        F12 = e9.F1("Midday, sun due north", new Object[0], null, null, 28);
                    }
                    for (c8.j jVar4 : z.c.K(jVar2, jVar3, new c8.j(F12, Long.valueOf(zkVar.f2443a)), new c8.j(e9.F1("Sunset", new Object[0], null, null, 28), l11), new c8.j(e9.F1("Last light", new Object[0], null, null, 28), zkVar.e))) {
                        String str6 = (String) jVar4.P;
                        Long l12 = (Long) jVar4.Q;
                        j1.p1 a19 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar2, 0);
                        int hashCode8 = Long.hashCode(rVar2.T);
                        k2.o1 m17 = rVar2.m();
                        y2.r c17 = y2.a.c(rVar2, rVar);
                        x3.h.O.getClass();
                        x3.f fVar6 = x3.g.f9317b;
                        rVar2.f0();
                        if (rVar2.S) {
                            rVar2.l(fVar6);
                        } else {
                            rVar2.p0();
                        }
                        k2.s.D(a19, rVar2, x3.g.f9320f);
                        k2.s.D(m17, rVar2, x3.g.e);
                        k2.s.u(rVar2, Integer.valueOf(hashCode8), x3.g.f9321g);
                        k2.s.z(rVar2, x3.g.f9322h);
                        k2.s.D(c17, rVar2, x3.g.f9319d);
                        if (1.0f <= 0.0d) {
                            k1.a.a("invalid weight; must be greater than zero");
                        }
                        j1.b1 b1Var = new j1.b1(1.0f, z17);
                        m4.z zVar4 = q8.f2058a;
                        k2.r rVar3 = rVar2;
                        w5.i(str6, b1Var, q8.c(), 0, null, rVar3, 0, 24);
                        if (l12 != null) {
                            str2 = nn.D(l12.longValue());
                        } else {
                            str2 = "--";
                        }
                        w5.Q(str2, q8.b(16, false), 0L, null, 0, null, false, 0.0f, rVar3, 0, 252);
                        rVar2 = rVar3;
                        rVar2.q(true);
                        z17 = true;
                    }
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                l1.w wVar = (l1.w) obj8;
                sh shVar = (sh) obj7;
                k2.f1 f1Var = (k2.f1) obj6;
                k2.f1 f1Var2 = (k2.f1) obj5;
                j1.v vVar = (j1.v) obj;
                k2.r rVar4 = (k2.r) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                s8.j.f("$this$BoxWithConstraints", vVar);
                if ((intValue4 & 6) == 0) {
                    if (rVar4.g(vVar)) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    intValue4 |= i10;
                }
                if ((intValue4 & 19) != 18) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (rVar4.T(intValue4 & 1, z14)) {
                    int h6 = u4.a.h(vVar.f5071b);
                    j1.d0 d0Var3 = j1.u1.f5064c;
                    boolean i19 = rVar4.i(shVar) | rVar4.e(h6);
                    Object Q7 = rVar4.Q();
                    if (i19 || Q7 == obj4) {
                        Q7 = new vb(shVar, h6, f1Var, f1Var2);
                        rVar4.m0(Q7);
                    }
                    f2.f.c(d0Var3, wVar, null, false, null, null, null, false, null, (r8.c) Q7, rVar4, 6, 508);
                    w5.i(e9.F1("{0} of {1}", new Object[]{Integer.valueOf(wVar.e.f6074b.h() + 1), Integer.valueOf(shVar.S.size())}, null, null, 28), j1.d.A(d1.n.f(c3.h.a(j1.d.z(j1.u.f5059b.e(rVar, y2.c.X), 14), r1.e.f7867a), pn.b().f1924b, f3.y.f3602b), 10, 5), q8.b(12, false), 0, null, rVar4, 0, 24);
                } else {
                    rVar4.W();
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                return d(obj, obj2, obj3);
            case 5:
                r8.e eVar5 = (r8.e) obj8;
                e1.d dVar2 = (e1.d) obj7;
                r8.f fVar7 = (r8.f) obj6;
                r8.a aVar = (r8.a) obj5;
                e1.c cVar2 = (e1.c) obj;
                k2.r rVar5 = (k2.r) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                if ((intValue5 & 6) == 0) {
                    if (rVar5.g(cVar2)) {
                        i11 = 4;
                    } else {
                        i11 = 2;
                    }
                    intValue5 |= i11;
                }
                if ((intValue5 & 19) != 18) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (rVar5.T(intValue5 & 1, z15)) {
                    String str7 = (String) eVar5.e(rVar5, 0);
                    if (a9.n.h0(str7)) {
                        i1.b.c("Label must not be blank");
                    }
                    dVar2.getClass();
                    e1.b.f3014a.l(str7, Boolean.TRUE, cVar2, fVar7, aVar, rVar5, Integer.valueOf((intValue5 << 9) & 7168));
                } else {
                    rVar5.W();
                }
                return a0Var;
            default:
                f3.q0 q0Var = (f3.q0) obj8;
                s1.q0 q0Var2 = (s1.q0) obj7;
                n4.v vVar2 = (n4.v) obj6;
                n4.p pVar = (n4.p) obj5;
                y2.r rVar6 = (y2.r) obj;
                k2.r rVar7 = (k2.r) obj2;
                ((Integer) obj3).getClass();
                rVar7.c0(-84507373);
                boolean booleanValue = ((Boolean) rVar7.k(y3.e1.f9714w)).booleanValue();
                boolean h10 = rVar7.h(booleanValue);
                Object Q8 = rVar7.Q();
                if (h10 || Q8 == obj4) {
                    Q8 = new b2.o(booleanValue);
                    rVar7.m0(Q8);
                }
                b2.o oVar = (b2.o) Q8;
                if (q0Var.f3578a == 16) {
                    z17 = false;
                }
                if (((Boolean) ((y3.r1) ((y3.n2) rVar7.k(y3.e1.f9711t))).f9784a.getValue()).booleanValue() && q0Var2.b() && i4.o0.c(vVar2.f6872b) && z17) {
                    rVar7.c0(-707487962);
                    i4.g gVar = vVar2.f6871a;
                    i4.o0 o0Var = new i4.o0(vVar2.f6872b);
                    boolean i20 = rVar7.i(oVar);
                    Object Q9 = rVar7.Q();
                    if (i20 || Q9 == obj4) {
                        Q9 = new xa(oVar, cVar, 24);
                        rVar7.m0(Q9);
                    }
                    k2.s.g(gVar, o0Var, (r8.e) Q9, rVar7);
                    boolean i21 = rVar7.i(oVar) | rVar7.i(pVar) | rVar7.g(vVar2) | rVar7.i(q0Var2) | rVar7.g(q0Var);
                    Object Q10 = rVar7.Q();
                    if (i21 || Q10 == obj4) {
                        Q10 = new b2.a(oVar, pVar, vVar2, q0Var2, q0Var);
                        rVar7.m0(Q10);
                    }
                    rVar = c3.h.e(rVar6, (r8.c) Q10);
                    z16 = false;
                    rVar7.q(false);
                } else {
                    z16 = false;
                    rVar7.c0(-705473241);
                    rVar7.q(false);
                }
                rVar7.q(z16);
                return rVar;
        }
    }

    public /* synthetic */ b1(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.P = i10;
        this.S = obj;
        this.R = obj2;
        this.T = obj3;
        this.Q = obj4;
    }

    public /* synthetic */ b1(String str, k2.z0 z0Var, ag agVar, k2.z0 z0Var2) {
        this.P = 0;
        this.S = str;
        this.R = z0Var;
        this.Q = agVar;
        this.T = z0Var2;
    }

    public /* synthetic */ b1(r8.e eVar, e1.d dVar, r8.f fVar, r8.a aVar) {
        this.P = 5;
        this.S = eVar;
        this.R = dVar;
        this.T = fVar;
        this.Q = aVar;
    }
}
