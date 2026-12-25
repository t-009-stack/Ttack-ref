package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final y0.h0 f5045a = c(true);

    /* renamed from: b, reason: collision with root package name */
    public static final y0.h0 f5046b = c(false);

    /* renamed from: c, reason: collision with root package name */
    public static final p f5047c = p.f5039b;

    public static final void a(y2.r rVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        rVar2.d0(-211209833);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i12 | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            int hashCode = Long.hashCode(rVar2.T);
            y2.r c10 = y2.a.c(rVar2, rVar);
            k2.o1 m10 = rVar2.m();
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(f5047c, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new o(rVar, i10);
        }
    }

    public static final void b(v3.b1 b1Var, v3.c1 c1Var, v3.m0 m0Var, u4.m mVar, int i10, int i11, y2.e eVar) {
        n nVar;
        y2.e eVar2;
        y2.j jVar;
        Object i12 = m0Var.i();
        if (i12 instanceof n) {
            nVar = (n) i12;
        } else {
            nVar = null;
        }
        if (nVar != null && (jVar = nVar.f5035d0) != null) {
            eVar2 = jVar;
        } else {
            eVar2 = eVar;
        }
        v3.b1.i(b1Var, c1Var, eVar2.a((c1Var.P << 32) | (c1Var.Q & 4294967295L), (i10 << 32) | (i11 & 4294967295L), mVar));
    }

    public static final y0.h0 c(boolean z3) {
        y0.h0 h0Var = new y0.h0(9);
        y2.j jVar = y2.c.P;
        h0Var.m(jVar, new t(jVar, z3));
        y2.j jVar2 = y2.c.Q;
        h0Var.m(jVar2, new t(jVar2, z3));
        y2.j jVar3 = y2.c.R;
        h0Var.m(jVar3, new t(jVar3, z3));
        y2.j jVar4 = y2.c.S;
        h0Var.m(jVar4, new t(jVar4, z3));
        y2.j jVar5 = y2.c.T;
        h0Var.m(jVar5, new t(jVar5, z3));
        y2.j jVar6 = y2.c.U;
        h0Var.m(jVar6, new t(jVar6, z3));
        y2.j jVar7 = y2.c.V;
        h0Var.m(jVar7, new t(jVar7, z3));
        y2.j jVar8 = y2.c.W;
        h0Var.m(jVar8, new t(jVar8, z3));
        y2.j jVar9 = y2.c.X;
        h0Var.m(jVar9, new t(jVar9, z3));
        return h0Var;
    }

    public static final v3.n0 d(y2.e eVar, boolean z3) {
        y0.h0 h0Var;
        if (z3) {
            h0Var = f5045a;
        } else {
            h0Var = f5046b;
        }
        v3.n0 n0Var = (v3.n0) h0Var.g(eVar);
        if (n0Var == null) {
            return new t(eVar, z3);
        }
        return n0Var;
    }
}
