package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ x0(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                k2.z0 z0Var = (k2.z0) this.Q;
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    if (!a9.n.h0((CharSequence) z0Var.getValue())) {
                        rVar.c0(-327061465);
                        String str = (String) z0Var.getValue();
                        z10 = false;
                        c7.b(str, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar, 0, 0, 262142);
                        rVar = rVar;
                    } else {
                        z10 = false;
                        rVar.c0(-1548950640);
                    }
                    rVar.q(z10);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar2.T(intValue2 & 1, z11)) {
                    Object Q = rVar2.Q();
                    if (Q == k2.m.f5607a) {
                        Q = new z(8);
                        rVar2.m0(Q);
                    }
                    y2.r b10 = f4.p.b(y2.o.f9663a, false, (r8.c) Q);
                    k2.z0 z0Var2 = (k2.z0) this.Q;
                    v3.n0 d10 = j1.q.d(y2.c.P, false);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.r c10 = y2.a.c(rVar2, b10);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d10, rVar2, x3.g.f9320f);
                    k2.s.D(m10, rVar2, x3.g.e);
                    x3.e eVar = x3.g.f9321g;
                    if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                        e2.a.s(hashCode, rVar2, hashCode, eVar);
                    }
                    k2.s.D(c10, rVar2, x3.g.f9319d);
                    ((r8.e) z0Var2.getValue()).e(rVar2, 0);
                    rVar2.q(true);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Number) obj2).intValue();
                b1.e2 e2Var = (b1.e2) this.Q;
                if ((intValue3 & 3) != 2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar3.T(intValue3 & 1, z12)) {
                    String l10 = i2.h.l(2131624016, rVar3);
                    y2.r p5 = j1.u1.p((y2.r) e2Var.Q, i.f4169a, 0.0f, i.f4170b, 10);
                    boolean g5 = rVar3.g(l10);
                    Object Q2 = rVar3.Q();
                    if (g5 || Q2 == k2.m.f5607a) {
                        Q2 = new com.oxprobabillity.hardtack.x2(l10, 13);
                        rVar3.m0(Q2);
                    }
                    y2.r e = p5.e(f4.p.b(y2.o.f9663a, false, (r8.c) Q2));
                    v3.n0 d11 = j1.q.d(y2.c.P, true);
                    int hashCode2 = Long.hashCode(rVar3.T);
                    k2.o1 m11 = rVar3.m();
                    y2.r c11 = y2.a.c(rVar3, e);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar3.f0();
                    if (rVar3.S) {
                        rVar3.l(fVar2);
                    } else {
                        rVar3.p0();
                    }
                    k2.s.D(d11, rVar3, x3.g.f9320f);
                    k2.s.D(m11, rVar3, x3.g.e);
                    x3.e eVar2 = x3.g.f9321g;
                    if (rVar3.S || !s8.j.b(rVar3.Q(), Integer.valueOf(hashCode2))) {
                        e2.a.s(hashCode2, rVar3, hashCode2, eVar2);
                    }
                    k2.s.D(c11, rVar3, x3.g.f9319d);
                    ((s2.d) e2Var.S).e(rVar3, 0);
                    rVar3.q(true);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
        }
    }
}
