package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x1 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ a1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ x1(Object obj, Object obj2, Object obj3, a1 a1Var, Object obj4, int i10) {
        this.P = i10;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = a1Var;
        this.U = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        j1.g gVar;
        ?? r12;
        boolean z10;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    j1.d0 d0Var = j1.u1.f5062a;
                    r8.e eVar = (r8.e) this.R;
                    r8.e eVar2 = (r8.e) this.S;
                    r8.e eVar3 = (r8.e) this.T;
                    i4.p0 p0Var = (i4.p0) this.U;
                    j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, d0Var);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar);
                    } else {
                        rVar.p0();
                    }
                    x3.e eVar4 = x3.g.f9320f;
                    k2.s.D(a10, rVar, eVar4);
                    x3.e eVar5 = x3.g.e;
                    k2.s.D(m10, rVar, eVar5);
                    x3.e eVar6 = x3.g.f9321g;
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                        e2.a.s(hashCode, rVar, hashCode, eVar6);
                    }
                    x3.e eVar7 = x3.g.f9319d;
                    k2.s.D(c10, rVar, eVar7);
                    if (eVar != null && eVar2 != null) {
                        gVar = j1.j.f5016g;
                    } else if (eVar != null) {
                        gVar = j1.j.f5011a;
                    } else {
                        gVar = j1.j.f5012b;
                    }
                    j1.p1 a11 = j1.n1.a(gVar, y2.c.Z, rVar, 48);
                    int hashCode2 = Long.hashCode(rVar.T);
                    k2.o1 m11 = rVar.m();
                    y2.r c11 = y2.a.c(rVar, d0Var);
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(a11, rVar, eVar4);
                    k2.s.D(m11, rVar, eVar5);
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode2))) {
                        e2.a.s(hashCode2, rVar, hashCode2, eVar6);
                    }
                    k2.s.D(c11, rVar, eVar7);
                    if (eVar != null) {
                        rVar.c0(-516028300);
                        c7.a(p0Var, s2.i.c(-738208900, new d(2, eVar), rVar), rVar, 48);
                        r12 = 0;
                        rVar.q(false);
                    } else {
                        r12 = 0;
                        rVar.c0(-515838022);
                        rVar.q(false);
                    }
                    if (eVar2 == null) {
                        rVar.c0(-515799087);
                    } else {
                        rVar.c0(260455984);
                        eVar2.e(rVar, Integer.valueOf((int) r12));
                    }
                    rVar.q(r12);
                    rVar.q(true);
                    if (eVar3 == null && eVar == null && eVar2 == null) {
                        rVar.c0(-250277930);
                        rVar.q(r12);
                    } else {
                        rVar.c0(-250360576);
                        g5.c(null, 0.0f, this.Q.f4067x, rVar, 0);
                        rVar.q(false);
                    }
                    rVar.q(true);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                r2 r2Var = (r2) this.R;
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    Long b10 = r2Var.b();
                    long j7 = ((i2.z) r2Var.e.getValue()).e;
                    int a12 = r2Var.a();
                    boolean g5 = rVar2.g(r2Var);
                    Object Q = rVar2.Q();
                    Object obj3 = k2.m.f5607a;
                    if (g5 || Q == obj3) {
                        Q = new z1(r2Var, 1);
                        rVar2.m0(Q);
                    }
                    r8.c cVar = (r8.c) Q;
                    boolean g10 = rVar2.g(r2Var);
                    Object Q2 = rVar2.Q();
                    if (g10 || Q2 == obj3) {
                        Q2 = new z1(r2Var, 2);
                        rVar2.m0(Q2);
                    }
                    q2.k(b10, j7, a12, cVar, (r8.c) Q2, (i2.w) this.S, r2Var.f4331a, (h1) this.T, (j5) r2Var.f4334d.getValue(), this.Q, (d3.v) this.U, rVar2, 0);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }
}
