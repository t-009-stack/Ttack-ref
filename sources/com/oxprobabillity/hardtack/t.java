package com.oxprobabillity.hardtack;

import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ ag Q;

    public /* synthetic */ t(ag agVar, int i10) {
        this.P = i10;
        switch (i10) {
            case Logger.VERBOSE /* 2 */:
            default:
                r rVar = r.f2083a;
                this.Q = agVar;
                return;
        }
    }

    private final Object d(Object obj, Object obj2, Object obj3) {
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
            j1.d0 d0Var = j1.u1.f5062a;
            ag agVar = this.Q;
            boolean g5 = rVar.g(agVar);
            Object Q = rVar.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new s(agVar, 29);
                rVar.m0(Q);
            }
            y2.r h6 = j1.u1.h(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar, 15), 58, 0.0f, 2);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar, 54);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, h6);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            w5.J("map.fill", pn.b().f1935n, 0.0f, null, null, rVar, 6, 28);
            String F1 = e9.F1("Offline maps", new Object[0], null, null, 28);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            w5.Q(F1, null, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar, 0, 246);
            fe feVar = fe.f1630a;
            w5.i(h7.h(fe.g()), null, q8.b(13, false), 0, null, rVar, 0, 26);
            w5.J("chevron.right", pn.b().f1927f, 20, null, null, rVar, 390, 24);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x04e0, code lost:
    
        if (r2.equals("ja") == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x04f9, code lost:
    
        r2 = "：";
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x04f4, code lost:
    
        if (r2.equals("zh-Hant") == false) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.Object r53, java.lang.Object r54, java.lang.Object r55) {
        /*
            Method dump skipped, instructions count: 3386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.t.c(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ t(ag agVar, int i10, boolean z3) {
        this.P = i10;
        this.Q = agVar;
    }
}
