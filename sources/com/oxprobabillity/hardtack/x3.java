package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x3 implements r8.g {
    public final /* synthetic */ ArrayList P;
    public final /* synthetic */ ag Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ b8.y0 S;
    public final /* synthetic */ k2.z0 T;

    public x3(ArrayList arrayList, ag agVar, String str, b8.y0 y0Var, k2.z0 z0Var) {
        this.P = arrayList;
        this.Q = agVar;
        this.R = str;
        this.S = y0Var;
        this.T = z0Var;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        boolean z3;
        String str;
        b8.y0 y0Var;
        Object d10;
        String h6;
        int i11;
        int i12;
        l1.d dVar = (l1.d) obj;
        int intValue = ((Number) obj2).intValue();
        k2.r rVar = (k2.r) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            if (rVar.g(dVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i10 = i12 | intValue2;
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
            c8.j jVar = (c8.j) this.P.get(intValue);
            rVar.c0(951221702);
            yc ycVar = (yc) jVar.P;
            String str2 = (String) jVar.Q;
            j1.d0 d0Var = j1.u1.f5062a;
            boolean g5 = rVar.g(this.Q) | rVar.g(this.R);
            b8.y0 y0Var2 = this.S;
            boolean i13 = g5 | rVar.i(y0Var2) | rVar.g(str2) | rVar.i(ycVar);
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (!i13 && Q != fVar) {
                str = str2;
                y0Var = y0Var2;
            } else {
                str = str2;
                y0Var = y0Var2;
                Q = new v3(str, ycVar, this.Q, this.R, this.T, y0Var);
                rVar.m0(Q);
            }
            float f10 = 14;
            y2.r B = j1.d.B(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar, 15), 0.0f, f10, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(f10), y2.c.Y, rVar, 6);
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
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar2 = x3.g.f9322h;
            k2.s.z(rVar, dVar2);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.g(4), y2.c.f9650b0, rVar, 6);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, b1Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar2);
            k2.s.D(c11, rVar, eVar4);
            String str3 = ycVar.f2401a;
            String str4 = ycVar.f2402b;
            String str5 = str;
            b8.y0 y0Var3 = y0Var;
            w5.Q(str3, q8.j(20, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            k2.r rVar2 = rVar;
            if (str4.length() > 0) {
                rVar2.c0(1940742341);
                w5.i(str4, null, null, 3, null, rVar2, 3072, 22);
                rVar2 = rVar2;
            } else {
                rVar2.c0(33491571);
            }
            rVar2.q(false);
            boolean g10 = rVar2.g(str5);
            Object Q2 = rVar2.Q();
            String str6 = BuildConfig.FLAVOR;
            if (g10 || Q2 == fVar) {
                try {
                    d10 = y0Var3.z(str5);
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (d10 instanceof c8.l) {
                    d10 = null;
                }
                Long l10 = (Long) d10;
                if (l10 != null && (h6 = h7.h(l10.longValue())) != null) {
                    Q2 = h6;
                } else {
                    Q2 = BuildConfig.FLAVOR;
                }
                rVar2.m0(Q2);
            }
            String str7 = (String) Q2;
            String str8 = ycVar.f2403c;
            if (ycVar.f2404d.size() > 1) {
                str6 = a9.n.u0(str5, '/', str5);
            }
            List K = z.c.K(str8, str6, str7);
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : K) {
                if (((String) obj5).length() > 0) {
                    arrayList.add(obj5);
                }
            }
            String n02 = d8.o.n0(arrayList, ", ", null, null, null, 62);
            m4.z zVar = q8.f2058a;
            k2.r rVar3 = rVar2;
            w5.i(n02, null, q8.e(), 0, null, rVar3, 0, 26);
            k2.r rVar4 = rVar3;
            rVar4.q(true);
            if (s8.j.b((String) this.T.getValue(), str5)) {
                rVar4.c0(-538710485);
                w5.F(0.0f, 0L, null, rVar4, 0, 7);
                rVar4 = rVar4;
            } else {
                rVar4.c0(-538710072);
                w5.J("chevron.right", pn.b().f1927f, 20, null, null, rVar4, 390, 24);
            }
            rVar4.q(false);
            rVar4.q(true);
            w5.r(0.0f, rVar4, 0, 1);
            rVar4.q(false);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
