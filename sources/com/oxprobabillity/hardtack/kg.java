package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class kg implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ b1.d Q;
    public final /* synthetic */ k2.z0 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ k2.z0 U;

    public /* synthetic */ kg(b1.d dVar, k2.z0 z0Var, long j7, long j9, k2.z0 z0Var2, int i10) {
        this.P = i10;
        this.Q = dVar;
        this.R = z0Var;
        this.S = j7;
        this.T = j9;
        this.U = z0Var2;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean z10;
        r8.a aVar;
        String str;
        String F1;
        int i10;
        int i11 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i11) {
            case 0:
                int i12 = 4;
                j1.v vVar = (j1.v) obj;
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$BoxWithConstraints", vVar);
                if ((intValue & 6) == 0) {
                    if (!rVar.g(vVar)) {
                        i12 = 2;
                    }
                    intValue |= i12;
                }
                if ((intValue & 19) != 18) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    float max = Math.max(vVar.b(), vVar.a() / 1.5f);
                    j3.b D = g0.d.D(2131165278, rVar);
                    y2.r j7 = j1.u1.j(j1.d.h(j1.u.f5059b.e(y2.o.f9663a, y2.c.T), -Math.min(vVar.a() * 0.09f, (max - vVar.b()) / 2), vVar.a() * (-0.15f)), max, 1.5f * max);
                    b1.d dVar = this.Q;
                    float floatValue = 1.06f - (((Number) dVar.d()).floatValue() * 0.06f);
                    d1.n.b(D, null, c3.h.h(j7, floatValue, floatValue), null, v3.h.f9027a, 0.0f, rVar, 24632, 104);
                    j1.d0 d0Var = j1.u1.f5064c;
                    Float valueOf = Float.valueOf(0.0f);
                    long j9 = f3.s.f3582b;
                    j1.q.a(d1.n.e(d0Var, f3.i0.c(new c8.j[]{new c8.j(valueOf, new f3.s(f3.s.b(0.25f, j9))), new c8.j(Float.valueOf(0.2f), new f3.s(f3.s.f3585f)), new c8.j(Float.valueOf(0.4f), new f3.s(f3.s.b(0.05f, j9))), new c8.j(Float.valueOf(0.53f), new f3.s(f3.s.b(0.6f, j9))), new c8.j(Float.valueOf(0.7f), new f3.s(f3.s.b(0.88f, j9))), new c8.j(Float.valueOf(1.0f), new f3.s(f3.s.b(0.94f, j9)))})), rVar, 6);
                    j1.d.a(j1.d.F(d0Var), y2.c.Q, s2.i.c(479215800, new kg(dVar, this.R, this.S, this.T, this.U, 1), rVar), rVar, 3120, 4);
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                j1.v vVar2 = (j1.v) obj;
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$BoxWithConstraints", vVar2);
                if ((intValue2 & 6) == 0) {
                    if (rVar2.g(vVar2)) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    intValue2 |= i10;
                }
                if ((intValue2 & 19) != 18) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    y2.o oVar = y2.o.f9663a;
                    y2.r r4 = j1.u1.r(oVar, 0.0f, 700, 1);
                    j1.d0 d0Var2 = j1.u1.f5062a;
                    float f10 = 12;
                    y2.r D2 = j1.d.D(j1.d.B(j1.u1.h(d1.n.r(r4.e(d0Var2), d1.n.q(rVar2), true), vVar2.a(), 0.0f, 2), 24, 0.0f, 2), 0.0f, 8, 0.0f, f10, 5);
                    j1.f fVar = j1.j.f5016g;
                    y2.h hVar = y2.c.f9650b0;
                    j1.x a10 = j1.w.a(fVar, hVar, rVar2, 6);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.r c10 = y2.a.c(rVar2, D2);
                    x3.h.O.getClass();
                    r8.a aVar2 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(aVar2);
                    } else {
                        rVar2.p0();
                    }
                    x3.e eVar = x3.g.f9320f;
                    k2.s.D(a10, rVar2, eVar);
                    x3.e eVar2 = x3.g.e;
                    k2.s.D(m10, rVar2, eVar2);
                    Integer valueOf2 = Integer.valueOf(hashCode);
                    x3.e eVar3 = x3.g.f9321g;
                    k2.s.u(rVar2, valueOf2, eVar3);
                    x3.d dVar2 = x3.g.f9322h;
                    k2.s.z(rVar2, dVar2);
                    x3.e eVar4 = x3.g.f9319d;
                    k2.s.D(c10, rVar2, eVar4);
                    y2.i iVar = y2.c.Z;
                    j1.p1 a11 = j1.n1.a(fVar, iVar, rVar2, 54);
                    int hashCode2 = Long.hashCode(rVar2.T);
                    k2.o1 m11 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, d0Var2);
                    rVar2.f0();
                    if (rVar2.S) {
                        aVar = aVar2;
                        rVar2.l(aVar);
                    } else {
                        aVar = aVar2;
                        rVar2.p0();
                    }
                    k2.s.D(a11, rVar2, eVar);
                    k2.s.D(m11, rVar2, eVar2);
                    a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar2);
                    k2.s.D(c11, rVar2, eVar4);
                    long j10 = pn.b().f1928g;
                    long d10 = f3.y.d(4278979851L);
                    float f11 = 52;
                    y2.r g5 = c3.h.g(j1.u1.q(oVar, f11), -7.0f);
                    float floatValue2 = (((Number) this.Q.d()).floatValue() * 0.3f) + 0.7f;
                    e9.e(j10, d10, c3.h.h(g5, floatValue2, floatValue2), rVar2, 48);
                    String F12 = e9.F1("App language", new Object[0], null, null, 28);
                    List list = jb.f1817a;
                    String j11 = e2.a.j(F12, ", ", jb.e());
                    Object Q = rVar2.Q();
                    Object obj4 = k2.m.f5607a;
                    if (Q == obj4) {
                        str = j11;
                        Q = new t6(this.R, 25);
                        rVar2.m0(Q);
                    } else {
                        str = j11;
                    }
                    String str2 = str;
                    y2.r V = w5.V(w5.X(oVar, false, null, null, null, (r8.a) Q, rVar2, 15), "onboarding-language");
                    boolean g10 = rVar2.g(str2);
                    Object Q2 = rVar2.Q();
                    if (g10 || Q2 == obj4) {
                        Q2 = new x2(str2, 4);
                        rVar2.m0(Q2);
                    }
                    y2.r b10 = f4.p.b(V, false, (r8.c) Q2);
                    r1.d dVar3 = r1.e.f7867a;
                    y2.r a12 = c3.h.a(b10, dVar3);
                    long j12 = f3.s.f3582b;
                    float f12 = 44;
                    y2.r B = j1.d.B(j1.u1.h(d1.n.h(d1.n.f(a12, f3.s.b(0.45f, j12), f3.y.f3602b), 1, f3.s.b(0.18f, f3.s.f3583c), dVar3), f12, 0.0f, 2), 15, 0.0f, 2);
                    j1.p1 a13 = j1.n1.a(j1.j.g(7), iVar, rVar2, 54);
                    int hashCode3 = Long.hashCode(rVar2.T);
                    k2.o1 m12 = rVar2.m();
                    y2.r c12 = y2.a.c(rVar2, B);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(aVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a13, rVar2, eVar);
                    k2.s.D(m12, rVar2, eVar2);
                    a1.a.q(hashCode3, rVar2, eVar3, rVar2, dVar2);
                    k2.s.D(c12, rVar2, eVar4);
                    long j13 = this.S;
                    w5.J("globe", j13, 19, null, null, rVar2, 438, 24);
                    String e = jb.e();
                    m4.z zVar = q8.f2058a;
                    w5.Q(e, q8.f(), j13, null, 1, null, false, 0.0f, rVar2, 24960, 232);
                    w5.J("chevron.down", j13, 18, null, null, rVar2, 438, 24);
                    rVar2.q(true);
                    rVar2.q(true);
                    y2.r D3 = j1.d.D(oVar, 0.0f, 150, 0.0f, 0.0f, 13);
                    j1.x a14 = j1.w.a(j1.j.f5013c, hVar, rVar2, 0);
                    int hashCode4 = Long.hashCode(rVar2.T);
                    k2.o1 m13 = rVar2.m();
                    y2.r c13 = y2.a.c(rVar2, D3);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(aVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a14, rVar2, eVar);
                    k2.s.D(m13, rVar2, eVar2);
                    a1.a.q(hashCode4, rVar2, eVar3, rVar2, dVar2);
                    k2.s.D(c13, rVar2, eVar4);
                    w5.Q(e9.F1("Pack it once.\nKeep it for good.", new Object[0], null, null, 28), i4.p0.a(q8.j(54, q8.f2060c), 0L, 0L, null, null, 0L, new f3.n0(f3.s.b(0.5f, j12), 2), 0, 0, 0L, null, 16769023), j13, null, 0, null, false, 0.0f, rVar2, 384, 248);
                    String F13 = e9.F1("Wikipedia, medical books, maps with routes, an AI that answers from your library, and a box of tools. All on this phone, all without internet.", new Object[0], null, null, 28);
                    i4.p0 h6 = q8.h();
                    y2.r D4 = j1.d.D(oVar, 0.0f, f10, 0.0f, 0.0f, 13);
                    long j14 = this.T;
                    w5.Q(F13, h6, j14, D4, 0, null, false, 0.0f, rVar2, 3456, 240);
                    String F14 = e9.F1("Show me around", new Object[0], null, null, 28);
                    y2.r V2 = w5.V(j1.d.D(oVar, 0.0f, 26, 0.0f, 0.0f, 13), "onboarding-next");
                    Object Q3 = rVar2.Q();
                    if (Q3 == obj4) {
                        Q3 = new pe(17);
                        rVar2.m0(Q3);
                    }
                    w5.d(F14, null, 0L, 0L, false, false, false, null, V2, (r8.a) Q3, rVar2, 805306368, 254);
                    y2.r h10 = j1.u1.h(d0Var2, f11, 0.0f, 2);
                    Object Q4 = rVar2.Q();
                    if (Q4 == obj4) {
                        Q4 = new pe(18);
                        rVar2.m0(Q4);
                    }
                    y2.r V3 = w5.V(w5.X(h10, false, null, null, null, (r8.a) Q4, rVar2, 15), "onboarding-skip");
                    y2.j jVar = y2.c.T;
                    v3.n0 d11 = j1.q.d(jVar, false);
                    int hashCode5 = Long.hashCode(rVar2.T);
                    k2.o1 m14 = rVar2.m();
                    y2.r c14 = y2.a.c(rVar2, V3);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(aVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d11, rVar2, eVar);
                    k2.s.D(m14, rVar2, eVar2);
                    a1.a.q(hashCode5, rVar2, eVar3, rVar2, dVar2);
                    k2.s.D(c14, rVar2, eVar4);
                    if (go.c()) {
                        F1 = e9.F1("Close", new Object[0], null, null, 28);
                    } else {
                        F1 = e9.F1("Skip the tour", new Object[0], null, null, 28);
                    }
                    w5.Q(F1, q8.j(20, q8.f2058a), j14, null, 0, null, false, 0.0f, rVar2, 384, 248);
                    rVar2.q(true);
                    w5.Q(e9.F1("No account, no ads, no tracking. Guides and tools work right away.", new Object[0], null, null, 28), q8.e(), f3.y.d(4289111445L), d0Var2, 0, new t4.k(3), false, 0.0f, rVar2, 3456, 208);
                    y2.r h11 = j1.u1.h(d0Var2, f12, 0.0f, 2);
                    Object Q5 = rVar2.Q();
                    if (Q5 == obj4) {
                        Q5 = new lg(this.U, 2);
                        rVar2.m0(Q5);
                    }
                    y2.r V4 = w5.V(w5.X(h11, false, null, null, null, (r8.a) Q5, rVar2, 15), "onboarding-terms");
                    v3.n0 d12 = j1.q.d(jVar, false);
                    int hashCode6 = Long.hashCode(rVar2.T);
                    k2.o1 m15 = rVar2.m();
                    y2.r c15 = y2.a.c(rVar2, V4);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(aVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d12, rVar2, eVar);
                    k2.s.D(m15, rVar2, eVar2);
                    a1.a.q(hashCode6, rVar2, eVar3, rVar2, dVar2);
                    k2.s.D(c15, rVar2, eVar4);
                    w5.Q(e9.F1("By using Hardtack you accept: Risks and responsibility", new Object[0], null, null, 28), i4.p0.a(q8.e(), 0L, 0L, null, null, 0L, null, 0, 0, 0L, null, 16773119), j14, null, 0, new t4.k(3), false, 0.0f, rVar2, 384, 216);
                    a1.a.y(rVar2, true, true, true);
                    return a0Var;
                }
                rVar2.W();
                return a0Var;
        }
    }
}
