package a1;

import b1.s1;
import b1.x1;
import b1.z1;
import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 extends s8.k implements r8.e {
    public final /* synthetic */ s1 Q;
    public final /* synthetic */ b1.b0 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ s2.d T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s1 s1Var, b1.b0 b0Var, Object obj, s2.d dVar) {
        super(2);
        this.Q = s1Var;
        this.R = b0Var;
        this.S = obj;
        this.T = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        Object c10;
        float f10;
        r8.c cVar;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            z1 z1Var = b1.e.f585j;
            s1 s1Var = this.Q;
            boolean g5 = s1Var.g();
            k2.f fVar = k2.m.f5607a;
            if (!g5) {
                rVar.c0(1666573488);
                boolean g10 = rVar.g(s1Var);
                c10 = rVar.Q();
                if (g10 || c10 == fVar) {
                    w2.f e = w2.q.e();
                    if (e != null) {
                        cVar = e.e();
                    } else {
                        cVar = null;
                    }
                    w2.f h6 = w2.q.h(e);
                    try {
                        Object c11 = s1Var.c();
                        w2.q.k(e, h6, cVar);
                        rVar.m0(c11);
                        c10 = c11;
                    } catch (Throwable th) {
                        w2.q.k(e, h6, cVar);
                        throw th;
                    }
                }
                rVar.q(false);
            } else {
                rVar.c0(1666827533);
                rVar.q(false);
                c10 = s1Var.c();
            }
            rVar.c0(1378811975);
            Object obj3 = this.S;
            float f11 = 0.0f;
            if (s8.j.b(c10, obj3)) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            rVar.q(false);
            Float valueOf = Float.valueOf(f10);
            boolean g11 = rVar.g(s1Var);
            Object Q = rVar.Q();
            if (g11 || Q == fVar) {
                Q = k2.s.q(new q0(s1Var, 0));
                rVar.m0(Q);
            }
            Object value = ((u2) Q).getValue();
            rVar.c0(1378811975);
            if (s8.j.b(value, obj3)) {
                f11 = 1.0f;
            }
            rVar.q(false);
            Float valueOf2 = Float.valueOf(f11);
            boolean g12 = rVar.g(s1Var);
            Object Q2 = rVar.Q();
            if (g12 || Q2 == fVar) {
                Q2 = k2.s.q(new q0(s1Var, 1));
                rVar.m0(Q2);
            }
            rVar.c0(955869654);
            rVar.q(false);
            b1.o1 c12 = x1.c(s1Var, valueOf, valueOf2, this.R, z1Var, rVar, 0);
            boolean g13 = rVar.g(c12);
            Object Q3 = rVar.Q();
            if (g13 || Q3 == fVar) {
                Q3 = new h(3, c12);
                rVar.m0(Q3);
            }
            y2.r n9 = f3.y.n(y2.o.f9663a, (r8.c) Q3);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c13 = y2.a.c(rVar, n9);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c13, rVar, x3.g.f9319d);
            this.T.c(obj3, rVar, 0);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
