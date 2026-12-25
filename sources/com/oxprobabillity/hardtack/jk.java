package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class jk implements r8.g {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ ag R;
    public final /* synthetic */ String S;

    public /* synthetic */ jk(List list, ag agVar, String str, int i10) {
        this.P = i10;
        this.Q = list;
        this.R = agVar;
        this.S = str;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        boolean z3;
        String str;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj5 = k2.m.f5607a;
        List list = this.Q;
        Object obj6 = this.R;
        Object obj7 = this.S;
        int i17 = 4;
        int i18 = 2;
        switch (i16) {
            case 0:
                Object obj8 = (l1.d) obj;
                int intValue = ((Number) obj2).intValue();
                k2.r rVar = (k2.r) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    if (rVar.g(obj8)) {
                        i18 = 4;
                    }
                    i10 = intValue2 | i18;
                } else {
                    i10 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    if (rVar.e(intValue)) {
                        i11 = 32;
                    } else {
                        i11 = 16;
                    }
                    i10 |= i11;
                }
                if ((i10 & 147) != 146) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(i10 & 1, z3)) {
                    p3 p3Var = (p3) list.get(intValue);
                    rVar.c0(47434138);
                    j1.d0 d0Var = j1.u1.f5062a;
                    boolean g5 = rVar.g(obj6) | rVar.g(obj7) | rVar.g(p3Var);
                    Object Q = rVar.Q();
                    if (g5 || Q == obj5) {
                        Q = new r5(obj6, obj7, p3Var, 4);
                        rVar.m0(Q);
                    }
                    y2.r B = j1.d.B(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar, 15), 0.0f, 9, 1);
                    j1.x a10 = j1.w.a(j1.j.g(3), y2.c.f9650b0, rVar, 6);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, B);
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
                    String str2 = p3Var.f2031a.f1970a;
                    w5.Q(a9.n.u0(str2, '/', str2), null, 0L, null, 0, null, false, 0.0f, rVar, 0, 254);
                    String str3 = p3Var.f2031a.f1970a;
                    Integer num = p3Var.f2032b;
                    if (num == null || (str = s.y.c(num.intValue(), ":")) == null) {
                        str = BuildConfig.FLAVOR;
                    }
                    String concat = str3.concat(str);
                    long j7 = pn.b().f1927f;
                    m4.z zVar = q8.f2058a;
                    h2.c7.b(concat, null, j7, 0L, 0L, null, 0L, 4, false, 1, 0, q8.a(11.5d), rVar, 0, 24960, 110586);
                    String str4 = p3Var.f2033c;
                    if (str4 == null) {
                        rVar.c0(208610229);
                    } else {
                        rVar.c0(208610230);
                        w5.Q(str4, q8.a(12.5d), pn.b().f1930i, null, 1, null, false, 0.0f, rVar, 24576, 232);
                    }
                    rVar.q(false);
                    rVar.q(true);
                    w5.r(0.0f, rVar, 0, 1);
                    rVar.q(false);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                l1.d dVar = (l1.d) obj;
                int intValue3 = ((Number) obj2).intValue();
                k2.r rVar2 = (k2.r) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    if (!rVar2.g(dVar)) {
                        i17 = 2;
                    }
                    i12 = intValue4 | i17;
                } else {
                    i12 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    if (rVar2.e(intValue3)) {
                        i13 = 32;
                    } else {
                        i13 = 16;
                    }
                    i12 |= i13;
                }
                if ((i12 & 147) != 146) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(i12 & 1, z10)) {
                    String str5 = (String) list.get(intValue3);
                    rVar2.c0(1488550955);
                    long j9 = pn.b().f1937p;
                    String u02 = a9.n.u0(str5, '/', str5);
                    boolean g10 = rVar2.g(obj6) | rVar2.g(obj7) | rVar2.g(str5);
                    Object Q2 = rVar2.Q();
                    if (g10 || Q2 == obj5) {
                        Q2 = new r5(obj6, obj7, str5, 2);
                        rVar2.m0(Q2);
                    }
                    lk.e("folder.fill", j9, u02, null, (r8.a) Q2, rVar2, 3078);
                    rVar2.q(false);
                } else {
                    rVar2.W();
                }
                return a0Var;
            default:
                l1.d dVar2 = (l1.d) obj;
                int intValue5 = ((Number) obj2).intValue();
                k2.r rVar3 = (k2.r) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    if (!rVar3.g(dVar2)) {
                        i17 = 2;
                    }
                    i14 = intValue6 | i17;
                } else {
                    i14 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    if (rVar3.e(intValue5)) {
                        i15 = 32;
                    } else {
                        i15 = 16;
                    }
                    i14 |= i15;
                }
                if ((i14 & 147) != 146) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar3.T(i14 & 1, z11)) {
                    np npVar = (np) list.get(intValue5);
                    rVar3.c0(-590792203);
                    long j10 = pn.b().f1927f;
                    String str6 = npVar.f1970a;
                    String u03 = a9.n.u0(str6, '/', str6);
                    String h6 = h7.h(npVar.f1973d);
                    boolean g11 = rVar3.g(obj6) | rVar3.g(obj7) | rVar3.g(npVar);
                    Object Q3 = rVar3.Q();
                    if (g11 || Q3 == obj5) {
                        Q3 = new r5(obj6, obj7, npVar, 3);
                        rVar3.m0(Q3);
                    }
                    lk.e("doc.text", j10, u03, h6, (r8.a) Q3, rVar3, 6);
                    rVar3.q(false);
                } else {
                    rVar3.W();
                }
                return a0Var;
        }
    }
}
