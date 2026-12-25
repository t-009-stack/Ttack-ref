package com.oxprobabillity.hardtack;

import android.graphics.Typeface;
import android.net.Uri;
import android.text.Spannable;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private final java.lang.Object d(java.lang.Object r48, java.lang.Object r49, java.lang.Object r50) {
        /*
            Method dump skipped, instructions count: 1245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e.d(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String, java.lang.Number] */
    private final Object f(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean z10;
        boolean z11;
        y2.r rVar;
        k2.r rVar2;
        int i10;
        dk dkVar = (dk) this.Q;
        d3.l lVar = (d3.l) this.R;
        k2.r rVar3 = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        y2.h hVar = y2.c.f9650b0;
        s8.j.f("$this$PageFrame", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar3.T(intValue & 1, z3)) {
            String F1 = e9.F1("Read and search the code that programs are written in. Made for programmers.", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.i(F1, null, q8.c(), 0, null, rVar3, 0, 26);
            j1.x a10 = j1.w.a(j1.j.g(10), hVar, rVar3, 6);
            int hashCode = Long.hashCode(rVar3.T);
            k2.o1 m10 = rVar3.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c10 = y2.a.c(rVar3, oVar);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(aVar);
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
            float f10 = 8;
            y2.r D = j1.d.D(w5.S(j1.u1.f(j1.u1.f5062a, 56), pn.b().f1924b, jf.f1826b), 16, 0.0f, f10, 0.0f, 10);
            j1.p1 a11 = j1.n1.a(j1.j.g(f10), y2.c.Z, rVar3, 54);
            int hashCode2 = Long.hashCode(rVar3.T);
            k2.o1 m11 = rVar3.m();
            y2.r c11 = y2.a.c(rVar3, D);
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(aVar);
            } else {
                rVar3.p0();
            }
            k2.s.D(a11, rVar3, eVar);
            k2.s.D(m11, rVar3, eVar2);
            a1.a.q(hashCode2, rVar3, eVar3, rVar3, dVar);
            k2.s.D(c11, rVar3, eVar4);
            String str = (String) dkVar.f1568a.getValue();
            String F12 = e9.F1("owner/name or GitHub link", new Object[0], null, null, 28);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            y2.r V = w5.V(new j1.b1(1.0f, true), "repo-field");
            boolean i11 = rVar3.i(lVar) | rVar3.g(dkVar);
            Object Q = rVar3.Q();
            Object obj4 = k2.m.f5607a;
            if (!i11 && Q != obj4) {
                z10 = false;
            } else {
                z10 = false;
                Q = new mc(lVar, dkVar, 0);
                rVar3.m0(Q);
            }
            r8.a aVar2 = (r8.a) ((s8.h) Q);
            boolean g5 = rVar3.g(dkVar);
            Object Q2 = rVar3.Q();
            if (g5 || Q2 == obj4) {
                Q2 = new a8.m(11, dkVar);
                rVar3.m0(Q2);
            }
            int i12 = z10;
            y2.h hVar2 = hVar;
            y2.o oVar2 = oVar;
            w5.k(str, F12, V, null, true, 0, 5, 0, 0, aVar2, (r8.c) Q2, rVar3, 102260736, 0, 168);
            if (((Boolean) dkVar.f1571d.getValue()).booleanValue()) {
                rVar3.c0(-930347716);
                w5.F(0.0f, 0L, null, rVar3, 0, 7);
                rVar2 = rVar3;
                rVar2.q(i12);
                rVar = null;
            } else {
                rVar3.c0(-930347264);
                String F13 = e9.F1("Find", new Object[i12], null, null, 28);
                if (((String) dkVar.f1568a.getValue()).length() > 0) {
                    z11 = true;
                } else {
                    z11 = i12;
                }
                boolean i13 = rVar3.i(lVar) | rVar3.g(dkVar);
                Object Q3 = rVar3.Q();
                if (i13 || Q3 == obj4) {
                    Q3 = new mc(lVar, dkVar, 1);
                    rVar3.m0(Q3);
                }
                rVar = null;
                w5.d(F13, null, 0L, 0L, true, z11, false, null, null, (r8.a) ((s8.h) Q3), rVar3, 24576, 462);
                rVar2 = rVar3;
                rVar2.q(i12);
            }
            rVar2.q(true);
            of ofVar = (of) dkVar.f1569b.getValue();
            if (ofVar == null) {
                rVar2.c0(425843226);
                rVar2.q(i12);
                i10 = 6;
            } else {
                rVar2.c0(425843227);
                i10 = 6;
                e9.i0(ofVar, rVar, rVar2, i12, 6);
                rVar2.q(i12);
            }
            String str2 = (String) dkVar.f1570c.getValue();
            if (str2 == null) {
                rVar2.c0(425874319);
            } else {
                rVar2.c0(425874320);
                k2.r rVar4 = rVar2;
                w5.Q(str2, q8.g(), pn.b().f1931j, null, 0, null, false, 0.0f, rVar4, 0, 248);
                rVar2 = rVar4;
            }
            rVar2.q(i12);
            rVar2.q(true);
            rVar2.c0(-1818639208);
            ?? r02 = rVar;
            int i14 = i12;
            for (vj vjVar : ck.f1539g) {
                y2.h hVar3 = hVar2;
                j1.x a12 = j1.w.a(j1.j.f5013c, hVar3, rVar2, i14);
                int hashCode3 = Long.hashCode(rVar2.T);
                k2.o1 m12 = rVar2.m();
                y2.o oVar3 = oVar2;
                y2.r c12 = y2.a.c(rVar2, oVar3);
                x3.h.O.getClass();
                r8.a aVar3 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(aVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a12, rVar2, x3.g.f9320f);
                k2.s.D(m12, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode3), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c12, rVar2, x3.g.f9319d);
                String str3 = vjVar.f2308a;
                List list = vjVar.f2309b;
                k2.r rVar5 = rVar2;
                w5.B(e9.F1(str3, new Object[i14], r02, r02, 28), null, null, null, rVar5, 0, 14);
                rVar2 = rVar5;
                rVar2.c0(-2082937557);
                Iterator it = list.iterator();
                int i15 = i14;
                Object obj5 = r02;
                int i16 = i14;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i17 = i15 + 1;
                    if (i15 >= 0) {
                        ck ckVar = (ck) next;
                        List list2 = ck.f1539g;
                        Iterator it2 = it;
                        e9.i0(lp.h(ckVar.f1540a, ckVar.e, ckVar.f1541b, ckVar.f1542c, ckVar.f1543d, ckVar.f1544f, null, 64), null, rVar2, 0, i10);
                        if (i15 < z.c.v(list)) {
                            rVar2.c0(-957081596);
                            e9.H0(0, rVar2);
                        } else {
                            rVar2.c0(395253130);
                        }
                        rVar2.q(false);
                        it = it2;
                        i16 = 0;
                        i15 = i17;
                        obj5 = null;
                    } else {
                        z.c.P();
                        throw null;
                    }
                }
                rVar2.q(i16);
                rVar2.q(true);
                hVar2 = hVar3;
                oVar2 = oVar3;
                r02 = obj5;
                i14 = i16;
            }
            ?? r62 = r02;
            int i18 = i14;
            rVar2.q(i18);
            String F14 = e9.F1("Each project keeps its own license. If one of these downloads breaks off, it starts over.", new Object[i18], r62, r62, 28);
            m4.z zVar2 = q8.f2058a;
            w5.i(F14, null, q8.e(), 0, null, rVar2, 0, 26);
        } else {
            rVar3.W();
        }
        return c8.a0.f1343a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        k2.r rVar;
        vk vkVar = (vk) this.Q;
        ag agVar = (ag) this.R;
        k2.r rVar2 = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$PageFrame", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(intValue & 1, z3)) {
            uk.f2252a.getClass();
            String g5 = uk.g();
            p1 p1Var = p1.f2026a;
            boolean g10 = rVar2.g(p1.d().f1806c) | rVar2.g(vkVar) | rVar2.g(g5);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (g10 || Q == fVar) {
                Q = vkVar.a(g5);
                rVar2.m0(Q);
            }
            c8.j jVar = (c8.j) Q;
            List list = (List) jVar.P;
            List list2 = (List) jVar.Q;
            boolean isEmpty = list.isEmpty();
            y2.o oVar = y2.o.f9663a;
            if (!isEmpty) {
                rVar2.c0(137039461);
                j1.d.g(rVar2, j1.u1.f(oVar, 12));
            } else {
                rVar2.c0(-46715173);
            }
            rVar2.q(false);
            rVar2.c0(137040658);
            int i11 = 0;
            for (Object obj4 : list) {
                int i12 = i11 + 1;
                if (i11 >= 0) {
                    e9.t0((ki) obj4, null, rVar2, 0, 2);
                    if (i11 < z.c.v(list)) {
                        rVar2.c0(357676317);
                        e9.H0(0, rVar2);
                    } else {
                        rVar2.c0(-1796924527);
                    }
                    rVar2.q(false);
                    i11 = i12;
                } else {
                    z.c.P();
                    throw null;
                }
            }
            rVar2.q(false);
            if (!list2.isEmpty()) {
                rVar2.c0(-46594459);
                if (!list.isEmpty()) {
                    rVar2.c0(137044901);
                    j1.d.g(rVar2, j1.u1.f(oVar, 20));
                } else {
                    rVar2.c0(-46546533);
                }
                rVar2.q(false);
                rVar = rVar2;
                i10 = 20;
                w5.B(e9.F1("Only in English", new Object[0], null, null, 28), null, null, null, rVar, 0, 14);
                int i13 = 0;
                for (Object obj5 : list2) {
                    int i14 = i13 + 1;
                    if (i13 >= 0) {
                        e9.t0((ki) obj5, null, rVar, 0, 2);
                        if (i13 < z.c.v(list2)) {
                            rVar.c0(1037281035);
                            e9.H0(0, rVar);
                        } else {
                            rVar.c0(2090952547);
                        }
                        rVar.q(false);
                        i13 = i14;
                    } else {
                        z.c.P();
                        throw null;
                    }
                }
            } else {
                i10 = 20;
                rVar = rVar2;
                rVar.c0(-46419557);
            }
            rVar.q(false);
            h1 b10 = vkVar.b();
            if (b10 == null) {
                rVar.c0(-46397145);
            } else {
                rVar.c0(-46397144);
                j1.d.g(rVar, j1.u1.f(oVar, i10));
                k2.r rVar3 = rVar;
                w5.f(b10, null, false, rVar3, 0, 6);
                rVar = rVar3;
            }
            rVar.q(false);
            if (vkVar.f2310a.equals("developers")) {
                rVar.c0(-46305074);
                j1.d.g(rVar, j1.u1.f(oVar, i10));
                String F1 = e9.F1("Program code from GitHub", new Object[0], null, null, 28);
                boolean g11 = rVar.g(agVar);
                Object Q2 = rVar.Q();
                if (g11 || Q2 == fVar) {
                    Q2 = new s(agVar, 28);
                    rVar.m0(Q2);
                }
                k2.r rVar4 = rVar;
                w5.y(F1, "chevron.left.forwardslash.chevron.right", false, false, null, (r8.a) Q2, rVar4, 48, 28);
                rVar = rVar4;
            } else {
                rVar.c0(-46169573);
            }
            rVar.q(false);
        } else {
            rVar2.W();
        }
        return c8.a0.f1343a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        boolean z3;
        String str;
        boolean z10;
        y7.g gVar = (y7.g) this.Q;
        r8.a aVar = (r8.a) this.R;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Sheet", (j1.y) obj);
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
                Q2 = k2.s.x(null);
                rVar.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            y2.o oVar = y2.o.f9663a;
            y2.r w10 = j1.d.w(j1.d.D(j1.d.B(oVar, 22, 0.0f, 2), 0.0f, 0.0f, 0.0f, 26, 7));
            j1.x a10 = j1.w.a(j1.j.g(18), y2.c.f9650b0, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, w10);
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
            k2.s.D(c10, rVar, x3.g.f9319d);
            String str2 = gVar.f10011b;
            m4.z zVar = q8.f2058a;
            w5.Q(str2, q8.j(30, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            y7.r rVar2 = gVar.f10012c;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = new x(z0Var, 24);
                rVar.m0(Q3);
            }
            e9.s0(rVar2, false, (r8.c) Q3, rVar, 432, 0);
            String str3 = (String) z0Var2.getValue();
            if (str3 == null) {
                rVar.c0(313791191);
            } else {
                rVar.c0(313791192);
                w5.Q(str3, q8.e(), pn.b().f1931j, null, 0, null, false, 0.0f, rVar, 0, 248);
            }
            rVar.q(false);
            y7.o1 o1Var = (y7.o1) z0Var.getValue();
            if (o1Var == null || (str = e9.F1("Download {0}", new Object[]{h7.h(o1Var.f10127g)}, null, null, 28)) == null) {
                str = "Pack";
            }
            String str4 = str;
            if (((y7.o1) z0Var.getValue()) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            y2.r V = w5.V(oVar, "pack-photos");
            boolean i10 = rVar.i(gVar) | rVar.g(aVar);
            Object Q4 = rVar.Q();
            if (i10 || Q4 == fVar) {
                a8.r rVar3 = new a8.r(gVar, aVar, z0Var, z0Var2, 4);
                rVar.m0(rVar3);
                Q4 = rVar3;
            }
            w5.d(str4, null, 0L, 0L, false, z10, false, null, V, (r8.a) Q4, rVar, 0, 222);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0327, code lost:
    
        if (r5 == r4) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object m(java.lang.Object r37, java.lang.Object r38, java.lang.Object r39) {
        /*
            Method dump skipped, instructions count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e.m(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x034b, code lost:
    
        if (r6 == r4) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object n(java.lang.Object r36, java.lang.Object r37, java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e.n(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        boolean z3;
        final Uri uri = (Uri) this.Q;
        final gj gjVar = (gj) this.R;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Sheet", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            y2.r D = j1.d.D(j1.d.B(y2.o.f9663a, jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24, 7);
            j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9650b0, rVar, 6);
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
            w5.Q(e9.F1("This link needs the internet", new Object[0], null, null, 28), q8.j(26, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            String uri2 = uri.toString();
            s8.j.e("toString(...)", uri2);
            w5.i(uri2, null, null, 4, null, rVar, 3072, 22);
            String F1 = e9.F1("Open in the browser", new Object[0], null, null, 28);
            boolean i10 = rVar.i(gjVar) | rVar.i(uri);
            Object Q = rVar.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (i10 || Q == fVar2) {
                final int i11 = 0;
                Q = new r8.a() { // from class: com.oxprobabillity.hardtack.lj
                    @Override // r8.a
                    public final Object a() {
                        switch (i11) {
                            case 0:
                                gjVar.X.setValue(null);
                                String uri3 = uri.toString();
                                s8.j.e("toString(...)", uri3);
                                p.j(uri3);
                                break;
                            default:
                                gjVar.X.setValue(null);
                                String uri4 = uri.toString();
                                s8.j.e("toString(...)", uri4);
                                p.f(uri4);
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q);
            }
            w5.d(F1, null, 0L, 0L, false, false, false, null, null, (r8.a) Q, rVar, 0, 510);
            String F12 = e9.F1("Copy link", new Object[0], null, null, 28);
            boolean i12 = rVar.i(gjVar) | rVar.i(uri);
            Object Q2 = rVar.Q();
            if (i12 || Q2 == fVar2) {
                final int i13 = 1;
                Q2 = new r8.a() { // from class: com.oxprobabillity.hardtack.lj
                    @Override // r8.a
                    public final Object a() {
                        switch (i13) {
                            case 0:
                                gjVar.X.setValue(null);
                                String uri3 = uri.toString();
                                s8.j.e("toString(...)", uri3);
                                p.j(uri3);
                                break;
                            default:
                                gjVar.X.setValue(null);
                                String uri4 = uri.toString();
                                s8.j.e("toString(...)", uri4);
                                p.f(uri4);
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q2);
            }
            w5.y(F12, null, false, false, null, (r8.a) Q2, rVar, 0, 30);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        File file = (File) this.Q;
        String str = (String) this.R;
        r8.a aVar = (r8.a) obj;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("close", aVar);
        if ((intValue & 6) == 0) {
            if (rVar.i(aVar)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            intValue |= i10;
        }
        boolean z10 = false;
        if ((intValue & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            k2.v2 v2Var = w5.f2323a;
            if ((intValue & 14) == 4) {
                z10 = true;
            }
            Object Q = rVar.Q();
            if (z10 || Q == k2.m.f5607a) {
                Q = new n2(1, aVar);
                rVar.m0(Q);
            }
            k2.s.a(v2Var.a(new ag((r8.c) Q, aVar)), s2.i.c(1926421943, new a8.t(19, file, str), rVar), rVar, 56);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        Iterable iterable;
        List<pl> e02;
        boolean z10;
        hl hlVar = (hl) this.Q;
        r8.a aVar = (r8.a) this.R;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Sheet", (j1.y) obj);
        int i11 = 0;
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(BuildConfig.FLAVOR);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            il e = hlVar.e();
            if (e != null) {
                y2.r B = j1.d.B(j1.u1.c(j1.u1.f5062a, 0.92f), jf.f1825a, 0.0f, 2);
                j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9650b0, rVar, 6);
                int hashCode = Long.hashCode(rVar.T);
                k2.o1 m10 = rVar.m();
                y2.r c10 = y2.a.c(rVar, B);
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
                k2.s.D(c10, rVar, x3.g.f9319d);
                String F1 = e9.F1("Find in the sky", new Object[0], null, null, 28);
                m4.z zVar = q8.f2058a;
                w5.Q(F1, q8.j(28, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
                String str = (String) z0Var.getValue();
                String F12 = e9.F1("Star, planet or constellation", new Object[0], null, null, 28);
                Object Q2 = rVar.Q();
                if (Q2 == fVar) {
                    Q2 = new nj(z0Var, 1);
                    rVar.m0(Q2);
                }
                w5.z(str, F12, null, "sky-search", null, (r8.c) Q2, rVar, 199680, 20);
                boolean g5 = rVar.g((String) z0Var.getValue()) | rVar.g(e);
                Object Q3 = rVar.Q();
                if (g5 || Q3 == fVar) {
                    if (a9.n.h0((String) z0Var.getValue())) {
                        e02 = (List) cl.f1545a.getValue();
                        i10 = 0;
                    } else {
                        c8.o oVar = cl.f1545a;
                        String str2 = (String) z0Var.getValue();
                        s8.j.f("text", str2);
                        String f10 = h7.f(a9.n.y0(str2).toString());
                        List K = z.c.K(ll.f1909a, nl.f1960a);
                        k8.b bVar = wi.Z;
                        ArrayList arrayList = new ArrayList(d8.p.T(bVar, 10));
                        Iterator it = bVar.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new ol((wi) it.next()));
                        }
                        ArrayList v0 = d8.o.v0(K, arrayList);
                        c8.o oVar2 = xm.f2380i;
                        List z02 = d8.o.z0(e9.l1().e.keySet());
                        ArrayList arrayList2 = new ArrayList(d8.p.T(z02, 10));
                        Iterator it2 = z02.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new ml(((Number) it2.next()).intValue()));
                        }
                        ArrayList v02 = d8.o.v0(v0, arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        int size = v02.size();
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj4 = v02.get(i12);
                            i12++;
                            pl plVar = (pl) obj4;
                            if (!cl.a(f10, plVar.getName())) {
                                if (plVar instanceof ml) {
                                    c8.o oVar3 = xm.f2380i;
                                    String str3 = (String) e9.l1().e.get(Integer.valueOf(((ml) plVar).f1940a));
                                    if (str3 == null) {
                                        str3 = BuildConfig.FLAVOR;
                                    }
                                    if (!a9.n.V(h7.f(str3), f10, false)) {
                                    }
                                }
                            }
                            arrayList3.add(obj4);
                        }
                        c8.o oVar4 = xm.f2380i;
                        x8.d u10 = z.c.u(e9.l1().f2387g);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it3 = u10.iterator();
                        while (true) {
                            x8.c cVar = (x8.c) it3;
                            if (!cVar.R) {
                                break;
                            }
                            Object next = cVar.next();
                            int intValue2 = ((Number) next).intValue();
                            c8.o oVar5 = xm.f2380i;
                            vm vmVar = (vm) e9.l1().f2387g.get(intValue2);
                            String a11 = vmVar.a();
                            String str4 = vmVar.f2315b;
                            if (cl.a(f10, a11) || cl.a(f10, e9.F1(str4, new Object[i11], "sky", null, 24)) || cl.a(f10, vmVar.f2314a) || cl.a(f10, str4)) {
                                arrayList4.add(next);
                            }
                            i11 = 0;
                        }
                        ArrayList arrayList5 = new ArrayList(d8.p.T(arrayList4, 10));
                        int size2 = arrayList4.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            Object obj5 = arrayList4.get(i13);
                            i13++;
                            arrayList5.add(new kl(((Number) obj5).intValue()));
                        }
                        ArrayList v03 = d8.o.v0(arrayList3, arrayList5);
                        if (f10.length() > 3) {
                            i10 = 0;
                            if (cl.a(f10, e9.F1("north star", new Object[0], null, null, 28))) {
                                c8.o oVar6 = xm.f2380i;
                                iterable = z.c.J(new ml(((Number) d8.c0.E("Polaris", e9.l1().f2386f)).intValue()));
                                e02 = d8.o.e0(d8.o.v0(v03, iterable));
                            }
                        } else {
                            i10 = 0;
                        }
                        iterable = d8.v.P;
                        e02 = d8.o.e0(d8.o.v0(v03, iterable));
                    }
                    ArrayList arrayList6 = new ArrayList(d8.p.T(e02, 10));
                    for (pl plVar2 : e02) {
                        arrayList6.add(new c8.j(plVar2, plVar2.b(e)));
                    }
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    int size3 = arrayList6.size();
                    while (i10 < size3) {
                        Object obj6 = arrayList6.get(i10);
                        i10++;
                        if (((cp) ((c8.j) obj6).Q).f1548c > 0.0d) {
                            arrayList7.add(obj6);
                        } else {
                            arrayList8.add(obj6);
                        }
                    }
                    Q3 = new c8.j(arrayList7, arrayList8);
                    rVar.m0(Q3);
                }
                c8.j jVar = (c8.j) Q3;
                List list = (List) jVar.P;
                List list2 = (List) jVar.Q;
                j1.j1 f11 = j1.d.f(0.0f, 0.0f, 0.0f, 32, 7);
                boolean i14 = rVar.i(list) | rVar.i(list2) | rVar.g(aVar) | rVar.g(hlVar) | rVar.i(e);
                Object Q4 = rVar.Q();
                if (!i14 && Q4 != fVar) {
                    z10 = true;
                } else {
                    z10 = true;
                    b2.a aVar2 = new b2.a(list, list2, aVar, hlVar, e, 4);
                    rVar.m0(aVar2);
                    Q4 = aVar2;
                }
                f2.f.c(null, null, f11, false, null, null, null, false, null, (r8.c) Q4, rVar, 384, 507);
                rVar.q(z10);
            }
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x06d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object r(java.lang.Object r40, java.lang.Object r41, java.lang.Object r42) {
        /*
            Method dump skipped, instructions count: 1837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e.r(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        boolean z3;
        y2.r a10;
        String str;
        long j7;
        String F1;
        int i10;
        k2.u2 u2Var = (k2.u2) this.Q;
        k2.z0 z0Var = (k2.z0) this.R;
        j1.y yVar = (j1.y) obj;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$SceneCard", yVar);
        if ((intValue & 6) == 0) {
            if (rVar.g(yVar)) {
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
            a10 = yVar.a(true);
            j1.d0 d0Var = j1.u1.f5062a;
            y2.r e = a10.e(d0Var);
            v3.n0 d10 = j1.q.d(y2.c.W, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, e);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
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
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            nn.c(((Number) u2Var.getValue()).floatValue(), rVar, 0);
            nn.i(((Number) u2Var.getValue()).floatValue(), ((Boolean) z0Var.getValue()).booleanValue(), rVar, 0);
            rVar.q(true);
            f4.j jVar = new f4.j(2);
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new zn(z0Var, 2);
                rVar.m0(Q);
            }
            float f10 = 12;
            y2.r A = j1.d.A(j1.u1.h(d1.n.f(w5.V(w5.X(d0Var, false, null, jVar, null, (r8.a) Q, rVar, 11), "tour-blackout"), pn.b().f1925c, f3.y.f3602b), 64, 0.0f, 2), 18, f10);
            j1.p1 a11 = j1.n1.a(j1.j.g(f10), y2.c.Z, rVar, 54);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, A);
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
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                str = "wifi.slash";
            } else {
                str = "wifi";
            }
            String str2 = str;
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                j7 = pn.b().f1931j;
            } else {
                j7 = pn.b().f1933l;
            }
            w5.J(str2, j7, 25, null, null, rVar, 384, 24);
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                F1 = e9.F1("No power, no internet", new Object[0], null, null, 28);
            } else {
                F1 = e9.F1("Power and internet are on", new Object[0], null, null, 28);
            }
            String str3 = F1;
            i4.p0 j9 = q8.j(20, q8.f2059b);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            w5.Q(str3, j9, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar, 0, 244);
            boolean z10 = !((Boolean) z0Var.getValue()).booleanValue();
            long j10 = pn.b().f1933l;
            long j11 = pn.b().f1923a;
            long j12 = f3.s.f3585f;
            long c12 = h2.l0.c(j2.x.f5432q, rVar);
            long c13 = h2.l0.c(j2.x.f5440y, rVar);
            long c14 = h2.l0.c(j2.x.B, rVar);
            long c15 = h2.l0.c(j2.x.f5439x, rVar);
            long c16 = h2.l0.c(j2.x.A, rVar);
            long b10 = f3.s.b(j2.x.f5418b, h2.l0.c(j2.x.f5417a, rVar));
            k2.v2 v2Var = h2.l0.f4279a;
            long k10 = f3.y.k(b10, ((h2.k0) rVar.k(v2Var)).f4219p);
            long c17 = h2.l0.c(j2.x.e, rVar);
            float f11 = j2.x.f5421f;
            h2.v6.a(z10, null, null, false, new h2.s6(j11, j10, j12, c12, c13, c14, c15, c16, k10, f3.y.k(f3.s.b(f11, c17), ((h2.k0) rVar.k(v2Var)).f4219p), j12, f3.y.k(f3.s.b(j2.x.f5420d, h2.l0.c(j2.x.f5419c, rVar)), ((h2.k0) rVar.k(v2Var)).f4219p), f3.y.k(f3.s.b(j2.x.f5423h, h2.l0.c(j2.x.f5422g, rVar)), ((h2.k0) rVar.k(v2Var)).f4219p), f3.y.k(f3.s.b(f11, h2.l0.c(j2.x.f5426k, rVar)), ((h2.k0) rVar.k(v2Var)).f4219p), f3.y.k(f3.s.b(f11, h2.l0.c(j2.x.f5427l, rVar)), ((h2.k0) rVar.k(v2Var)).f4219p), f3.y.k(f3.s.b(j2.x.f5425j, h2.l0.c(j2.x.f5424i, rVar)), ((h2.k0) rVar.k(v2Var)).f4219p)), rVar, 48, 92);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        boolean z3;
        y2.r a10;
        boolean z10;
        long j7;
        sn snVar;
        sn snVar2;
        long j9;
        int i10;
        k2.z0 z0Var = (k2.z0) this.Q;
        b1.d dVar = (b1.d) this.R;
        j1.y yVar = (j1.y) obj;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$SceneCard", yVar);
        if ((intValue & 6) == 0) {
            if (rVar.g(yVar)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            intValue |= i10;
        }
        boolean z11 = true;
        if ((intValue & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            sn snVar3 = (sn) z0Var.getValue();
            a10 = yVar.a(true);
            y2.r V = w5.V(a10.e(j1.u1.f5062a), "tour-tool");
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new cm(7);
                rVar.m0(Q);
            }
            a1.p.b(snVar3, V, (r8.c) Q, null, "tool", null, x5.Z, rVar, 1597824, 40);
            k2.r rVar2 = rVar;
            long j10 = pn.b().f1925c;
            y2.o oVar = y2.o.f9663a;
            f3.k0 k0Var = f3.y.f3602b;
            y2.r z12 = j1.d.z(d1.n.f(oVar, j10, k0Var), 10);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, z12);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            rVar2.c0(-1967283938);
            char c11 = 7;
            Iterator it = d8.o.b0(sn.f2198r0, 7).iterator();
            int i11 = 0;
            while (it.hasNext()) {
                int i12 = i11 + 1;
                List list = (List) it.next();
                j1.p1 a12 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar2, 0);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c12 = y2.a.c(rVar2, oVar);
                x3.h.O.getClass();
                x3.f fVar3 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a12, rVar2, x3.g.f9320f);
                k2.s.D(m11, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode2), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c12, rVar2, x3.g.f9319d);
                rVar2.c0(-1228126219);
                int i13 = 0;
                for (Object obj4 : list) {
                    int i14 = i13 + 1;
                    if (i13 >= 0) {
                        sn snVar4 = (sn) obj4;
                        if (snVar4 == ((sn) z0Var.getValue())) {
                            z10 = z11;
                        } else {
                            z10 = false;
                        }
                        mh b10 = pn.b();
                        if (z10) {
                            j7 = b10.f1928g;
                        } else {
                            j7 = b10.f1924b;
                        }
                        boolean z13 = z10;
                        k2.u2 a13 = a1.m1.a(j7, null, "fill", rVar2, 384, 10);
                        float k10 = f2.e.k((((Number) dVar.d()).floatValue() - (((i11 * 7) + i13) * 0.025f)) / 0.4f, 0.0f, 1.0f);
                        float f10 = (0.6f * k10) + 0.4f;
                        y2.r T = w5.T(c3.h.h(j1.q1.a(), f10, f10), k10);
                        f4.j jVar = new f4.j(0);
                        boolean e = rVar2.e(snVar4.ordinal());
                        Object Q2 = rVar2.Q();
                        if (!e && Q2 != fVar) {
                            snVar = snVar4;
                        } else {
                            snVar = snVar4;
                            Q2 = new zl(4, snVar, z0Var);
                            rVar2.m0(Q2);
                        }
                        char c13 = c11;
                        sn snVar5 = snVar;
                        k2.r rVar3 = rVar2;
                        y2.r X = w5.X(T, false, null, jVar, null, (r8.a) Q2, rVar3, 11);
                        boolean e10 = rVar3.e(snVar5.ordinal()) | rVar3.h(z13);
                        Object Q3 = rVar3.Q();
                        if (!e10 && Q3 != fVar) {
                            snVar2 = snVar5;
                        } else {
                            snVar2 = snVar5;
                            Q3 = new c.d(snVar2, z13, 6);
                            rVar3.m0(Q3);
                        }
                        y2.r f11 = d1.n.f(c3.h.a(j1.u1.f(j1.d.z(f4.p.b(X, false, (r8.c) Q3), 3), 42), r1.e.a(12)), ((f3.s) a13.getValue()).f3588a, k0Var);
                        v3.n0 d10 = j1.q.d(y2.c.T, false);
                        int hashCode3 = Long.hashCode(rVar3.T);
                        k2.o1 m12 = rVar3.m();
                        y2.r c14 = y2.a.c(rVar3, f11);
                        x3.h.O.getClass();
                        x3.f fVar4 = x3.g.f9317b;
                        rVar3.f0();
                        if (rVar3.S) {
                            rVar3.l(fVar4);
                        } else {
                            rVar3.p0();
                        }
                        k2.s.D(d10, rVar3, x3.g.f9320f);
                        k2.s.D(m12, rVar3, x3.g.e);
                        k2.s.u(rVar3, Integer.valueOf(hashCode3), x3.g.f9321g);
                        k2.s.z(rVar3, x3.g.f9322h);
                        k2.s.D(c14, rVar3, x3.g.f9319d);
                        String str = snVar2.R;
                        mh b11 = pn.b();
                        if (z13) {
                            j9 = b11.f1929h;
                        } else {
                            j9 = b11.e;
                        }
                        w5.J(str, j9, 20, null, null, rVar3, 384, 24);
                        rVar2 = rVar3;
                        rVar2.q(true);
                        k0Var = k0Var;
                        c11 = c13;
                        i13 = i14;
                        z11 = true;
                    } else {
                        z.c.P();
                        throw null;
                    }
                }
                char c15 = c11;
                f3.k0 k0Var2 = k0Var;
                rVar2.q(false);
                rVar2.c0(-1228107627);
                int size = 7 - list.size();
                for (int i15 = 0; i15 < size; i15++) {
                    j1.d.g(rVar2, j1.q1.a());
                }
                rVar2.q(false);
                rVar2.q(true);
                k0Var = k0Var2;
                i11 = i12;
                c11 = c15;
                z11 = true;
            }
            rVar2.q(false);
            rVar2.q(z11);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        r8.a aVar = (r8.a) this.Q;
        r8.c cVar = (r8.c) this.R;
        k2.r rVar = (k2.r) obj2;
        ((Integer) obj3).getClass();
        rVar.c0(759876635);
        Object Q = rVar.Q();
        k2.f fVar = k2.m.f5607a;
        if (Q == fVar) {
            Q = k2.s.q(aVar);
            rVar.m0(Q);
        }
        k2.u2 u2Var = (k2.u2) Q;
        Object Q2 = rVar.Q();
        if (Q2 == fVar) {
            Q2 = new b1.d(new e3.b(((e3.b) u2Var.getValue()).f3041a), d2.x0.f2797b, new e3.b(d2.x0.f2798c), 8);
            rVar.m0(Q2);
        }
        b1.d dVar = (b1.d) Q2;
        boolean i10 = rVar.i(dVar);
        Object Q3 = rVar.Q();
        if (i10 || Q3 == fVar) {
            Q3 = new a1.e0(u2Var, dVar, (h8.c) null, 11);
            rVar.m0(Q3);
        }
        k2.s.h(c8.a0.f1343a, rVar, (r8.e) Q3);
        b1.n nVar = dVar.f569c;
        boolean g5 = rVar.g(nVar);
        Object Q4 = rVar.Q();
        if (g5 || Q4 == fVar) {
            Q4 = new d2.v0(nVar, 0);
            rVar.m0(Q4);
        }
        y2.r rVar2 = (y2.r) cVar.g((r8.a) Q4);
        rVar.q(false);
        return rVar2;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        boolean z3;
        r8.c cVar = (r8.c) this.Q;
        e1.c cVar2 = (e1.c) this.R;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new e1.d();
                rVar.m0(Q);
            }
            e1.d dVar = (e1.d) Q;
            dVar.f3020a.clear();
            cVar.g(dVar);
            dVar.a(cVar2, rVar, 0);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        float n9;
        o1.b bVar = (o1.b) this.Q;
        u4.m mVar = (u4.m) this.R;
        float floatValue = ((Float) obj).floatValue();
        float floatValue2 = ((Float) obj2).floatValue();
        float floatValue3 = ((Float) obj3).floatValue();
        boolean x10 = f2.d.x(bVar, floatValue);
        char c10 = 0;
        if (bVar.l().e != f1.n1.P && mVar != u4.m.P) {
            x10 = !x10;
        }
        int i10 = bVar.l().f7013b;
        if (i10 == 0) {
            n9 = 0.0f;
        } else {
            n9 = f2.d.n(bVar) / i10;
        }
        float f10 = n9 - ((int) n9);
        if (Math.abs(floatValue) >= bVar.f6959q.z(g1.j.f3783a)) {
            if (floatValue > 0.0f) {
                c10 = 1;
            } else {
                c10 = 2;
            }
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    floatValue2 = 0.0f;
                }
            }
        } else {
            floatValue2 = Math.abs(f10) > 0.5f ? floatValue3 : floatValue3;
        }
        return Float.valueOf(floatValue2);
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        int i10;
        int i11;
        Typeface typeface;
        Spannable spannable = (Spannable) this.Q;
        d2.y0 y0Var = (d2.y0) this.R;
        i4.g0 g0Var = (i4.g0) obj;
        int intValue = ((Integer) obj2).intValue();
        int intValue2 = ((Integer) obj3).intValue();
        m4.p pVar = g0Var.f4729f;
        m4.z zVar = g0Var.f4727c;
        if (zVar == null) {
            zVar = m4.z.T;
        }
        m4.v vVar = g0Var.f4728d;
        if (vVar != null) {
            i10 = vVar.f6596a;
        } else {
            i10 = 0;
        }
        m4.w wVar = g0Var.e;
        if (wVar != null) {
            i11 = wVar.f6597a;
        } else {
            i11 = 65535;
        }
        q4.c cVar = (q4.c) y0Var.Q;
        m4.k0 b10 = ((m4.q) cVar.e).b(pVar, zVar, i10, i11);
        if (!(b10 instanceof m4.j0)) {
            a8.u0 u0Var = new a8.u0(b10, cVar.f7666j);
            cVar.f7666j = u0Var;
            Object obj4 = u0Var.S;
            s8.j.d("null cannot be cast to non-null type android.graphics.Typeface", obj4);
            typeface = (Typeface) obj4;
        } else {
            Object obj5 = ((m4.j0) b10).P;
            s8.j.d("null cannot be cast to non-null type android.graphics.Typeface", obj5);
            typeface = (Typeface) obj5;
        }
        spannable.setSpan(new l4.b(1, typeface), intValue, intValue2, 33);
        return c8.a0.f1343a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ca, code lost:
    
        if (r0 == null) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0bff  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0c0a  */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v53 */
    @Override // r8.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.Object r39, java.lang.Object r40, java.lang.Object r41) {
        /*
            Method dump skipped, instructions count: 3594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e.c(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
