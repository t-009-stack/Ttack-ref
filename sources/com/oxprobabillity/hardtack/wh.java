package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class wh implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ hf Q;
    public final /* synthetic */ k2.z0 R;
    public final /* synthetic */ k2.z0 S;

    public /* synthetic */ wh(hf hfVar, k2.z0 z0Var, k2.z0 z0Var2, int i10) {
        this.P = i10;
        this.Q = hfVar;
        this.R = z0Var;
        this.S = z0Var2;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean z10;
        long j7;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj4 = k2.m.f5607a;
        final k2.z0 z0Var = this.S;
        final k2.z0 z0Var2 = this.R;
        final int i11 = 0;
        switch (i10) {
            case 0:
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
                    if (Q == obj4) {
                        Q = new x(z0Var2, 29);
                        rVar.m0(Q);
                    }
                    r8.c cVar = (r8.c) Q;
                    Object Q2 = rVar.Q();
                    if (Q2 == obj4) {
                        Q2 = new g3(z0Var, z0Var2, 4, false);
                        rVar.m0(Q2);
                    }
                    r8.a aVar = (r8.a) Q2;
                    hf hfVar = this.Q;
                    boolean i12 = rVar.i(hfVar);
                    Object Q3 = rVar.Q();
                    if (i12 || Q3 == obj4) {
                        Q3 = new a8.e1(z0Var, z0Var2, hfVar, 6);
                        rVar.m0(Q3);
                    }
                    e9.b0(hfVar, cVar, aVar, (r8.a) Q3, rVar, 432);
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$Card", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    j1.p1 a10 = j1.n1.a(j1.j.f5011a, y2.c.Z, rVar2, 48);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.o oVar = y2.o.f9663a;
                    y2.r c10 = y2.a.c(rVar2, oVar);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a10, rVar2, x3.g.f9320f);
                    k2.s.D(m10, rVar2, x3.g.e);
                    k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar2, x3.g.f9322h);
                    k2.s.D(c10, rVar2, x3.g.f9319d);
                    final hf hfVar2 = this.Q;
                    String str = hfVar2.f1729b;
                    if (str.length() == 0) {
                        str = e9.F1("No name", new Object[0], null, null, 28);
                    }
                    m4.z zVar = q8.f2058a;
                    i4.p0 j9 = q8.j(28, q8.f2060c);
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    w5.Q(str, j9, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar2, 0, 244);
                    k2.r rVar3 = rVar2;
                    String F1 = e9.F1("Edit", new Object[0], null, null, 28);
                    boolean i13 = rVar3.i(hfVar2);
                    Object Q4 = rVar3.Q();
                    if (i13 || Q4 == obj4) {
                        Q4 = new r8.a() { // from class: com.oxprobabillity.hardtack.uh
                            @Override // r8.a
                            public final Object a() {
                                switch (i11) {
                                    case 0:
                                        z0Var2.setValue(hfVar2.f1728a);
                                        break;
                                    default:
                                        z0Var2.setValue(hfVar2);
                                        break;
                                }
                                return c8.a0.f1343a;
                            }
                        };
                        rVar3.m0(Q4);
                    }
                    w5.y(F1, null, true, false, null, (r8.a) Q4, rVar3, 384, 26);
                    rVar3.q(true);
                    rVar3.c0(-1049105509);
                    ArrayList b10 = hfVar2.b();
                    int size = b10.size();
                    int i14 = 0;
                    while (i14 < size) {
                        int i15 = i14 + 1;
                        c8.j jVar = (c8.j) b10.get(i14);
                        String str2 = (String) jVar.P;
                        String str3 = (String) jVar.Q;
                        j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar3, 0);
                        int hashCode2 = Long.hashCode(rVar3.T);
                        k2.o1 m11 = rVar3.m();
                        y2.r c11 = y2.a.c(rVar3, oVar);
                        x3.h.O.getClass();
                        x3.f fVar2 = x3.g.f9317b;
                        rVar3.f0();
                        if (rVar3.S) {
                            rVar3.l(fVar2);
                        } else {
                            rVar3.p0();
                        }
                        k2.s.D(a11, rVar3, x3.g.f9320f);
                        k2.s.D(m11, rVar3, x3.g.e);
                        k2.s.u(rVar3, Integer.valueOf(hashCode2), x3.g.f9321g);
                        k2.s.z(rVar3, x3.g.f9322h);
                        k2.s.D(c11, rVar3, x3.g.f9319d);
                        m4.z zVar2 = q8.f2058a;
                        k2.r rVar4 = rVar3;
                        int i16 = size;
                        w5.i(str2, null, q8.e(), 0, null, rVar4, 0, 26);
                        i4.p0 f10 = q8.f();
                        if (str2.equals(e9.F1("Allergies", new Object[0], null, null, 28))) {
                            j7 = pn.b().f1931j;
                        } else {
                            j7 = pn.b().e;
                        }
                        w5.Q(str3, f10, j7, null, 0, null, false, 0.0f, rVar4, 0, 248);
                        rVar3 = rVar4;
                        rVar3.q(true);
                        size = i16;
                        i14 = i15;
                    }
                    rVar3.q(false);
                    String F12 = e9.F1("Show with QR code", new Object[0], null, null, 28);
                    boolean i17 = rVar3.i(hfVar2);
                    Object Q5 = rVar3.Q();
                    if (i17 || Q5 == obj4) {
                        final int i18 = 1;
                        Q5 = new r8.a() { // from class: com.oxprobabillity.hardtack.uh
                            @Override // r8.a
                            public final Object a() {
                                switch (i18) {
                                    case 0:
                                        z0Var.setValue(hfVar2.f1728a);
                                        break;
                                    default:
                                        z0Var.setValue(hfVar2);
                                        break;
                                }
                                return c8.a0.f1343a;
                            }
                        };
                        rVar3.m0(Q5);
                    }
                    w5.y(F12, null, false, false, null, (r8.a) Q5, rVar3, 0, 30);
                } else {
                    rVar2.W();
                }
                return a0Var;
        }
    }
}
