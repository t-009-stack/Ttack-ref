package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class m3 implements r8.f {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ m3(ag agVar, k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, k2.z0 z0Var4) {
        h2 h2Var = h2.f1698a;
        this.Q = agVar;
        this.R = z0Var;
        this.S = z0Var2;
        this.T = z0Var3;
        this.U = z0Var4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v15 */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        String F1;
        String str;
        int i10;
        boolean z10;
        float f10;
        boolean z11;
        int i11 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.f fVar = k2.m.f5607a;
        Object obj4 = this.U;
        Object obj5 = this.T;
        Object obj6 = this.S;
        Object obj7 = this.R;
        Object obj8 = this.Q;
        switch (i11) {
            case 0:
                h2 h2Var = h2.f1698a;
                ag agVar = (ag) obj8;
                k2.z0 z0Var = (k2.z0) obj7;
                k2.z0 z0Var2 = (k2.z0) obj6;
                k2.z0 z0Var3 = (k2.z0) obj5;
                k2.z0 z0Var4 = (k2.z0) obj4;
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$ToolPage", (j1.q1) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    uk.f2252a.getClass();
                    if (uk.c()) {
                        rVar.c0(-1080470298);
                        String F12 = e9.F1("Add a friend by code", new Object[0], null, null, 28);
                        y2.r V = w5.V(y2.o.f9663a, "chat-code");
                        boolean g5 = rVar.g(agVar);
                        Object Q = rVar.Q();
                        if (g5 || Q == fVar) {
                            Q = new s(agVar, 6);
                            rVar.m0(Q);
                        }
                        w5.n("qrcode", F12, 0L, 0.0f, 0L, false, 0.0f, V, (r8.a) Q, rVar, 6, 124);
                        String F13 = e9.F1("Chat options", new Object[0], null, null, 28);
                        rVar.c0(657888101);
                        e8.c e = z.c.e();
                        String F14 = e9.F1("Change my name", new Object[0], null, null, 28);
                        boolean i12 = rVar.i(h2Var);
                        Object Q2 = rVar.Q();
                        if (i12 || Q2 == fVar) {
                            Q2 = new g3(z0Var, z0Var2, 0);
                            rVar.m0(Q2);
                        }
                        e.add(new b(F14, "pencil", false, (r8.a) Q2, 12));
                        if (uk.b()) {
                            F1 = e9.F1("Only while Hardtack is open", new Object[0], null, null, 28);
                        } else {
                            F1 = e9.F1("Keep on in the background", new Object[0], null, null, 28);
                        }
                        String str2 = F1;
                        if (uk.b()) {
                            str = "moon.fill";
                        } else {
                            str = "bell.fill";
                        }
                        String str3 = str;
                        Object Q3 = rVar.Q();
                        if (Q3 == fVar) {
                            Q3 = new b1.v1(26);
                            rVar.m0(Q3);
                        }
                        e.add(new b(str2, str3, false, (r8.a) Q3, 12));
                        if (!h2.e().isEmpty()) {
                            rVar.c0(-793486823);
                            i10 = 0;
                            boolean z12 = false;
                            String F15 = e9.F1("Blocked people", new Object[0], null, null, 28);
                            Object Q4 = rVar.Q();
                            if (Q4 == fVar) {
                                Q4 = new u(10, z0Var3, z12 ? 1 : 0);
                                rVar.m0(Q4);
                            }
                            e.add(new b(F15, "hand.raised", false, (r8.a) Q4, 12));
                        } else {
                            i10 = 0;
                            rVar.c0(1171776652);
                        }
                        rVar.q(i10);
                        String F16 = e9.F1("Turn off", new Object[i10], null, null, 28);
                        boolean i13 = rVar.i(h2Var);
                        Object Q5 = rVar.Q();
                        if (i13 || Q5 == fVar) {
                            Q5 = new b1.v1(27);
                            rVar.m0(Q5);
                        }
                        e.add(new b(F16, "power", false, (r8.a) Q5, 12));
                        boolean z13 = false;
                        String F17 = e9.F1("Erase all chats", new Object[0], null, null, 28);
                        Object Q6 = rVar.Q();
                        if (Q6 == fVar) {
                            Q6 = new u(11, z0Var4, z13);
                            rVar.m0(Q6);
                        }
                        e.add(new b(F17, "trash", true, (r8.a) Q6, 8));
                        e8.c c10 = z.c.c(e);
                        rVar.q(false);
                        w5.u(F13, null, c10, rVar, 0);
                        rVar.q(false);
                    } else {
                        rVar.c0(-1079698615);
                        rVar.q(false);
                    }
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                List list = (List) obj8;
                String str4 = (String) obj7;
                r8.c cVar = (r8.c) obj6;
                r8.a aVar = (r8.a) obj5;
                String str5 = (String) obj4;
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$Sheet", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    Object Q7 = rVar2.Q();
                    Object obj9 = Q7;
                    if (Q7 == fVar) {
                        k2.j1 x10 = k2.s.x(BuildConfig.FLAVOR);
                        rVar2.m0(x10);
                        obj9 = x10;
                    }
                    k2.z0 z0Var5 = (k2.z0) obj9;
                    j1.d0 d0Var = j1.u1.f5062a;
                    if (list.size() > 12) {
                        f10 = 0.9f;
                    } else {
                        f10 = 0.6f;
                    }
                    y2.r B = j1.d.B(j1.u1.c(d0Var, f10), jf.f1825a, 0.0f, 2);
                    j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9650b0, rVar2, 6);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, B);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a10, rVar2, x3.g.f9320f);
                    k2.s.D(m10, rVar2, x3.g.e);
                    k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar2, x3.g.f9322h);
                    k2.s.D(c11, rVar2, x3.g.f9319d);
                    m4.z zVar = q8.f2058a;
                    w5.Q(str4, q8.j(28, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
                    if (list.size() > 12) {
                        rVar2.c0(-1890484274);
                        String str6 = (String) z0Var5.getValue();
                        String F18 = e9.F1("Search", new Object[0], null, null, 28);
                        Object Q8 = rVar2.Q();
                        Object obj10 = Q8;
                        if (Q8 == fVar) {
                            x xVar = new x(z0Var5, 8);
                            rVar2.m0(xVar);
                            obj10 = xVar;
                        }
                        w5.z(str6, F18, null, null, null, (r8.c) obj10, rVar2, 196608, 28);
                        z11 = false;
                    } else {
                        z11 = false;
                        rVar2.c0(1524567131);
                    }
                    rVar2.q(z11);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj11 : list) {
                        c8.j jVar = (c8.j) obj11;
                        if (a9.n.h0((String) z0Var5.getValue()) || a9.n.V(h7.f((String) jVar.Q), h7.f(a9.n.y0((String) z0Var5.getValue()).toString()), false)) {
                            arrayList.add(obj11);
                        }
                    }
                    Iterator it = list.iterator();
                    int i14 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (!s8.j.b(((c8.j) it.next()).P, str5)) {
                                i14++;
                            }
                        } else {
                            i14 = -1;
                        }
                    }
                    l1.w a11 = l1.z.a(Math.max(0, i14 - 3), 2, rVar2);
                    boolean i15 = rVar2.i(arrayList) | rVar2.g(cVar) | rVar2.g(aVar) | rVar2.g(str5);
                    Object Q9 = rVar2.Q();
                    Object obj12 = Q9;
                    if (i15 || Q9 == fVar) {
                        b1.a aVar2 = new b1.a(arrayList, cVar, aVar, str5);
                        rVar2.m0(aVar2);
                        obj12 = aVar2;
                    }
                    f2.f.c(null, a11, null, false, null, null, null, false, null, (r8.c) obj12, rVar2, 0, 509);
                    rVar2.q(true);
                } else {
                    rVar2.W();
                }
                return a0Var;
        }
    }

    public /* synthetic */ m3(List list, String str, r8.c cVar, r8.a aVar, String str2) {
        this.Q = list;
        this.R = str;
        this.S = cVar;
        this.T = aVar;
        this.U = str2;
    }
}
