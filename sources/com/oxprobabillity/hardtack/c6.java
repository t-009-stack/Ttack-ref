package com.oxprobabillity.hardtack;

import android.location.Location;
import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c6 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ c6(Object obj, Object obj2, Object obj3, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x047b  */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object d(java.lang.Object r46, java.lang.Object r47, java.lang.Object r48) {
        /*
            Method dump skipped, instructions count: 1397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.c6.d(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0366, code lost:
    
        if (r6 == r5) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r35, java.lang.Object r36, java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 1564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.c6.f(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        boolean z3;
        gj gjVar = (gj) this.Q;
        k2.z0 z0Var = (k2.z0) this.R;
        k2.z0 z0Var2 = (k2.z0) this.S;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Bar", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            String F1 = e9.F1("Search this book", new Object[0], null, null, 28);
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new lg(z0Var, 10);
                rVar.m0(Q);
            }
            w5.n("magnifyingglass", F1, 0L, 0.0f, 0L, false, 0.0f, null, (r8.a) Q, rVar, 100663302, 252);
            String F12 = e9.F1("More", new Object[0], null, null, 28);
            String F13 = e9.F1("Find on this page", new Object[0], null, null, 28);
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = new lg(z0Var2, 11);
                rVar.m0(Q2);
            }
            b bVar = new b(F13, "doc.text.magnifyingglass", false, (r8.a) Q2, 12);
            String F14 = e9.F1("Random page", new Object[0], null, null, 28);
            boolean i10 = rVar.i(gjVar);
            Object Q3 = rVar.Q();
            if (i10 || Q3 == fVar) {
                Q3 = new ij(gjVar, 3);
                rVar.m0(Q3);
            }
            b bVar2 = new b(F14, "shuffle", false, (r8.a) Q3, 12);
            String F15 = e9.F1("Smaller text", new Object[0], null, null, 28);
            boolean i11 = rVar.i(gjVar);
            Object Q4 = rVar.Q();
            if (i11 || Q4 == fVar) {
                Q4 = new ij(gjVar, 4);
                rVar.m0(Q4);
            }
            b bVar3 = new b(F15, "textformat.size.smaller", false, (r8.a) Q4, 12);
            String F16 = e9.F1("Larger text", new Object[0], null, null, 28);
            boolean i12 = rVar.i(gjVar);
            Object Q5 = rVar.Q();
            if (i12 || Q5 == fVar) {
                Q5 = new ij(gjVar, 5);
                rVar.m0(Q5);
            }
            b bVar4 = new b(F16, "textformat.size.larger", false, (r8.a) Q5, 12);
            String F17 = e9.F1("Print or save as PDF", new Object[0], null, null, 28);
            boolean i13 = rVar.i(gjVar);
            Object Q6 = rVar.Q();
            if (i13 || Q6 == fVar) {
                Q6 = new ij(gjVar, 6);
                rVar.m0(Q6);
            }
            w5.u(F12, null, z.c.K(bVar, bVar2, bVar3, bVar4, new b(F17, "printer", false, (r8.a) Q6, 12)), rVar, 0);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v15 */
    private final Object k(Object obj, Object obj2, Object obj3) {
        boolean z3;
        ?? r72;
        String F1;
        boolean z10;
        boolean g5;
        Object Q;
        of ofVar;
        String str = (String) this.Q;
        r8.c cVar = (r8.c) this.R;
        r8.a aVar = (r8.a) this.S;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Sheet", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean T = rVar.T(intValue & 1, z3);
        c8.a0 a0Var = c8.a0.f1343a;
        if (T) {
            Object Q2 = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q2 == fVar) {
                Q2 = k2.s.x(BuildConfig.FLAVOR);
                rVar.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            Object Q3 = rVar.Q();
            h8.c cVar2 = null;
            if (Q3 == fVar) {
                Q3 = k2.s.x(null);
                rVar.m0(Q3);
            }
            k2.z0 z0Var2 = (k2.z0) Q3;
            Object Q4 = rVar.Q();
            if (Q4 == fVar) {
                Q4 = new d3.v();
                rVar.m0(Q4);
            }
            d3.v vVar = (d3.v) Q4;
            Object Q5 = rVar.Q();
            if (Q5 == fVar) {
                Q5 = new b2.c(vVar, cVar2, 12);
                rVar.m0(Q5);
            }
            k2.s.h(a0Var, rVar, (r8.e) Q5);
            String str2 = (String) z0Var.getValue();
            boolean g10 = rVar.g(str);
            Object Q6 = rVar.Q();
            if (g10 || Q6 == fVar) {
                b2.e eVar = new b2.e(str, z0Var, z0Var2, cVar2, 2);
                rVar.m0(eVar);
                Q6 = eVar;
            }
            k2.s.h(str2, rVar, (r8.e) Q6);
            y2.r B = j1.d.B(j1.u1.c(j1.u1.f5062a, 0.92f), jf.f1825a, 0.0f, 2);
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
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
            String str3 = (String) z0Var.getValue();
            nb nbVar = nb.f1948a;
            ab j7 = nb.j(str);
            if (j7 != null && (ofVar = j7.f1444a) != null && (F1 = ofVar.b()) != null) {
                r72 = 0;
            } else {
                r72 = 0;
                F1 = e9.F1("this book", new Object[0], null, null, 28);
            }
            String F12 = e9.F1("Search {0}", new Object[]{F1}, r72, r72, 28);
            y2.r j9 = d3.d.j(y2.o.f9663a, vVar);
            Object Q7 = rVar.Q();
            if (Q7 == fVar) {
                Q7 = new nj(z0Var, 0);
                rVar.m0(Q7);
            }
            ?? r16 = r72;
            w5.z(str3, F12, j9, "book-search", null, (r8.c) Q7, rVar, 199680, 16);
            List list = (List) z0Var2.getValue();
            if (list != null) {
                z10 = true;
                if (list.isEmpty()) {
                    rVar.c0(1983561798);
                    w5.j("magnifyingglass", e9.F1("Nothing found", new Object[0], r16, r16, 28), e9.F1("Try fewer or simpler words.", new Object[0], r16, r16, 28), null, null, rVar, 6, 56);
                    rVar.q(false);
                    j1.d0 d0Var = j1.u1.f5064c;
                    g5 = rVar.g(cVar) | rVar.g(aVar);
                    Q = rVar.Q();
                    if (!g5 || Q == fVar) {
                        Q = new q2(z0Var2, cVar, aVar, 3);
                        rVar.m0(Q);
                    }
                    f2.f.c(d0Var, null, null, false, null, null, null, false, null, (r8.c) Q, rVar, 6, 510);
                    rVar.q(z10);
                    return a0Var;
                }
            } else {
                z10 = true;
            }
            rVar.c0(1360954320);
            rVar.q(false);
            j1.d0 d0Var2 = j1.u1.f5064c;
            g5 = rVar.g(cVar) | rVar.g(aVar);
            Q = rVar.Q();
            if (!g5) {
            }
            Q = new q2(z0Var2, cVar, aVar, 3);
            rVar.m0(Q);
            f2.f.c(d0Var2, null, null, false, null, null, null, false, null, (r8.c) Q, rVar, 6, 510);
            rVar.q(z10);
            return a0Var;
        }
        rVar.W();
        return a0Var;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.z0 z0Var = (k2.z0) this.R;
        k2.z0 z0Var2 = (k2.z0) this.S;
        String str = (String) this.Q;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Card", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            d2.f1.c(null, s2.i.c(1066192613, new u3(z0Var, 3), rVar), rVar, 48, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(10), y2.c.Y, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, y2.o.f9663a);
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
            String F1 = e9.F1("Show", new Object[0], null, null, 28);
            y2.r a11 = j1.q1.a();
            boolean g5 = rVar.g(z0Var) | rVar.g(z0Var2) | rVar.g(str);
            Object Q = rVar.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (g5 || Q == fVar2) {
                Q = new a8.e1(z0Var, z0Var2, str, 11);
                rVar.m0(Q);
            }
            w5.y(F1, "arrow.up.left.and.arrow.down.right", false, false, a11, (r8.a) Q, rVar, 48, 12);
            nm nmVar = nm.f1961a;
            if (nm.a(str)) {
                rVar.c0(-684982886);
                String F12 = e9.F1("Say it", new Object[0], null, null, 28);
                y2.r a12 = j1.q1.a();
                boolean g10 = rVar.g(z0Var) | rVar.g(str);
                Object Q2 = rVar.Q();
                if (g10 || Q2 == fVar2) {
                    Q2 = new w2(str, z0Var, 4);
                    rVar.m0(Q2);
                }
                w5.y(F12, "speaker.wave.2.fill", false, false, a12, (r8.a) Q2, rVar, 48, 12);
            } else {
                rVar.c0(240480414);
            }
            rVar.q(false);
            rVar.q(true);
            String F13 = e9.F1("The AI makes mistakes. For anything medical, use the phrasebook first.", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.i(F13, null, q8.e(), 0, null, rVar, 0, 26);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0a57, code lost:
    
        if (r0 == null) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02c8, code lost:
    
        if (r9 == r5) goto L63;
     */
    @Override // r8.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.Object r81, java.lang.Object r82, java.lang.Object r83) {
        /*
            Method dump skipped, instructions count: 3582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.c6.c(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ c6(Object obj, Object obj2, k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = obj;
        this.S = obj2;
        this.R = z0Var;
    }

    public /* synthetic */ c6(k2.z0 z0Var, List list, k2.g1 g1Var) {
        this.P = 10;
        this.R = z0Var;
        this.Q = list;
        this.S = g1Var;
    }

    public /* synthetic */ c6(k2.z0 z0Var, k2.z0 z0Var2, Object obj, int i10) {
        this.P = i10;
        this.R = z0Var;
        this.S = z0Var2;
        this.Q = obj;
    }

    public /* synthetic */ c6(r8.a aVar, k2.z0 z0Var, k2.z0 z0Var2) {
        this.P = 4;
        fe feVar = fe.f1630a;
        this.Q = aVar;
        this.R = z0Var;
        this.S = z0Var2;
    }

    public /* synthetic */ c6(y7.u uVar, Location location, k2.g1 g1Var) {
        this.P = 1;
        wc wcVar = wc.f2330a;
        this.Q = uVar;
        this.R = location;
        this.S = g1Var;
    }
}
