package i2;

import com.oxprobabillity.hardtack.q2;
import h2.x4;
import h2.z6;
import j1.j1;
import k2.o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 implements r8.e {
    public final /* synthetic */ k2.z0 P;
    public final /* synthetic */ z6 Q;
    public final /* synthetic */ j1 R;
    public final /* synthetic */ s2.d S;

    public y0(k2.z0 z0Var, z6 z6Var, j1 j1Var, s2.d dVar) {
        this.P = z0Var;
        this.Q = z6Var;
        this.R = j1Var;
        this.S = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            y2.r l10 = v3.x.l(y2.o.f9663a, "Container");
            s8.p pVar = new s8.p(this.P, k2.z0.class, "value", "getValue()Ljava/lang/Object;", 0);
            y2.d c10 = d1.c(this.Q);
            float f10 = x4.f4453a;
            y2.r e = c3.h.e(l10, new q2(pVar, this.R, c10, 13));
            v3.n0 d10 = j1.q.d(y2.c.P, true);
            int hashCode = Long.hashCode(rVar.T);
            o1 m10 = rVar.m();
            y2.r c11 = y2.a.c(rVar, e);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c11, rVar, x3.g.f9319d);
            this.S.e(rVar, 0);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
