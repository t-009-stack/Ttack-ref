package y4;

import k2.c0;
import k2.o1;
import k2.z0;
import v3.n0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ w R;
    public final /* synthetic */ z0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(w wVar, z0 z0Var, int i10) {
        super(2);
        this.Q = i10;
        this.R = wVar;
        this.S = z0Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        float f10;
        boolean z10;
        int i10 = this.Q;
        c8.a0 a0Var = c8.a0.f1343a;
        z0 z0Var = this.S;
        w wVar = this.R;
        int i11 = 0;
        switch (i10) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    Object Q = rVar.Q();
                    k2.f fVar = k2.m.f5607a;
                    if (Q == fVar) {
                        Q = c.U;
                        rVar.m0(Q);
                    }
                    y2.r b10 = f4.p.b(y2.o.f9663a, false, (r8.c) Q);
                    boolean i12 = rVar.i(wVar);
                    Object Q2 = rVar.Q();
                    if (i12 || Q2 == fVar) {
                        Q2 = new i(wVar, 1);
                        rVar.m0(Q2);
                    }
                    y2.r n9 = v3.x.n(b10, (r8.c) Q2);
                    if (wVar.getCanCalculatePosition()) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    if (f10 != 1.0f) {
                        n9 = f3.y.p(n9, 0.0f, 0.0f, f10, 0.0f, null, 520187);
                    }
                    c0 c0Var = l.f9885a;
                    r8.e eVar = (r8.e) z0Var.getValue();
                    Object Q3 = rVar.Q();
                    if (Q3 == fVar) {
                        Q3 = e.f9883c;
                        rVar.m0(Q3);
                    }
                    n0 n0Var = (n0) Q3;
                    int hashCode = Long.hashCode(rVar.T);
                    o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, n9);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar2);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(n0Var, rVar, x3.g.f9320f);
                    k2.s.D(m10, rVar, x3.g.e);
                    k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar, x3.g.f9322h);
                    k2.s.D(c10, rVar, x3.g.f9319d);
                    eVar.e(rVar, 0);
                    rVar.q(true);
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(1 & intValue2, z10)) {
                    k2.s.a(l.f9886b.a(Boolean.TRUE), s2.i.c(1022273628, new k(wVar, z0Var, i11), rVar2), rVar2, 56);
                } else {
                    rVar2.W();
                }
                return a0Var;
        }
    }
}
