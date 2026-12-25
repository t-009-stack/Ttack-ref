package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o3 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;
    public final /* synthetic */ k2.z0 R;

    public /* synthetic */ o3(k2.z0 z0Var, k2.z0 z0Var2, int i10) {
        this.P = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                break;
            default:
                h2 h2Var = h2.f1698a;
                break;
        }
        this.Q = z0Var;
        this.R = z0Var2;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean z10;
        boolean z11;
        String F1;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.f fVar = k2.m.f5607a;
        k2.z0 z0Var = this.R;
        k2.z0 z0Var2 = this.Q;
        switch (i10) {
            case 0:
                h2 h2Var = h2.f1698a;
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$Sheet", (j1.y) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    y2.r s10 = j1.d.s(j1.d.w(j1.d.D(j1.d.B(y2.o.f9663a, jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 26, 7)));
                    j1.x a10 = j1.w.a(j1.j.g(16), y2.c.f9650b0, rVar, 6);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, s10);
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
                    String F12 = e9.F1("Your name", new Object[0], null, null, 28);
                    m4.z zVar = q8.f2058a;
                    w5.Q(F12, q8.j(30, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
                    String F13 = e9.F1("Everyone nearby sees it.", new Object[0], null, null, 28);
                    String F14 = e9.F1("Your first name", new Object[0], null, null, 28);
                    String str = (String) z0Var2.getValue();
                    Object Q = rVar.Q();
                    if (Q == fVar) {
                        Q = new x(z0Var2, 5);
                        rVar.m0(Q);
                    }
                    w5.q(F13, F14, str, 0, (r8.c) Q, rVar, 24576, 8);
                    String F15 = e9.F1("Save", new Object[0], null, null, 28);
                    Pattern pattern = a8.e.f188a;
                    if (a8.e.c((String) z0Var2.getValue()).length() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean i11 = rVar.i(h2Var);
                    Object Q2 = rVar.Q();
                    if (i11 || Q2 == fVar) {
                        Q2 = new g3(z0Var2, z0Var, 1);
                        rVar.m0(Q2);
                    }
                    w5.d(F15, null, 0L, 0L, false, z10, false, null, null, (r8.a) Q2, rVar, 0, 478);
                    rVar.q(true);
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$Bar", (j1.q1) obj);
                if ((intValue2 & 17) != 16) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar2.T(intValue2 & 1, z11)) {
                    String F16 = e9.F1("More", new Object[0], null, null, 28);
                    if (((Boolean) z0Var2.getValue()).booleanValue()) {
                        F1 = e9.F1("Don't wrap lines", new Object[0], null, null, 28);
                    } else {
                        F1 = e9.F1("Wrap lines", new Object[0], null, null, 28);
                    }
                    String str2 = F1;
                    Object Q3 = rVar2.Q();
                    if (Q3 == fVar) {
                        Q3 = new lg(z0Var2, 13);
                        rVar2.m0(Q3);
                    }
                    b bVar = new b(str2, "text.word.spacing", false, (r8.a) Q3, 12);
                    String F17 = e9.F1("Share", new Object[0], null, null, 28);
                    Object Q4 = rVar2.Q();
                    if (Q4 == fVar) {
                        Q4 = new lg(z0Var, 14);
                        rVar2.m0(Q4);
                    }
                    b bVar2 = new b(F17, "square.and.arrow.up", false, (r8.a) Q4, 12);
                    String F18 = e9.F1("Copy all", new Object[0], null, null, 28);
                    Object Q5 = rVar2.Q();
                    if (Q5 == fVar) {
                        Q5 = new lg(z0Var, 15);
                        rVar2.m0(Q5);
                    }
                    w5.u(F16, null, z.c.K(bVar, bVar2, new b(F18, "doc.on.doc", false, (r8.a) Q5, 12)), rVar2, 0);
                } else {
                    rVar2.W();
                }
                return a0Var;
        }
    }
}
